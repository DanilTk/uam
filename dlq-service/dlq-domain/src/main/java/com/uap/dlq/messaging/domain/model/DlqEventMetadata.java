package com.uap.dlq.messaging.domain.model;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder(toBuilder = true)
public record DlqEventMetadata(
	String id,
	String topicName,
	String sourceSystem,
	String eventName,
	String schemaName,
	String eventPayload,
	RetryStatus retryStatus,
	Integer attempt,
	LocalDateTime createdAt,
	LocalDateTime updatedAt,
	LocalDateTime sentAt,
	String errorMessage,
	RetryReason retryReason,
	Integer retryMaxCount
) {
}
