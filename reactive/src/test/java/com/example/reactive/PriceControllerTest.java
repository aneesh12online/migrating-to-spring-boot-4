package com.example.reactive;

import static org.mockito.BDDMockito.given;

import java.math.BigDecimal;
import java.time.Instant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

@WebFluxTest(PriceController.class)
class PriceControllerTest {

    @Autowired WebTestClient client;
    @MockitoBean PriceService service;

    @Test
    void returnsPriceWithIsoDate() {
        given(service.price("abc")).willReturn(Mono.just(new Price("abc", new BigDecimal("1.50"), Instant.parse("2026-12-24T10:00:00Z"))));
        client.get().uri("/prices/abc").exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.sku").isEqualTo("abc")
                .jsonPath("$.amount").isEqualTo(1.5)
                .jsonPath("$.at").isEqualTo("2026-12-24T10:00:00Z");
    }
}
