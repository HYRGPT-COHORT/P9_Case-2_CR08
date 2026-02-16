package com.its.userdetails;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@EnableFeignClients
@EnableDiscoveryClient
@SpringBootApplication
public class ItsUserDetailsApplication {

	public static void main(String[] args) {
		SpringApplication.run(ItsUserDetailsApplication.class, args);
	}
	
	
	@Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

}
