package com.uap.shared.audit.factory;

import com.uap.avro.audit.CreateAuditTrailEvent;
import com.uap.avro.common.Extensions;
import com.uap.avro.common.Header;
import com.uap.avro.common.Processing;
import com.uap.avro.envelope.CreateAuditTrailEventEnvelope;
import com.uap.shared.messaging.factory.BaseEnvelopeFactory;
import com.uap.shared.messaging.mapper.SagaMapper;
import com.uap.shared.messaging.config.ServiceSagasConfig;
import com.uap.shared.messaging.processor.SagaProcessor;
import com.uap.shared.util.UuidProvider;
import org.springframework.stereotype.Component;

@Component
public class AuditEnvelopeFactory extends BaseEnvelopeFactory {

	public AuditEnvelopeFactory(ServiceSagasConfig serviceSagasConfig, UuidProvider uuidProvider, SagaMapper mapper,
								SagaProcessor sagaProcessor) {
		super(serviceSagasConfig, mapper, sagaProcessor, uuidProvider);
	}

	public CreateAuditTrailEventEnvelope create(CreateAuditTrailEvent body) {
		Header header = getHeader();
		Extensions extensions = getExtensions();
		Processing processing = getProcessingDetail();

		return CreateAuditTrailEventEnvelope.newBuilder()
			.setHeader(header)
			.setProcessing(processing)
			.setExtensions(extensions)
			.setBody(body)
			.build();
	}
}


