package com.uap.audit.messaging.mapper;

import com.uap.avro.audit.CreateAuditTrailEvent;
import org.mapstruct.Mapper;

import static com.uap.audit.domain.command.AuditTrailCommand.CreateAuditTrailCommand;
import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface AuditTrailEventMapper {

	CreateAuditTrailCommand map(CreateAuditTrailEvent event);
}
