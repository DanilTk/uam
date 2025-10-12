package com.uap.dlq.messaging.validation;

import com.uap.dlq.messaging.domain.validation.SchemaValidator;
import io.confluent.kafka.schemaregistry.client.SchemaRegistryClient;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.apache.avro.Schema;
import org.apache.avro.generic.GenericDatumReader;
import org.apache.avro.generic.GenericRecord;
import org.apache.avro.io.Decoder;
import org.apache.avro.io.DecoderFactory;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RegistrySchemaValidator implements SchemaValidator {
	private static final String SCHEMA_NAME_SUFFIX = "-value";

	private final SchemaRegistryClient schemaRegistryClient;

	@Override
	public boolean isValidJson(String json, String schemaStr) {
		Schema schema = new Schema.Parser().parse(schemaStr);

		try {
			GenericDatumReader<GenericRecord> reader = new GenericDatumReader<>(schema);
			Decoder decoder = DecoderFactory.get().jsonDecoder(schema, json);
			reader.read(null, decoder);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	@Override
	@SneakyThrows
	public String fetchSchema(String topicName) {
		String fullSchemaName = topicName + SCHEMA_NAME_SUFFIX;
		int latestVersion = schemaRegistryClient.getLatestSchemaMetadata(fullSchemaName).getVersion();
		return schemaRegistryClient.getSchemaMetadata(fullSchemaName, latestVersion).getSchema();
	}
}
