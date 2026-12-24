package com.example.orders;

import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component("warehouse")
class WarehouseHealthIndicator implements HealthIndicator {
    @Override
    public Health health() {
        return Health.up().withDetail("slots", 42).build();
    }
}
