package com.uap.shared.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ProcessingStep {
	OUT_DLQ_RETRY_EVENT("out-dlq-retry-event"),
	IN_DLQ_EVENT("in-dlq-event"),
	OUT_CREATE_AUDIT_TRAIL("out-create-audit-trail"),
	IN_CREATE_AUDIT_TRAIL("in-create-audit-trail"),
	OUT_CREATE_EXAMPLE_EVENT("out-create-example-event"),
	IN_CREATE_EXAMPLE_EVENT("in-create-example-event");

	private final String value;
}
