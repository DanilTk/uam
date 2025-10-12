package com.uap.alpha.web.controller;

import com.uap.alpha.web.handler.AlphaHandler;
import com.uap.shared.audit.annotation.AuditRest;
import com.uap.shared.audit.model.AuditRestAction;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.HttpStatus.OK;

@AuditRest(action = AuditRestAction.ALPHA_CONTROLLER)
@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class AlphaController {
	private final AlphaHandler handler;

	@GetMapping("/ping")
	public String ping() {
		return handler.ping();
	}

	@PostMapping("/ping")
	public ResponseEntity<String> createData(@RequestBody String data) {
		return ResponseEntity.ok("Alpha data created successfully: " + data);
	}

	@ResponseStatus(OK)
	@PostMapping("/messaging")
	public void publishMessage(@RequestBody String text) {
		handler.publishMessage(text);
	}
}
