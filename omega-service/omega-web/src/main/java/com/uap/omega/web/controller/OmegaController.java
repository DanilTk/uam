package com.uap.omega.web.controller;

import com.uap.shared.audit.annotation.AuditRest;
import com.uap.shared.audit.model.AuditRestAction;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AuditRest(action = AuditRestAction.OMEGA_CONTROLLER)
@RestController
@RequestMapping("/api/v1")
public class OmegaController {

	@GetMapping("/ping")
	public ResponseEntity<String> getData() {
		return ResponseEntity.ok("Omega data retrieved successfully");
	}

	@PostMapping("/ping")
	public ResponseEntity<String> createData(@RequestBody String data) {
		return ResponseEntity.ok("Omega data created successfully: " + data);
	}
}
