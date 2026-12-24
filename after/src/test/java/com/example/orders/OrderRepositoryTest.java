package com.example.orders;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

@DataJpaTest
class OrderRepositoryTest {

    @Autowired OrderRepository repository;

    @Test
    void migrationSeedsOneOrderAndQueryWorks() {
        repository.save(new Order("zed", new Money(new BigDecimal("5"), "EUR")));
        assertThat(repository.findByCustomerOrderByIdAsc("acme")).hasSize(1);
        assertThat(repository.findByCustomerOrderByIdAsc("zed")).hasSize(1);
    }
}
