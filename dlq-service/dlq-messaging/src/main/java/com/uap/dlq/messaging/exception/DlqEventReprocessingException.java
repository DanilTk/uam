package com.uap.dlq.messaging.exception;

public class DlqEventReprocessingException extends RuntimeException {

	public DlqEventReprocessingException(String message) {
		super(message);
	}
}
