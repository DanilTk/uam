package com.uap.dlq.messaging.kafka;

import com.uap.avro.common.DlqEventEnvelope;
import com.uap.dlq.messaging.factory.DlqMetadataFactory;
import com.uap.dlq.messaging.domain.model.DlqEventMetadata;
import com.uap.dlq.messaging.domain.service.DlqProcessingService;
import com.uap.shared.audit.annotation.AuditKafka;
import com.uap.shared.observability.MDCHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import static com.uap.shared.model.ProcessingStep.IN_DLQ_EVENT;

@Component
@RequiredArgsConstructor
public class KafkaEventHandler {
	private final DlqProcessingService dlqProcessingService;
	private final DlqMetadataFactory dlqMetadataFactory;

	@AuditKafka(action = IN_DLQ_EVENT)
	public void handle(Message<DlqEventEnvelope> message) {
		DlqEventEnvelope envelope = message.getPayload();
		MDCHandler.extractCorrelationIdAndRequestId(message.getHeaders());

		try {
			DlqEventMetadata metadata = dlqMetadataFactory.create(envelope);
			dlqProcessingService.saveDlqEvent(metadata);
		} finally {
			MDCHandler.removeCorrelationIdAndRequestId();
		}
	}
}
