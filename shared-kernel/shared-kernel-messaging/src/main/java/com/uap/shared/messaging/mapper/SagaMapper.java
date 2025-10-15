package com.uap.shared.messaging.mapper;

import com.uap.avro.saga.SagaDefinition;
import com.uap.avro.saga.SagaStatus;
import com.uap.avro.saga.SagaStep;
import com.uap.shared.messaging.model.SagaDetail;
import com.uap.shared.util.UuidProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

import static com.uap.avro.saga.SagaStepStatus.PENDING;

@Component
@RequiredArgsConstructor
public class SagaMapper {
private final UuidProvider uuidProvider;

	public SagaDefinition map(SagaDetail sagaDetail) {
		List<SagaStep> avroSteps = sagaDetail.getSteps().stream()
			.map(this::mapSagaStep)
			.toList();

		return SagaDefinition.newBuilder()
			.setUuid(uuidProvider.getUuid())
			.setSagaName(sagaDetail.getSagaName())
			.setSagaStatus(SagaStatus.NEW)
			.setSteps(avroSteps)
			.build();
	}

	public com.uap.avro.saga.SagaStep mapSagaStep(com.uap.shared.messaging.model.SagaStep sagaStep) {
		return SagaStep.newBuilder()
			.setUuid(uuidProvider.getUuid())
			.setStepName(sagaStep.getStepName())
			.setTopicName(sagaStep.getTopicName())
			.setServiceName(sagaStep.getServiceName())
			.setStatus(PENDING)
			.setCompensatable(sagaStep.isCompensatable())
			.setCompensationStep(sagaStep.getCompensationStep())
			.build();
	}
}
