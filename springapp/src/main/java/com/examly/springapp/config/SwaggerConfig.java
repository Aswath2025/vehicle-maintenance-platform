package com.examly.springapp.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(title = "Spring Boot API", version = "1.0",
description = "API Documentation using Swagger"))
public class SwaggerConfig {
}


