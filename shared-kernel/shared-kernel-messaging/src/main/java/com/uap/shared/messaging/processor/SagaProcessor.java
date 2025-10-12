package com.uap.shared.messaging.processor;

import com.uap.avro.saga.SagaDefinition;
import com.uap.avro.saga.SagaStep;
import com.uap.avro.saga.SagaStepStatus;
import com.uap.shared.util.TimeProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

import static com.uap.avro.saga.SagaStatus.COMPLETED;
import static com.uap.avro.saga.SagaStatus.IN_PROGRESS;
import static com.uap.avro.saga.SagaStatus.NEW;
import static com.uap.avro.saga.SagaStepStatus.ACTIVE;
import static com.uap.avro.saga.SagaStepStatus.PENDING;

@Component
@RequiredArgsConstructor
public class SagaProcessor {
	private final TimeProvider timeProvider;

	public void initiateStep(SagaDefinition sagaDefinition) {
		sagaDefinition.getSteps().stream()
			.findFirst()
			.stream()
			.forEach($ -> {
				$.setStatus(ACTIVE);
				$.setEventTimestamp(timeProvider.getInstant());
			});
	}

	public void advanceStep(SagaDefinition sagaDefinition) {
		List<SagaStep> steps = sagaDefinition.getSteps();

		for (int i = 0; i < steps.size(); i++) {
			SagaStep current = steps.get(i);

			if (current.getStatus() == ACTIVE) {
				// Mark current as completed
				current.setStatus(SagaStepStatus.COMPLETED);
				current.setEventTimestamp(timeProvider.getInstant());

				// Activate next step if exists
				if (i + 1 < steps.size()) {
					SagaStep next = steps.get(i + 1);
					if (next.getStatus() == PENDING) {
						next.setStatus(ACTIVE);
						next.setEventTimestamp(timeProvider.getInstant());
					}

					//  Update saga status to IN_PROGRESS if it was NEW
					if (sagaDefinition.getSagaStatus() == NEW) {
						sagaDefinition.setSagaStatus(IN_PROGRESS);
					}
				}
				// Last step — complete saga
				else {
					sagaDefinition.setSagaStatus(COMPLETED);
				}
				break;
			}
		}
	}

}
