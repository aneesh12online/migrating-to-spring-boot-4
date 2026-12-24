package com.example.orders;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@AutoConfigureTestRestTemplate
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class OrdersIntegrationTest {

    @Autowired TestRestTemplate rest;

    @Test
    void createsAndReadsAnOrder() {
        var client = rest.withBasicAuth("alice", "alice-pw");
        ResponseEntity<String> created = client.postForEntity("/orders",
                new OrderRequest("globex", new Money(new java.math.BigDecimal("42"), "USD")), String.class);
        assertThat(created.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(created.getBody()).contains("\"total\":\"42.00 USD\"").contains("\"status\":\"NEW\"");
        assertThat(created.getBody()).doesNotContain("null");
        assertThat(created.getBody()).containsPattern("\"createdAt\":\"\\d{4}-\\d{2}-\\d{2}T");
    }

    @Test
    void healthIsPublicButMetricsNeedAdmin() {
        assertThat(rest.getForEntity("/actuator/health", String.class).getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(rest.getForEntity("/actuator/metrics", String.class).getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);
        assertThat(rest.withBasicAuth("admin", "admin-pw").getForEntity("/actuator/metrics", String.class)
                .getStatusCode()).isEqualTo(HttpStatus.OK);
    }
}
