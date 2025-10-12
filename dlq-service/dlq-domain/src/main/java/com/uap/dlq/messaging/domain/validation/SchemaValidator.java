package com.uap.dlq.messaging.domain.validation;

public interface SchemaValidator {

	boolean isValidJson(String json, String schemaStr);

	String fetchSchema(String topicName);

}
