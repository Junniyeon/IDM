package com.challenge.client_service.controller;

import com.challenge.client_service.exception.ExternalServiceException;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

class GlobalExceptionHandlerTest {

    @Test
    void handleExternalService_returnsBadGatewayWithMessage() {
        GlobalExceptionHandler handler = new GlobalExceptionHandler();
        ExternalServiceException ex = new ExternalServiceException("upstream error");

        ResponseEntity<String> resp = handler.handleExternalService(ex);

        assertThat(resp.getStatusCodeValue()).isEqualTo(502);
        assertThat(resp.getBody()).isEqualTo("upstream error");
    }
}

