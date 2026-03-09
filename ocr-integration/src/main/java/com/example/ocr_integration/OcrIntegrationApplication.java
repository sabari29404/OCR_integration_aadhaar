package com.example.ocr_integration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class OcrIntegrationApplication {

	public static void main(String[] args) {
		SpringApplication.run(OcrIntegrationApplication.class, args);
	}

}
