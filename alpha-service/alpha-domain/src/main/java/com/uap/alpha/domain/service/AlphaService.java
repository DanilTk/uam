package com.uap.alpha.domain.service;

import com.uap.alpha.domain.client.EventMessageClient;
import com.uap.alpha.domain.client.OmegaServiceClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AlphaService {
	private final OmegaServiceClient omegaServiceClient;
	private final EventMessageClient messageClient;

	public String pingOmega() {
		return omegaServiceClient.pingOmega();
	}

	public void publishMessage(String text) {
		messageClient.publishExampleEvent(text);
	}
}
