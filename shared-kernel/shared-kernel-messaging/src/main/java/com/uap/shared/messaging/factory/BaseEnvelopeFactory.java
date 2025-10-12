package com.uap.shared.messaging.factory;

import com.uap.avro.common.DlqDetail;
import com.uap.avro.common.Extensions;
import com.uap.avro.common.Header;
import com.uap.avro.common.Processing;
import com.uap.avro.saga.SagaDefinition;
import com.uap.shared.messaging.config.ServiceSagasConfig;
import com.uap.shared.messaging.mapper.SagaMapper;
import com.uap.shared.messaging.model.SagaName;
import com.uap.shared.messaging.processor.SagaProcessor;
import com.uap.shared.observability.MDCHandler;
import com.uap.shared.util.UuidProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Optional;

import static com.uap.avro.common.ProcessingStatus.NEW;

@Component
@RequiredArgsConstructor
public class BaseEnvelopeFactory {
	private static final int DEFAULT_RETRY_COUNT = 0;
	private final ServiceSagasConfig serviceSagasConfig;
	private final SagaMapper sagaMapper;
	protected final SagaProcessor sagaProcessor;

	@Value("${backend.kafka.dlq.max-retries:0}")
	private int maxRetries;

	@Value("${spring.application.name}")
	private String applicationName;

	private final UuidProvider uuidProvider;

	protected Processing getProcessingDetail() {
		DlqDetail dlqDetail = getDlqDetail();

		return Processing.newBuilder()
			.setDlqDetail(dlqDetail)
			.setProcessingNode(resolveNode())
			.build();
	}

	protected Processing getProcessingDetail(SagaName sagaName) {
		DlqDetail dlqDetail = getDlqDetail();
		SagaDefinition sagaDefinition = getSagaDefinition(sagaName);

		return Processing.newBuilder()
			.setDlqDetail(dlqDetail)
			.setProcessingNode(resolveNode())
			.setSagaDefinition(sagaDefinition)
			.build();
	}

	private SagaDefinition getSagaDefinition(SagaName sagaName) {
		return Optional.of(serviceSagasConfig.getSagas())
			.map(registry -> registry.get(sagaName.name()))
			.map(sagaMapper::map)
			.orElse(null);
	}

	private DlqDetail getDlqDetail() {
		return DlqDetail.newBuilder()
			.setStatus(NEW)
			.setRetryCount(DEFAULT_RETRY_COUNT)
			.setMaxRetries(maxRetries)
			.build();
	}

	protected Header getHeader() {
		return Header.newBuilder()
			.setMessageId(uuidProvider.getUuid())
			.setCorrelationId(MDCHandler.getOrCreateCorrelationId())
			.setServiceName(applicationName)
			.build();
	}

	protected Extensions getExtensions() {
		return Extensions.newBuilder()
			.setExtensionDetails(new HashMap<>())
			.build();
	}

	protected static String resolveNode() {
		String pod = System.getenv("POD_NAME");
		if (pod != null && !pod.isBlank()) {
			return pod;
		}

		String host = System.getenv("HOSTNAME");
		return (host != null && !host.isBlank()) ? host : "unknown";
	}

}
