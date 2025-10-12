package com.uap.alpha.messaging.event;

import com.uap.alpha.domain.client.EventMessageClient;
import com.uap.alpha.messaging.factory.ExampleEventEnvelopeFactory;
import com.uap.alpha.messaging.factory.ExampleEventFactory;
import com.uap.avro.domain.ExampleMetadataEvent;
import com.uap.avro.envelope.ExampleEventEnvelope;
import com.uap.shared.messaging.factory.EventMessageBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class KafkaMessageClient implements EventMessageClient {
	private final ExampleEventFactory exampleEventFactory;
	private final ExampleEventEnvelopeFactory exampleEventEnvelopeFactory;
	private final AlphaKafkaEventSender kafkaEventSender;

	@Override
	public void publishExampleEvent(String text) {
		ExampleMetadataEvent event = exampleEventFactory.create(text);
		ExampleEventEnvelope envelope = exampleEventEnvelopeFactory.create(event);
		Message<ExampleEventEnvelope> message = EventMessageBuilder.buildMessage(envelope);
		kafkaEventSender.sendExampleEvent(message);
	}
}
