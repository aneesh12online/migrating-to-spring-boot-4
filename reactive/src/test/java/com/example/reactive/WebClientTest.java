package com.example.reactive;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.web.reactive.function.client.WebClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class WebClientTest {

    @LocalServerPort int port;

    @Test
    void webClientReadsAFluxOfPrices() {
        var prices = WebClient.create("http://localhost:" + port).get().uri("/prices")
                .retrieve().bodyToFlux(Price.class).collectList().block();
        assertThat(prices).hasSize(2);
        assertThat(prices.get(0).amount()).isEqualByComparingTo(new BigDecimal("9.99"));
    }
}
