package com.balu.Doctor_Booking_App.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Patient Management API",
                version = "1.0",
                description = "API for managing patient records and appointments"
        )
)
public class OpenApiConfig {
}
