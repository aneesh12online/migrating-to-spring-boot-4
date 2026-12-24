package com.example.orders;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;

@AutoConfigureTestRestTemplate
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ProbesTest {

    @Autowired TestRestTemplate rest;

    @Test
    void livenessAndReadinessAreAvailableWithoutKubernetes() {
        assertThat(rest.getForEntity("/actuator/health/liveness", String.class).getBody()).contains("UP");
        assertThat(rest.getForEntity("/actuator/health/readiness", String.class).getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void customIndicatorShowsDetailsOnlyToAdmin() {
        assertThat(rest.getForEntity("/actuator/health", String.class).getBody()).doesNotContain("warehouse");
        assertThat(rest.withBasicAuth("admin", "admin-pw").getForEntity("/actuator/health", String.class).getBody())
                .contains("warehouse").contains("\"slots\":42");
    }
}
