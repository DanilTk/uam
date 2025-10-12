package com.uap.dlq.messaging.kafka;

import com.uap.shared.audit.annotation.AuditKafkaSender;
import lombok.RequiredArgsConstructor;
import org.apache.avro.generic.GenericRecord;
import org.apache.avro.specific.SpecificRecord;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import static com.uap.shared.model.ProcessingStep.OUT_DLQ_RETRY_EVENT;

@Component
@RequiredArgsConstructor
public class DlqKafkaEventSender {
	private final KafkaTemplate<String, SpecificRecord> kafkaTemplate;

	@AuditKafkaSender(action = OUT_DLQ_RETRY_EVENT)
	public void sendRetryGenericEvent(Message<GenericRecord> message) {
		kafkaTemplate.send(message);
	}

}
