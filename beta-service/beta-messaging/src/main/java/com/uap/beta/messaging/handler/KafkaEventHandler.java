package com.uap.beta.messaging.handler;

import com.uap.avro.common.Processing;
import com.uap.avro.envelope.ExampleEventEnvelope;
import com.uap.shared.audit.annotation.AuditKafka;
import com.uap.shared.messaging.processor.SagaProcessor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import static com.uap.shared.model.ProcessingStep.IN_CREATE_EXAMPLE_EVENT;

@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaEventHandler {
	private final SagaProcessor sagaProcessor;

	@AuditKafka(action = IN_CREATE_EXAMPLE_EVENT)
	public void handle(Message<ExampleEventEnvelope> event) {
		ExampleEventEnvelope payload = event.getPayload();
		Processing processing = payload.getProcessing();
		sagaProcessor.advanceStep(processing.getSagaDefinition());
		//logic executed
		sagaProcessor.advanceStep(processing.getSagaDefinition());
	}
}
