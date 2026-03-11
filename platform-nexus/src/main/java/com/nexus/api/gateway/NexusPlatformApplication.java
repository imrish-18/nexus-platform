package com.nexus.api.gateway;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class NexusPlatformApplication {

	private static final Logger log = LoggerFactory.getLogger(NexusPlatformApplication.class);

	public static void main(String[] args) {

		SpringApplication.run(NexusPlatformApplication.class, args);

		log.info("this is api gateway ..");
	}

}
