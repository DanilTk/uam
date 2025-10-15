package com.uap.dlq.messaging.data.mapper;

import com.uap.dlq.messaging.data.document.DlqEventDocument;
import com.uap.dlq.messaging.domain.model.DlqEventMetadata;
import org.springframework.stereotype.Component;

@Component
public class DlqDocumentMapper {

	public DlqEventDocument map(DlqEventMetadata metadata) {
		return DlqEventDocument.builder()
			.id(metadata.id())
			.topicName(metadata.topicName())
			.sourceSystem(metadata.sourceSystem())
			.eventName(metadata.eventName())
			.schemaName(metadata.schemaName())
			.eventPayload(metadata.eventPayload())
			.retryStatus(metadata.retryStatus())
			.attempt(metadata.attempt())
			.createdAt(metadata.createdAt())
			.updatedAt(metadata.updatedAt())
			.sentAt(metadata.sentAt())
			.errorMessage(metadata.errorMessage())
			.retryReason(metadata.retryReason())
			.retryMaxCount(metadata.retryMaxCount())
			.build();
	}
}
