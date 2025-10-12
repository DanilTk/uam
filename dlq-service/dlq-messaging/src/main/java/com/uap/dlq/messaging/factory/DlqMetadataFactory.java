package com.uap.dlq.messaging.factory;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.uap.avro.common.DlqEventEnvelope;
import com.uap.dlq.messaging.domain.model.DlqEventMetadata;
import com.uap.dlq.messaging.domain.model.RetryReason;
import com.uap.dlq.messaging.domain.model.RetryStatus;
import com.uap.shared.util.TimeProvider;
import lombok.RequiredArgsConstructor;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import static com.uap.dlq.messaging.domain.model.RetryReason.REJECTED;
import static com.uap.dlq.messaging.domain.model.RetryStatus.MANUAL_REQUIRED;
import static com.uap.dlq.messaging.domain.model.RetryStatus.PERMAFAIL;
import static com.uap.shared.logging.LoggerName.DLQ_LOGGER;

@Component
@RequiredArgsConstructor
public class DlqMetadataFactory {
	private final ObjectMapper objectMapper;
	private final TimeProvider timeProvider;

	public DlqEventMetadata create(DlqEventEnvelope payload) {
		String jsonPayload;
		String jsonErrorMessage;

		try {
			jsonPayload = objectMapper.writeValueAsString(objectMapper.readTree(payload.getBodyJson()));
			jsonErrorMessage = objectMapper.writeValueAsString(objectMapper.readTree(payload.getErrors().toString()));
		} catch (JsonProcessingException e) {
			LoggerFactory.getLogger(DLQ_LOGGER.name()).error("DLQ Payload processing error: {}", e.getMessage(), e);
			throw new RuntimeException(e);
		}

		RetryStatus retryStatus;
		RetryReason retryReason = null;

		if (payload.getProcessing().getDlqDetail().getRetryCount() >= payload.getProcessing().getDlqDetail().getMaxRetries()) {
			retryStatus = PERMAFAIL;
		} else if (!payload.getProcessing().getDlqDetail().getRetryable()) {
			retryStatus = MANUAL_REQUIRED;
			retryReason = REJECTED;
		} else {
			retryStatus = RetryStatus.valueOf(payload.getProcessing().getDlqDetail().getStatus().name());
		}

		return DlqEventMetadata.builder()
			.sourceSystem(payload.getHeader().getServiceName())
			.attempt(payload.getProcessing().getDlqDetail().getRetryCount())
			.eventPayload(jsonPayload)
			.retryMaxCount(payload.getProcessing().getDlqDetail().getMaxRetries())
			.retryStatus(retryStatus)
			.topicName(payload.getHeader().getDestinationTopicName())
			.schemaName(payload.getHeader().getSchemaFullName())
			.eventName(payload.getHeader().getEventName())
			.errorMessage(jsonErrorMessage)
			.retryReason(retryReason)
			.createdAt(timeProvider.getInstant())
			.updatedAt(timeProvider.getInstant())
			//.retryAfter(setRetryAfter(payload.getProcessing().getRetryAfter())) // FIXME: set retry after
			.build();
	}
}
