package com.example.firstdemo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class SwaggerConfig {

	@Bean
	public OpenAPI productApi() {
		return new OpenAPI().info(new Info()
				.title("Sample REST API's")
				.description("SpringBoot APP")
				.version("1.0")
				.termsOfService("Terms of service")
				.contact(new Contact().name("MyTest").url("www.MyTest.com").email("MyTest@rtest.com"))
				.license(new License().name("SpringBoot APPproject version 1.0").url("www.MyTest.com")));
	}
}
