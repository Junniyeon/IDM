package com.challenge.client_service.controller;

import com.challenge.client_service.exception.ExternalServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * Manejador global de excepciones para el API.
 *
 * Aquí respondemos de forma consistente cuando ocurre una
 * {@link ExternalServiceException} y devolvemos un estado HTTP
 * apropiado con el mensaje de error.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ExternalServiceException.class)
    public ResponseEntity<String> handleExternalService(ExternalServiceException ex) {
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(ex.getMessage());
    }
}
