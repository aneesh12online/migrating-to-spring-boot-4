package com.example.orders;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.test.context.support.WithMockUser;

@SpringBootTest
class MethodSecurityTest {

    @Autowired OrderAdminService admin;

    @Test
    @WithMockUser(roles = "USER")
    void userCannotPurge() {
        assertThatThrownBy(() -> admin.purge()).isInstanceOf(AccessDeniedException.class);
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void adminCanPurge() {
        assertThat(admin.purge()).isGreaterThanOrEqualTo(0);
    }
}
