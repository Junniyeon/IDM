package com.challenge.client_service.service;

import com.challenge.client_service.model.UserDTO;
import com.challenge.client_service.exception.ExternalServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

/**
 * Servicio responsable de comunicarse con el servicio de datos externo
 * y procesar los usuarios de forma reactiva.
 */
@Service
public class ClientService {
    private static final Logger log = LoggerFactory.getLogger(ClientService.class);

    private static final String DEFAULT_PREFIX = "G";

    private static final java.util.function.Supplier<List<UserDTO>> FALLBACK_SUPPLIER = () -> List.of(new UserDTO(-1L, "Sin resultados", ""));

    private final WebClient webClient;

    public ClientService(WebClient webClient) {
        this.webClient = webClient;
    }

    /**
     * API pública: obtiene usuarios usando el prefijo por defecto.
     */
    public Flux<UserDTO> getUsersFromDataService() {
        return getUsersFromDataService(DEFAULT_PREFIX, null);
    }

    /**
     * API pública: obtiene usuarios filtrando por prefijo.
     */
    public Flux<UserDTO> getUsersFromDataService(String startsWith) {
        return getUsersFromDataService(startsWith, null);
    }

    /**
     * API pública: obtiene usuarios filtrando por prefijo e id (si se provee).
     */
    public Flux<UserDTO> getUsersFromDataService(String startsWith, Long id) {
        return this.webClient.get()
                .uri("/users")
                .exchangeToFlux(response -> {
                    if (response.statusCode().is2xxSuccessful()) {
                        return response.bodyToFlux(UserDTO.class);
                    } else {
                        return response.bodyToMono(String.class)
                                .defaultIfEmpty("No body")
                                .flatMapMany(body -> Flux.error(new ExternalServiceException(
                                        "Error from data-service: " + response.statusCode() + " - " + body)));
                    }
                })
                .as(flux -> processUserFlux(flux, startsWith, id));
    }

    Flux<UserDTO> processUserFlux(Flux<UserDTO> source) {
        return processUserFlux(source, DEFAULT_PREFIX, null);
    }

    Flux<UserDTO> processUserFlux(Flux<UserDTO> source, String startsWith) {
        return processUserFlux(source, startsWith, null);
    }

    /**
     * Implementación central del procesamiento: filtra por prefijo y/o id,
     * mapea el nombre y aplica fallback si el flujo queda vacío.
     */
    Flux<UserDTO> processUserFlux(Flux<UserDTO> source, String startsWith, Long id) {
        Consumer<UserDTO> loggerConsumer = user -> log.info("Procesando usuario (stream): {}", user);

        return source
                .filter(user -> {
                    boolean matchId = true;
                    if (id != null) {
                        matchId = Optional.ofNullable(user.id()).map(i -> i.equals(id)).orElse(false);
                    }
                    if (!matchId) return false;
                    if (startsWith == null || startsWith.isBlank()) return true;
                    return Optional.ofNullable(user.name()).orElse("").startsWith(startsWith);
                })
                .map(user -> new UserDTO(user.id(), "Procesado: " + Optional.ofNullable(user.name()).orElse(""), user.email()))
                .switchIfEmpty(Flux.defer(() -> Flux.fromIterable(FALLBACK_SUPPLIER.get())))
                .doOnNext(loggerConsumer)
                .onErrorMap(ex -> {
                    if (ex instanceof ExternalServiceException) return ex;
                    return new ExternalServiceException("Error procesando usuarios", ex);
                });
    }
}