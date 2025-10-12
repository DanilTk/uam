package com.uap.shared.audit.handler;

import com.uap.avro.audit.CreateAuditTrailEvent;
import com.uap.shared.audit.factory.AuditEventFactory;
import com.uap.shared.audit.sender.KafkaAuditEventSender;
import com.uap.shared.model.ProcessingStep;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.springframework.messaging.support.GenericMessage;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuditKafkaHandler {
	private final KafkaAuditEventSender auditEventSender;
	private final AuditEventFactory auditEventFactory;

	public void handle(JoinPoint joinPoint, ProcessingStep action) {
		Object[] args = joinPoint.getArgs();

		if (args.length > 0 && args[0] instanceof GenericMessage<?> message) {
			CreateAuditTrailEvent event = auditEventFactory.buildMessagingAuditEvent(message, action);
			auditEventSender.sendEvent(event);
		}
	}
}

