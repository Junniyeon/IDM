package com.challenge.client_service.service;

import com.challenge.client_service.exception.ExternalServiceException;
import com.challenge.client_service.model.UserDTO;
import org.junit.jupiter.api.Test;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

class ClientServiceTest {

    private final ClientService service = new ClientService(WebClient.create());

    @Test
    void processUserFlux_filtersAndMaps() {
        Flux<UserDTO> source = Flux.just(
                new UserDTO(1L, "Gabriel", "g@example.com"),
                new UserDTO(2L, "Ana", "a@example.com"),
                new UserDTO(3L, "Gonzalo", "g2@example.com")
        );

        Flux<UserDTO> result = service.processUserFlux(source);

        StepVerifier.create(result)
                .expectNextMatches(u -> u.name().equals("Procesado: Gabriel") && u.email().equals("g@example.com"))
                .expectNextMatches(u -> u.name().equals("Procesado: Gonzalo") && u.email().equals("g2@example.com"))
                .verifyComplete();
    }

    @Test
    void processUserFlux_mapsRuntimeExceptionToExternalServiceException() {
        Flux<UserDTO> source = Flux.error(new RuntimeException("boom"));

        StepVerifier.create(service.processUserFlux(source))
                .expectErrorMatches(throwable -> throwable instanceof ExternalServiceException && throwable.getMessage().contains("Error procesando usuarios"))
                .verify();
    }

    @Test
    void processUserFlux_returnsFallbackWhenEmpty() {
        // Fuente con usuarios que no cumplen el prefijo 'Z'
        Flux<UserDTO> source = Flux.just(
                new UserDTO(1L, "Ana", "a@example.com"),
                new UserDTO(2L, "Beto", "b@example.com")
        );

        // Aplicamos filtro por prefijo 'Z' que no coincide con ninguno => debe activarse el fallback
        StepVerifier.create(service.processUserFlux(source, "Z", null))
                .expectNextMatches(u -> u.id().equals(-1L) && u.name().equals("Sin resultados"))
                .verifyComplete();
    }
}
