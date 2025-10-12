package com.uap.shared.messaging.mapper;

import com.uap.avro.saga.SagaDefinition;
import com.uap.avro.saga.SagaStep;
import com.uap.shared.messaging.model.SagaDetail;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface SagaMapper {

	@Mapping(target = "uuid", expression = "java(java.util.UUID.randomUUID())")
	@Mapping(target = "sagaName", source = "sagaDetail.sagaName")
	@Mapping(target = "sagaStatus", expression = "java(com.uap.avro.saga.SagaStatus.NEW)")
	@Mapping(target = "steps", source = "steps")
	SagaDefinition map(SagaDetail sagaDetail);

	@Mapping(target = "uuid", expression = "java(java.util.UUID.randomUUID())")
	@Mapping(target = "status", expression = "java(com.uap.avro.saga.SagaStepStatus.PENDING)")
	SagaStep map(com.uap.shared.messaging.model.SagaStep sagaStep);

}
