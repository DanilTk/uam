package com.uap.dlq.messaging.data.document;

import com.uap.dlq.messaging.domain.model.RetryReason;
import com.uap.dlq.messaging.domain.model.RetryStatus;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;

@Getter
@Setter
@Document
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class DlqEventDocument {

	@Id
	private String id;

	@Field(name = "topic_name")
	private String topicName;

	@Field(name = "source_system")
	private String sourceSystem;

	@Field(name = "event_name")
	private String eventName;

	@Field(name = "schema_name")
	private String schemaName;

	@Field(name = "event_payload")
	private String eventPayload;

	@Field(name = "retry_status")
	private RetryStatus retryStatus;

	@Field(name = "attempt")
	private Integer attempt;

	@Field(name = "created_at")
	private LocalDateTime createdAt;

	@Field(name = "updated_at")
	private LocalDateTime updatedAt;

	@Field(name = "sent_at")
	private LocalDateTime sentAt;

	@Field(name = "error_message")
	private String errorMessage;

	@Field(name = "retry_reason")
	private RetryReason retryReason;

	@Field(name = "retry_max_count")
	private Integer retryMaxCount;

}
