package com.example.reactive;

import java.math.BigDecimal;
import java.time.Instant;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class PriceService {
    public Mono<Price> price(String sku) {
        return Mono.just(new Price(sku, new BigDecimal("9.99"), Instant.parse("2026-12-24T10:00:00Z")));
    }

    public Flux<Price> all() {
        return Flux.just("a", "b").flatMap(this::price);
    }
}
