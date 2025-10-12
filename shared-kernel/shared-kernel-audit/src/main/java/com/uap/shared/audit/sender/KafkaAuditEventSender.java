package com.uap.shared.audit.sender;

import com.uap.avro.audit.CreateAuditTrailEvent;
import com.uap.avro.envelope.CreateAuditTrailEventEnvelope;
import com.uap.shared.audit.factory.AuditEnvelopeFactory;
import com.uap.shared.messaging.factory.EventMessageBuilder;
import lombok.RequiredArgsConstructor;
import org.apache.avro.specific.SpecificRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class KafkaAuditEventSender {

	@Value("${backend.kafka.topic.audit}")
	private String auditTopic;

	private final KafkaTemplate<String, SpecificRecord> kafkaTemplate;
	private final AuditEnvelopeFactory envelopeFactory;

	public void sendEvent(CreateAuditTrailEvent event) {
		CreateAuditTrailEventEnvelope envelope = envelopeFactory.create(event);
		Message<CreateAuditTrailEventEnvelope> message = EventMessageBuilder.buildMessage(envelope, auditTopic);
		kafkaTemplate.send(message);
	}
}


