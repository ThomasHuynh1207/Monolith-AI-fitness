package com.tuan.fitnessmonolith.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI fitnessAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Fitness AI Assistant API")
                        .description("API for Fitness & Nutrition Assistant System")
                        .version("1.0"));
    }
}