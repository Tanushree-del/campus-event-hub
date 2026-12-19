package com.campus.eventhub.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI campusEventHubOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Smart Campus Event & Ticket Management API")
                        .description("REST API for managing campus users, events, ticket registrations, and check-ins")
                        .version("1.0.0"));
    }
}
