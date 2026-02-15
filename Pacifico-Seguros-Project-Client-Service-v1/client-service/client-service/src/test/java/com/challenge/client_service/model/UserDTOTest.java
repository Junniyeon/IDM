package com.challenge.client_service.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UserDTOTest {

    @Test
    void record_componentsAndEquality() {
        UserDTO a = new UserDTO(1L, "Gabriel", "g@x.com");
        UserDTO b = new UserDTO(1L, "Gabriel", "g@x.com");
        UserDTO c = new UserDTO(2L, "Other", "o@x.com");

        assertThat(a.id()).isEqualTo(1L);
        assertThat(a.name()).isEqualTo("Gabriel");
        assertThat(a.email()).isEqualTo("g@x.com");

        assertThat(a).isEqualTo(b);
        assertThat(a).isNotEqualTo(c);
        assertThat(a.toString()).contains("Gabriel");
    }
}

