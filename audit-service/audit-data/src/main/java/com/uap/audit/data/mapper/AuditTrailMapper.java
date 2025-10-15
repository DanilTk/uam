package com.uap.audit.data.mapper;

import com.uap.audit.data.entity.AuditTrailEntity;
import com.uap.shared.util.UuidProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

import static com.uap.audit.domain.command.AuditTrailCommand.CreateAuditTrailCommand;

@Component
@RequiredArgsConstructor
public class AuditTrailMapper {
private final UuidProvider uuidProvider;

	public AuditTrailEntity map(CreateAuditTrailCommand command) {
		return AuditTrailEntity.builder()
			.uuid(uuidProvider.getUuid())
			.userId(command.userId())
			.action(command.action())
			.oldValue(command.oldValue())
			.newValue(command.newValue())
			.status(command.status())
			.sourceIp(command.sourceIp())
			.userAgent(command.userAgent())
			.serviceName(command.serviceName())
			.requestPath(command.requestPath())
			.requestMethod(command.requestMethod())
			.clientAgent(command.clientAgent())
			.actionDate(command.actionDate())
			.correlationId(command.correlationId())
			.createdAt(command.createdAt() != null ? command.createdAt() : LocalDateTime.now())
			.build();
	}
}