package com.uap.dlq.messaging.domain.model;

public enum RetryStatus {
	NEW,
	RETRYING,
	MANUAL_REQUIRED,
	PERMAFAIL,
	FAILED,
	ERROR
}
