package com.api.gateway;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@Slf4j
@SpringBootApplication
@EnableDiscoveryClient
public class SpringCloudApiGatewayApplication {

	public static void main(String[] args) {

		SpringApplication.run(SpringCloudApiGatewayApplication.class, args);

//		log.info("this is api gateway service ..");
	}

}
