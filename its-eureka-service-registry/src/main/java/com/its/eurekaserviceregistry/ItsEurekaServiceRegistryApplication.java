package com.its.eurekaserviceregistry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class ItsEurekaServiceRegistryApplication {

	public static void main(String[] args) {
		SpringApplication.run(ItsEurekaServiceRegistryApplication.class, args);
	}

}
