package com.uap.omega;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.uap.omega", "com.uap.shared"})
public class OmegaServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(OmegaServiceApplication.class, args);
	}
}