package com.challenge.client_service.exception;

/**
 * Excepción runtime que representa un error proveniente de un servicio
 * externo (por ejemplo, respuestas no-2xx al llamar con WebClient) o
 * errores durante el procesamiento reactivo.
 *
 * Esta excepción es unchecked para simplificar la propagación en flujos
 * reactivos y ser manejada por un {@code @ControllerAdvice} central.
 */
public class ExternalServiceException extends RuntimeException {
    public ExternalServiceException(String message) {
        super(message);
    }

    public ExternalServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
