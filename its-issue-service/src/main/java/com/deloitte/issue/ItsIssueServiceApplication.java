package com.deloitte.issue;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Entry point for the Issue Service application.
 */
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.servers.Server;

@SpringBootApplication
@EnableJpaAuditing
@EnableFeignClients
public class ItsIssueServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ItsIssueServiceApplication.class, args);
	}
}
