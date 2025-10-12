package com.uap.audit.data.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "audit_trail")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditTrailEntity {

	@Id
	@Column(name = "uuid", nullable = false)
	@NonNull
	private UUID uuid;

	@Column(name = "user_id", nullable = false, length = 100)
	private String userId;

	@Column(name = "action", nullable = false, length = 100)
	private String action;

	@Column(name = "old_value", columnDefinition = "text")
	private String oldValue;

	@Column(name = "new_value", columnDefinition = "text")
	private String newValue;

	@Column(name = "status", length = 20)
	private String status;

	@Column(name = "source_ip", length = 45)
	private String sourceIp;

	@Column(name = "user_agent", columnDefinition = "text")
	private String userAgent;

	@Column(name = "service_name", length = 100)
	private String serviceName;

	@Column(name = "request_path", length = 255)
	private String requestPath;

	@Column(name = "request_method", length = 100)
	private String requestMethod;

	@Column(name = "client_agent", length = 255)
	private String clientAgent;

	@Column(name = "action_date")
	private LocalDateTime actionDate;

	@Column(name = "correlation_id", length = 100)
	private String correlationId;

	@Column(name = "created_at")
	private LocalDateTime createdAt;
}
