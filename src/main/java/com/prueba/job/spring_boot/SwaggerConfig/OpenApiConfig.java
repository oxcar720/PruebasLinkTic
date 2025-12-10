package com.prueba.job.spring_boot.SwaggerConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("API de Productos")
                .version("1.0")
                .description("Documentación de la API con JSON:API + API Key"))
            .components(new Components()
                .addSecuritySchemes("apiKeyScheme",
                    new SecurityScheme()
                        .type(SecurityScheme.Type.APIKEY)
                        .name("x-api-key")
                        .in(SecurityScheme.In.HEADER)))
            .addSecurityItem(new SecurityRequirement().addList("apiKeyScheme"));
    }
}
