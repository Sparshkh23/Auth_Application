package com.app.auth.authenticator_backend.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Auth Application By Sparsh",
                description = "Generic auth app that cab be used in any application",
                contact = @Contact(
                        name = "Sparsh",
                        url = "https://www.substringtechnologies.com/",
                        email = "support@substringtechnologies.com"
                ),
                version = "1.0",
                summary = "This app is usefull for authentication services"
        ),
        security = {
                @SecurityRequirement(
                        name = "bearerAuth"
                )
        }
)
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer", // It indicates Authorization: Bearer htokenswag
        bearerFormat = "JWT"
)
public class APIDocConfig {



}
