package com.example.carrental.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(title = "Car Rental API", version = "1.0", description = "API for managing cars and converting daily prices from KZT to USD"))

public class OpenApiConfig {
}
