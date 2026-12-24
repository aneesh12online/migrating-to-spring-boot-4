package com.example.orders;

import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {
    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public List<Order> findAll() {
        return repository.findAll();
    }

    public Order get(long id) {
        return repository.findById(id).orElseThrow(() -> new NoSuchElementException("Order " + id));
    }

    @Transactional
    public Order create(OrderRequest request) {
        return repository.save(new Order(request.customer(), request.total()));
    }
}
