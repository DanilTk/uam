package com.uap.alpha.domain.client;

import org.springframework.stereotype.Component;
import org.springframework.web.service.annotation.GetExchange;

@Component
public interface OmegaServiceClient {

	@GetExchange("/api/v1/ping")
	String pingOmega();

}
