package com.deloitte.project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Entry point for the Project Service application.
 */
@SpringBootApplication
@EnableFeignClients
public class ItsProjectServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ItsProjectServiceApplication.class, args);
	}

}
