package br.com.fiap.upskilling.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Plataforma Upskilling 2030 API")
                .version("1.0.0")
                .description("API RESTful para plataforma de Upskilling/Reskilling - Global Solution FIAP 2025")
                .contact(new Contact()
                    .name("FIAP")
                    .email("contato@fiap.com.br")));
    }
}