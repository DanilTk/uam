package com.uap.dlq.messaging.domain;

public interface EventMessageClient {

	void publishEvent(String json, String schemaStr, String topicName);

}
