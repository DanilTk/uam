package com.uap.alpha.messaging.event;

import com.uap.avro.envelope.ExampleEventEnvelope;
import com.uap.shared.audit.annotation.AuditKafkaSender;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import static com.uap.alpha.messaging.event.BindingName.EXAMPLE_OUT_BINDING;
import static com.uap.shared.model.ProcessingStep.OUT_CREATE_EXAMPLE_EVENT;

@Component
@RequiredArgsConstructor
public class AlphaKafkaEventSender {
	private final StreamBridge streamBridge;

	@AuditKafkaSender(action = OUT_CREATE_EXAMPLE_EVENT)
	public void sendExampleEvent(Message<ExampleEventEnvelope> message) {
		streamBridge.send(EXAMPLE_OUT_BINDING.getBindingName(), message);
	}
}
