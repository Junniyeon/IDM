package com.challenge.client_service.controller;

import com.challenge.client_service.model.UserDTO;
import com.challenge.client_service.service.ClientService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * Controlador REST que expone los endpoints del microservicio cliente.
 */
@RestController
@RequestMapping("/api/client")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    /**
     * Endpoint GET /api/client/users
     * Soporta query params opcionales: startsWith e id.
     */
    @GetMapping("/users")
    public Flux<UserDTO> getAllProcessedUsers(
            @RequestParam(value = "startsWith", required = false) String startsWith,
            @RequestParam(value = "id", required = false) Long id) {
        if ((startsWith == null || startsWith.isBlank()) && id == null) {
            return clientService.getUsersFromDataService();
        }
        return clientService.getUsersFromDataService(startsWith, id);
    }

    public Flux<UserDTO> getAllProcessedUsers() {
        return getAllProcessedUsers(null, null);
    }
}