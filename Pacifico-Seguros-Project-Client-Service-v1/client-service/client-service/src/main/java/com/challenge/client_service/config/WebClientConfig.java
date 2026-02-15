package com.challenge.client_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Configuración de beans relacionados con WebClient.
 *
 * Provee un bean {@link WebClient} reutilizable por la aplicación. La URL
 * base está actualmente hardcodeada a "http://localhost:8081" para
 * simplicidad del ejercicio; en un entorno real es recomendable
 * externalizarla en `application.yaml` y usar {@code @Value} o
 * {@link org.springframework.boot.context.properties.ConfigurationProperties}.
 */
@Configuration
public class WebClientConfig {

    /**
     * Bean {@link WebClient} con URL base.
     *
     * @param builder el builder inyectado por Spring
     * @return instancia de WebClient
     */
    @Bean
    public WebClient webClient(WebClient.Builder builder) {
        return builder.baseUrl("http://localhost:8081").build();
    }
}