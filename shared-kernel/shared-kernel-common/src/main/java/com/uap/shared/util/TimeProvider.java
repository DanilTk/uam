package com.uap.shared.util;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class TimeProvider {

	public LocalDateTime getInstant() {
		return LocalDateTime.now();
	}

}
