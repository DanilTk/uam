package com.uap.shared.audit.handler;

import com.uap.avro.audit.CreateAuditTrailEvent;
import com.uap.shared.audit.annotation.AuditJob;
import com.uap.shared.audit.factory.AuditEventFactory;
import com.uap.shared.audit.sender.KafkaAuditEventSender;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import static com.uap.shared.audit.model.AuditEventStatus.JOB_FINISHED;
import static com.uap.shared.audit.model.AuditEventStatus.JOB_STARTED;

@Component
@RequiredArgsConstructor
public class AuditJobHandler {
	private final KafkaAuditEventSender kafkaEventSender;
	private final AuditEventFactory auditEventFactory;

	public void handleStart(AuditJob auditJob) {
		CreateAuditTrailEvent event = auditEventFactory.buildJobAuditEvent(auditJob.action(), JOB_STARTED);
		kafkaEventSender.sendEvent(event);
	}

	public void handleEnd(AuditJob auditJob) {
		CreateAuditTrailEvent event = auditEventFactory.buildJobAuditEvent(auditJob.action(), JOB_FINISHED);
		kafkaEventSender.sendEvent(event);
	}
}

