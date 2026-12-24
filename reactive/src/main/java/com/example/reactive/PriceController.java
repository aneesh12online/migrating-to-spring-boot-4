package com.example.reactive;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
public class PriceController {
    private final PriceService service;

    public PriceController(PriceService service) {
        this.service = service;
    }

    @GetMapping("/prices/{sku}")
    Mono<Price> one(@PathVariable String sku) {
        return service.price(sku);
    }

    @GetMapping("/prices")
    Flux<Price> all() {
        return service.all();
    }
}
