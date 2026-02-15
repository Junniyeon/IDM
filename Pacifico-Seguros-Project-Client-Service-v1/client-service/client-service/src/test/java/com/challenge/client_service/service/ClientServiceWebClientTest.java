package com.challenge.client_service.service;

import com.challenge.client_service.exception.ExternalServiceException;
import com.challenge.client_service.model.UserDTO;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.function.Function;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ClientServiceWebClientTest {

    @Test
    void getUsersFromDataService_handles2xxResponse() {
        WebClient webClient = mock(WebClient.class);
        WebClient.RequestHeadersUriSpec uriSpec = mock(WebClient.RequestHeadersUriSpec.class);
        WebClient.RequestHeadersSpec headersSpec = mock(WebClient.RequestHeadersSpec.class);

        when(webClient.get()).thenReturn(uriSpec);
        when(uriSpec.uri("/users")).thenReturn(headersSpec);

        when(headersSpec.exchangeToFlux(any())).thenAnswer(invocation -> {
            Function<ClientResponse, Flux<UserDTO>> fn = invocation.getArgument(0);
            ClientResponse response = mock(ClientResponse.class);
            when(response.statusCode()).thenReturn(HttpStatus.OK);
            when(response.bodyToFlux(UserDTO.class)).thenReturn(Flux.just(new UserDTO(1L, "Gabriel", "g@x.com")));
            return fn.apply(response);
        });

        ClientService service = new ClientService(webClient);

        StepVerifier.create(service.getUsersFromDataService())
                .expectNextMatches(u -> u.name().contains("Procesado") || u.name().startsWith("Procesado"))
                .verifyComplete();
    }

    @Test
    void getUsersFromDataService_handlesNon2xxResponse() {
        WebClient webClient = mock(WebClient.class);
        WebClient.RequestHeadersUriSpec uriSpec = mock(WebClient.RequestHeadersUriSpec.class);
        WebClient.RequestHeadersSpec headersSpec = mock(WebClient.RequestHeadersSpec.class);

        when(webClient.get()).thenReturn(uriSpec);
        when(uriSpec.uri("/users")).thenReturn(headersSpec);

        when(headersSpec.exchangeToFlux(any())).thenAnswer(invocation -> {
            Function<ClientResponse, Flux<UserDTO>> fn = invocation.getArgument(0);
            ClientResponse response = mock(ClientResponse.class);
            when(response.statusCode()).thenReturn(HttpStatus.BAD_REQUEST);
            when(response.bodyToMono(String.class)).thenReturn(Mono.just("bad request from upstream"));
            return fn.apply(response);
        });

        ClientService service = new ClientService(webClient);

        StepVerifier.create(service.getUsersFromDataService())
                .expectErrorMatches(throwable -> throwable instanceof ExternalServiceException && throwable.getMessage().contains("data-service"))
                .verify();
    }
}
