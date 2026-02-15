package com.challenge.client_service.exception;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ExternalServiceExceptionTest {

    @Test
    void exception_messageAndCause() {
        ExternalServiceException ex = new ExternalServiceException("msg");
        ExternalServiceException ex2 = new ExternalServiceException("msg2", new RuntimeException("cause"));

        assertThat(ex.getMessage()).isEqualTo("msg");
        assertThat(ex2.getMessage()).isEqualTo("msg2");
        assertThat(ex2.getCause()).isInstanceOf(RuntimeException.class);
    }
}

