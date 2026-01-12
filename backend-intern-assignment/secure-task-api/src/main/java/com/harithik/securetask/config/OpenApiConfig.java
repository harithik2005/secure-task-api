package com.harithik.securetask.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "SecureTask API",
        version = "1.0",
        description = "Secure Task Management API with JWT Authentication"
    )
)
public class OpenApiConfig {
}
