package com.uap.dlq.messaging.config;

import io.confluent.kafka.schemaregistry.client.CachedSchemaRegistryClient;
import io.confluent.kafka.schemaregistry.client.SchemaRegistryClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SchemaRegistryConfig {
	private static final int MAX_SCHEMAS_PER_SUBJECT = 1000;

	@Value("${common.kafka.schema-registry-url}")
	private String schemaRegistryUrl;

	@Bean
	public SchemaRegistryClient schemaRegistryClient() {
		return new CachedSchemaRegistryClient(schemaRegistryUrl, MAX_SCHEMAS_PER_SUBJECT);
	}
}
