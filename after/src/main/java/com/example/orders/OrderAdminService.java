package com.example.orders;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class OrderAdminService {
    private final OrderRepository repository;

    public OrderAdminService(OrderRepository repository) {
        this.repository = repository;
    }

    @PreAuthorize("hasRole('ADMIN')")
    public long purge() {
        long count = repository.count();
        repository.deleteAll();
        return count;
    }
}
