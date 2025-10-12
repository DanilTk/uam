package com.uap.beta;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.uap.beta", "com.uap.shared"})
public class BetaServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BetaServiceApplication.class, args);
    }
}
