package com.example.orders;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class OrdersRestTestClientTest {

    @Autowired RestTestClient client;

    @Test
    void seededOrderIsReturnedWithMoneyAsText() {
        client.get().uri("/orders/1").headers(h -> h.setBasicAuth("alice", "alice-pw"))
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.customer").isEqualTo("acme")
                .jsonPath("$.total").isEqualTo("120.50 EUR");
    }

    @Test
    void anonymousIsRejected() {
        client.get().uri("/orders/1").exchange().expectStatus().isUnauthorized();
    }
}
