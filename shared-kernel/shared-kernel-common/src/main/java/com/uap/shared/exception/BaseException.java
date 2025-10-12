package com.uap.shared.exception;

import lombok.Getter;

@Getter
public abstract class BaseException extends RuntimeException {

	protected BaseException(String message) {
		super(message);
	}

	protected BaseException(String message, Throwable throwable) {
		super(message, throwable);
	}

}
