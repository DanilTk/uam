package com.uap.dlq.messaging;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.uap.dlq", "com.uap.shared"})
public class DlqServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(DlqServiceApplication.class, args);
	}
}
