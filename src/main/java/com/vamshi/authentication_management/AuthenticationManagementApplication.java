package com.vamshi.authentication_management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.vamshi.authentication_management.client")
public class AuthenticationManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(AuthenticationManagementApplication.class, args);
	}

}
