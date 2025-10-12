package com.uap.shared.messaging.factory;

import com.uap.shared.observability.MDCHandler;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import static com.uap.shared.constant.AppConstant.CORRELATION_ID_HEADER;
import static com.uap.shared.constant.AppConstant.IP;
import static org.springframework.kafka.support.KafkaHeaders.KEY;
import static org.springframework.kafka.support.KafkaHeaders.TOPIC;

public class EventMessageBuilder {
	private static final String SOURCE_TYPE_KEY = "source-type";
	private static final String SOURCE_TYPE_VALUE = "kafka";

	private EventMessageBuilder() {
		//ignore
	}

	public static <T> Message<T> buildMessage(T payload, String topic) {
		return Optional.ofNullable(payload)
			.map(eventPayload -> {
				String correlationId = MDCHandler.getOrCreateCorrelationId();
				String sourceIp = MDCHandler.getSourceIp();

				return MessageBuilder.withPayload(eventPayload)
					.setHeader(KEY, UUID.randomUUID().toString())
					.setHeader(CORRELATION_ID_HEADER, correlationId)
					.setHeader(SOURCE_TYPE_KEY, SOURCE_TYPE_VALUE)
					.setHeader(TOPIC, topic)
					.setHeader(IP, sourceIp)
					.build();
			})
			.orElse(null);
	}

	public static <T> Message<T> buildMessage(T payload, UUID key, String topic) {
		return Optional.ofNullable(payload)
			.map(eventPayload -> {
				String correlationId = MDCHandler.getOrCreateCorrelationId();
				String sourceIp = MDCHandler.getSourceIp();

				return MessageBuilder.withPayload(eventPayload)
					.setHeader(KEY,
						Optional.ofNullable(key).map(Objects::toString).orElse(UUID.randomUUID().toString()))
					.setHeader(CORRELATION_ID_HEADER, correlationId)
					.setHeader(SOURCE_TYPE_KEY, SOURCE_TYPE_VALUE)
					.setHeader(TOPIC, topic)
					.setHeader(IP, sourceIp)
					.build();
			})
			.orElse(null);
	}

	public static <T> Message<T> buildMessage(T payload, UUID key) {
		return Optional.ofNullable(payload)
			.map(eventPayload -> {
				String correlationId = MDCHandler.getOrCreateCorrelationId();
				String sourceIp = MDCHandler.getSourceIp();

				return MessageBuilder.withPayload(eventPayload)
					.setHeader(KEY,
						Optional.ofNullable(key).map(Objects::toString).orElse(UUID.randomUUID().toString()))
					.setHeader(CORRELATION_ID_HEADER, correlationId)
					.setHeader(SOURCE_TYPE_KEY, SOURCE_TYPE_VALUE)
					.setHeader(IP, sourceIp)
					.build();
			})
			.orElse(null);
	}

	public static <T> Message<T> buildMessage(T payload) {
		return Optional.ofNullable(payload)
			.map(eventPayload -> {
				String correlationId = MDCHandler.getOrCreateCorrelationId();
				String sourceIp = MDCHandler.getSourceIp();

				return MessageBuilder.withPayload(eventPayload)
					.setHeader(KEY, UUID.randomUUID().toString())
					.setHeader(CORRELATION_ID_HEADER, correlationId)
					.setHeader(SOURCE_TYPE_KEY, SOURCE_TYPE_VALUE)
					.setHeader(IP, sourceIp)
					.build();
			})
			.orElse(null);
	}

}
