package com.uap.shared.messaging.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SagaStep {
	private String stepName;
	private String serviceName;
	private String topicName;
	private boolean compensatable;
	private String compensationStep;
}
