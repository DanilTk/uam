package com.uap.dlq.messaging.data.mapper;

import com.uap.dlq.messaging.data.document.DlqEventDocument;
import com.uap.dlq.messaging.domain.model.DlqEventMetadata;
import org.mapstruct.Mapper;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface DlqDocumentMapper {

	DlqEventDocument map(DlqEventMetadata metadata);

}
