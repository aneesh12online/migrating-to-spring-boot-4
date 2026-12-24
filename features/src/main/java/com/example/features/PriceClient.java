package com.example.features;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

/** A declarative HTTP service client: an interface, no implementation class. */
@HttpExchange("/prices")
public interface PriceClient {
    @GetExchange("/{sku}")
    String price(@PathVariable String sku);
}
