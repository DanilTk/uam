package com.uap.audit.messaging.mapper;

import com.uap.avro.audit.CreateAuditTrailEvent;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

import static com.uap.audit.domain.command.AuditTrailCommand.CreateAuditTrailCommand;

@Component
public class AuditTrailEventMapper {

	public CreateAuditTrailCommand map(CreateAuditTrailEvent event) {
		return CreateAuditTrailCommand.builder()
			.userId(event.getUserId())
			.action(event.getAction())
			.userName(event.getUserName())
			.targetEntity(event.getTargetEntity())
			.targetId(event.getTargetId())
			.oldValue(event.getOldValue())
			.newValue(event.getNewValue())
			.status(event.getStatus())
			.errorMessage(event.getErrorMessage())
			.sourceIp(event.getSourceIp())
			.userAgent(event.getUserAgent())
			.serviceName(event.getServiceName())
			.correlationId(event.getCorrelationId())
			.requestPath(event.getRequestPath())
			.requestMethod(event.getRequestMethod())
			.clientAgent(event.getClientAgent())
			.actionDate(event.getActionDate())
			.createdAt(event.getCreatedAt())
			.build();
	}
}
