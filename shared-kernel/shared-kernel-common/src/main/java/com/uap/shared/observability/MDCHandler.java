package com.uap.shared.observability;

import org.slf4j.MDC;
import org.springframework.messaging.MessageHeaders;

import java.util.UUID;

import static com.uap.shared.constant.AppConstant.CORRELATION_ID_HEADER;
import static com.uap.shared.constant.AppConstant.IP;
import static com.uap.shared.constant.AppConstant.REQUEST_ID_HEADER;

public class MDCHandler {

	private MDCHandler() {
		//ignore
	}

	public static void extractCorrelationIdAndRequestId(MessageHeaders headers) {
		extractCorrelationId(headers);
		extractRequestId(headers);
	}

	public static void removeCorrelationIdAndRequestId() {
		removeCorrelationId();
		removeRequestId();
	}

	public static String getCorrelationId() {
		return MDC.get(CORRELATION_ID_HEADER);
	}

	public static String getOrCreateCorrelationId() {
		String correlationId = MDC.get(CORRELATION_ID_HEADER);
		if (correlationId == null) {
			correlationId = UUID.randomUUID().toString();
		}
		return correlationId;
	}

	public static String generateCorrelationId() {
		String correlationId = UUID.randomUUID().toString();
		MDC.put(CORRELATION_ID_HEADER, correlationId);
		return correlationId;
	}

	private static void extractCorrelationId(MessageHeaders headers) {
		String correlationId = headers.get(CORRELATION_ID_HEADER, String.class);
		if (correlationId == null) {
			correlationId = UUID.randomUUID().toString();
		}
		MDC.put(CORRELATION_ID_HEADER, correlationId);
	}

	private static void removeCorrelationId() {
		MDC.remove(CORRELATION_ID_HEADER);
	}

	private static void extractRequestId(MessageHeaders headers) {
		String requestId = headers.get(REQUEST_ID_HEADER, String.class);
		MDC.put(REQUEST_ID_HEADER, requestId);
	}

	private static void removeRequestId() {
		MDC.remove(REQUEST_ID_HEADER);
	}

	public static String getSourceIp() {
		return MDC.get(IP);
	}
}
