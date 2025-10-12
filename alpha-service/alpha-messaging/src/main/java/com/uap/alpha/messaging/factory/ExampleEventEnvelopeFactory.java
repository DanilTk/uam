package com.uap.alpha.messaging.factory;

import com.uap.avro.common.Extensions;
import com.uap.avro.common.Header;
import com.uap.avro.common.Processing;
import com.uap.avro.domain.ExampleMetadataEvent;
import com.uap.avro.envelope.ExampleEventEnvelope;
import com.uap.shared.messaging.config.ServiceSagasConfig;
import com.uap.shared.messaging.factory.BaseEnvelopeFactory;
import com.uap.shared.messaging.mapper.SagaMapper;
import com.uap.shared.messaging.processor.SagaProcessor;
import com.uap.shared.util.UuidProvider;
import org.springframework.stereotype.Component;

import static com.uap.shared.messaging.model.SagaName.CREATE_EXAMPLE_EVENT;

@Component
public class ExampleEventEnvelopeFactory extends BaseEnvelopeFactory {

	public ExampleEventEnvelopeFactory(ServiceSagasConfig serviceSagasConfig, UuidProvider uuidProvider,
									   SagaMapper sagaMapper, SagaProcessor sagaProcessor) {
		super(serviceSagasConfig, sagaMapper, sagaProcessor, uuidProvider);
	}

	public ExampleEventEnvelope create(ExampleMetadataEvent body) {
		Header header = getHeader();
		Extensions extensions = getExtensions();
		Processing processing = getProcessingDetail(CREATE_EXAMPLE_EVENT);
		sagaProcessor.initiateStep(processing.getSagaDefinition());

		return ExampleEventEnvelope.newBuilder()
			.setHeader(header)
			.setExtensions(extensions)
			.setProcessing(processing)
			.setBody(body)
			.build();
	}
}
