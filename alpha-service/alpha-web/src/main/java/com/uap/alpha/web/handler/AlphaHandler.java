package com.uap.alpha.web.handler;

import com.uap.alpha.domain.service.AlphaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AlphaHandler {
	private final AlphaService alphaService;

	public String ping() {
		return alphaService.pingOmega();
	}

	public void publishMessage(String text) {
		alphaService.publishMessage(text);
	}
}
