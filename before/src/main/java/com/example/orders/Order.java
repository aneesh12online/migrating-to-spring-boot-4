package com.example.orders;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String customer;
    private BigDecimal total;
    private String currency;
    @Enumerated(EnumType.STRING)
    private OrderStatus status = OrderStatus.NEW;
    private Instant createdAt = Instant.now();

    protected Order() {}

    public Order(String customer, Money total) {
        this.customer = customer;
        this.total = total.amount();
        this.currency = total.currency();
    }

    public Long getId() { return id; }
    public String getCustomer() { return customer; }
    public Money getTotal() { return new Money(total, currency); }
    public OrderStatus getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
    public void markPaid() { this.status = OrderStatus.PAID; }
}
