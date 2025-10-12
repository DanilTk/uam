package com.uap.dlq.messaging.kafka;

import com.uap.avro.common.DlqEventEnvelope;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

@Component
@RequiredArgsConstructor
public class KafkaEventConsumer {
	private final KafkaEventHandler handler;

	@Bean
	Consumer<Message<DlqEventEnvelope>> consumeDlqEvent() {
		return handler::handle;
	}
}
