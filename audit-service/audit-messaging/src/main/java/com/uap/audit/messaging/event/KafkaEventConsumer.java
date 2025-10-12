package com.uap.audit.messaging.event;

import com.uap.audit.messaging.handler.KafkaEventHandler;
import com.uap.avro.envelope.CreateAuditTrailEventEnvelope;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.Message;

import java.util.function.Consumer;

@Configuration
@RequiredArgsConstructor
public class KafkaEventConsumer {
	private final KafkaEventHandler handler;

	@Bean
	Consumer<Message<CreateAuditTrailEventEnvelope>> consumeCreateAuditTrailEvent() {
		return handler::handle;
	}
}
