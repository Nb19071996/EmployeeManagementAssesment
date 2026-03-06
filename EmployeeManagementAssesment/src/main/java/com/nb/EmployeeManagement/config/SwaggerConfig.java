package com.nb.EmployeeManagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@Configuration
@EnableSwagger2
public class SwaggerConfig {

	@Bean
	public Docket libraryApi() {
		return new Docket(DocumentationType.SWAGGER_2).apiInfo(apiInfo())
				.groupName("EmployeeManagement-API")
				.select().apis(RequestHandlerSelectors.basePackage("com.nb.EmployeeManagement.controller"))
				.build();
	}

	private ApiInfo apiInfo() {
		return new ApiInfoBuilder().title("Library API")
				.description("Employee Management API reference for developers")
				.termsOfServiceUrl("http://employeemanagement.com")
				.contact(new Contact("Employee Management API", "http://employeemanagement.com", "employeemanagement@gmail.com"))
				.license("Employee Management License")
				.licenseUrl("http://employeemanagement.com")
				.version("1.0")
				.build();
	}
}
