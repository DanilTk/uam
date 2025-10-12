package com.uap.audit.messaging.handler;

import com.uap.audit.domain.AuditTrailRepository;
import com.uap.audit.messaging.mapper.AuditTrailEventMapper;
import com.uap.avro.audit.CreateAuditTrailEvent;
import com.uap.avro.envelope.CreateAuditTrailEventEnvelope;
import com.uap.shared.observability.MDCHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import static com.uap.audit.domain.command.AuditTrailCommand.CreateAuditTrailCommand;

@Component
@RequiredArgsConstructor
public class KafkaEventHandler {
	private final AuditTrailEventMapper mapper;
	private final AuditTrailRepository auditTrailRepository;

	public void handle(Message<CreateAuditTrailEventEnvelope> event) {
		CreateAuditTrailEvent body = event.getPayload().getBody();

		try {
			CreateAuditTrailCommand command = mapper.map(body);
			auditTrailRepository.save(command);
		} catch (Exception e) {
			//TODO: send to dlq
		} finally {
			MDCHandler.removeCorrelationIdAndRequestId();
		}
	}
}
