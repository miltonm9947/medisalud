package com.medisalud.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI api() {
        return new OpenAPI()
                .info(new Info()
                        .title("MediSalud - API de Agendamiento")
                        .version("1.0.0")
                        .description("API REST para administrar médicos, pacientes y citas médicas.")
                        .contact(new Contact().name("MediSalud")));
    }
}
