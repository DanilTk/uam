package com.uap.audit.domain.command;

import lombok.Builder;

import java.time.LocalDateTime;

public interface AuditTrailCommand {

	@Builder(toBuilder = true)
	record CreateAuditTrailCommand(
		String userId,
		String action,
		String userName,
		String targetEntity,
		String targetId,
		String oldValue,
		String newValue,
		String status,
		String errorMessage,
		String sourceIp,
		String userAgent,
		String serviceName,
		String correlationId,
		String requestPath,
		String requestMethod,
		String clientAgent,
		LocalDateTime actionDate,
		LocalDateTime createdAt
	) {
	}
}