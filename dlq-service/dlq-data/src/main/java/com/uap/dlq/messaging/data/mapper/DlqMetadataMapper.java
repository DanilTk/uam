package com.uap.dlq.messaging.data.mapper;

import com.uap.dlq.messaging.data.document.DlqEventDocument;
import com.uap.dlq.messaging.domain.model.DlqEventMetadata;
import org.springframework.stereotype.Component;

@Component
public class DlqMetadataMapper {

	public DlqEventMetadata map(DlqEventDocument document) {
		return DlqEventMetadata.builder()
			.id(document.getId())
			.topicName(document.getTopicName())
			.sourceSystem(document.getSourceSystem())
			.eventName(document.getEventName())
			.schemaName(document.getSchemaName())
			.eventPayload(document.getEventPayload())
			.retryStatus(document.getRetryStatus())
			.attempt(document.getAttempt())
			.createdAt(document.getCreatedAt())
			.updatedAt(document.getUpdatedAt())
			.sentAt(document.getSentAt())
			.errorMessage(document.getErrorMessage())
			.retryReason(document.getRetryReason())
			.retryMaxCount(document.getRetryMaxCount())
			.build();
	}
}
