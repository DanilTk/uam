package com.uap.shared.messaging.config;

import com.uap.shared.messaging.model.SagaDetail;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Map;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "backend")
public class ServiceSagasConfig {
	private Map<String, SagaDetail> sagas;
}