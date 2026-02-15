package com.challenge.client_service.config;

import org.junit.jupiter.api.Test;
import org.springframework.web.reactive.function.client.WebClient;

import static org.assertj.core.api.Assertions.assertThat;

class WebClientConfigTest {

    @Test
    void webClientBean_buildsWithBaseUrl() {
        WebClientConfig cfg = new WebClientConfig();
        WebClient client = cfg.webClient(WebClient.builder());

        assertThat(client).isNotNull();
    }
}

