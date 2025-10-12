package com.uap.shared.audit.handler;

import com.uap.avro.audit.CreateAuditTrailEvent;
import com.uap.shared.audit.factory.AuditEventFactory;
import com.uap.shared.audit.model.AuditJobAction;
import com.uap.shared.audit.model.AuditRestAction;
import com.uap.shared.audit.sender.KafkaAuditEventSender;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuditRestHandler {
	private final KafkaAuditEventSender auditEventSender;
	private final AuditEventFactory auditEventFactory;

	public void handle(HttpServletRequest request, AuditRestAction action) {
		CreateAuditTrailEvent event = auditEventFactory.buildRestAuditEvent(request, action);
		auditEventSender.sendEvent(event);
	}
}
