package com.uap.audit.data.mapper;

import com.uap.audit.data.entity.AuditTrailEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import static com.uap.audit.domain.command.AuditTrailCommand.CreateAuditTrailCommand;
import static org.mapstruct.MappingConstants.ComponentModel.SPRING;
import static org.mapstruct.ReportingPolicy.IGNORE;

@Mapper(componentModel = SPRING, unmappedTargetPolicy = IGNORE)
public interface AuditTrailMapper {

	@Mapping(target = "uuid", expression = "java(java.util.UUID.randomUUID())")
	@Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")
	AuditTrailEntity map(CreateAuditTrailCommand command);
}