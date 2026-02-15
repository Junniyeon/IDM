package com.challenge.client_service.controller;

import com.challenge.client_service.model.UserDTO;
import com.challenge.client_service.service.ClientService;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ClientControllerTest {

    @Test
    void getAllProcessedUsers_delegatesToService() {
        ClientService mockService = mock(ClientService.class);
        Flux<UserDTO> flux = Flux.just(
                new UserDTO(1L, "Gabo", "g@example.com"),
                new UserDTO(2L, "Gio", "g2@example.com")
        );
        when(mockService.getUsersFromDataService()).thenReturn(flux);

        ClientController controller = new ClientController(mockService);

        StepVerifier.create(controller.getAllProcessedUsers())
                .expectNextCount(2)
                .verifyComplete();

        verify(mockService).getUsersFromDataService();
    }
}

