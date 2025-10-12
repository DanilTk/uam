package com.uap.dlq.messaging.domain.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.uap.dlq.messaging.domain.EventMessageClient;
import com.uap.dlq.messaging.domain.model.DlqEventMetadata;
import com.uap.dlq.messaging.domain.model.RetryStatus;
import com.uap.dlq.messaging.domain.repository.DlqRepository;
import com.uap.dlq.messaging.domain.validation.SchemaValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Set;

import static com.uap.dlq.messaging.domain.model.RetryStatus.MANUAL_REQUIRED;
import static com.uap.dlq.messaging.domain.model.RetryStatus.PERMAFAIL;
import static com.uap.dlq.messaging.domain.model.RetryStatus.RETRYING;

@Service
@RequiredArgsConstructor
public class DlqProcessingService {
	private static final Set<RetryStatus> INVALID_STATUS_SET = Set.of(RETRYING, PERMAFAIL, MANUAL_REQUIRED);
	private final ObjectMapper objectMapper;
	private final DlqRepository dlqRepository;
	private final SchemaValidator schemaValidator;
	private final EventMessageClient eventSender;

	public void saveDlqEvent(DlqEventMetadata metadata) {
		dlqRepository.save(metadata);
	}

	public void retryDlq() {
		List<DlqEventMetadata> dlqEventMetadataList = dlqRepository.findAllByRetryStatusExcluding(INVALID_STATUS_SET);

		for (DlqEventMetadata metadata : dlqEventMetadataList) {
			String payload = metadata.eventPayload();
			String schemaStr = schemaValidator.fetchSchema(metadata.topicName());
			boolean isValidJson = schemaValidator.isValidJson(payload, schemaStr);

			if (!isValidJson) {
				dlqRepository.invalidate(metadata.id());
			} else {
				payload = advanceRetryAttempt(payload);
				eventSender.publishEvent(payload, schemaStr, metadata.topicName());
				dlqRepository.markAsRetrying(metadata.id());
			}

		}
	}

	private String advanceRetryAttempt(String json) {
		try {
			JsonNode root = objectMapper.readTree(json);
			ObjectNode processing = (ObjectNode) root.get("processing");

			int retryCount = processing.get("retryCount").asInt() + 1;
			processing.put("retryCount", retryCount);

			return root.toString();
		} catch (IOException e) {
			return json;
		}
	}

}
