package com.uap.shared.messaging.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SagaDetail {
	private String sagaName;
	private List<SagaStep> steps;
}
