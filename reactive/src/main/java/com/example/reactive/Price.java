package com.example.reactive;

import java.math.BigDecimal;
import java.time.Instant;

public record Price(String sku, BigDecimal amount, Instant at) {}
