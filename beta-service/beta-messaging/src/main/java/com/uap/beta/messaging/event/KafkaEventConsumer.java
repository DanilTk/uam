package com.uap.beta.messaging.event;

import com.uap.avro.envelope.ExampleEventEnvelope;
import com.uap.beta.messaging.handler.KafkaEventHandler;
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
	Consumer<Message<ExampleEventEnvelope>> consumeExampleEvent() {
		return handler::handle;
	}
}
