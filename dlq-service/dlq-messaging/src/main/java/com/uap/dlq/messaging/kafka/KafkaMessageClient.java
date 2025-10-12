package com.uap.dlq.messaging.kafka;

import com.uap.dlq.messaging.domain.EventMessageClient;
import com.uap.dlq.messaging.exception.DlqEventReprocessingException;
import com.uap.shared.messaging.factory.EventMessageBuilder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.avro.Schema;
import org.apache.avro.generic.GenericDatumReader;
import org.apache.avro.generic.GenericRecord;
import org.apache.avro.io.Decoder;
import org.apache.avro.io.DecoderFactory;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaMessageClient implements EventMessageClient {
	private final DlqKafkaEventSender kafkaEventSender;

	@Override
	public void publishEvent(String json, String schemaStr, String topicName) {
		Schema schema = new Schema.Parser().parse(schemaStr);
		GenericDatumReader<GenericRecord> reader = new GenericDatumReader<>(schema);

		try {
			Decoder decoder = DecoderFactory.get().jsonDecoder(schema, json);
			GenericRecord record = reader.read(null, decoder);

			Message<GenericRecord> message = EventMessageBuilder.buildMessage(record, topicName);
			kafkaEventSender.sendRetryGenericEvent(message);

		} catch (Exception e) {
			log.error("Error reprocessing dlq event", e);
			throw new DlqEventReprocessingException("Error reprocessing dlq event");
		}
	}
}
