package com.example.orders;

import static org.assertj.core.api.Assertions.assertThat;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;

@JsonTest
class MoneyJsonTest {

    @Autowired ObjectMapper mapper;

    @Test
    void writesMoneyAsText() throws Exception {
        assertThat(mapper.writeValueAsString(new Money(new BigDecimal("7"), "EUR"))).isEqualTo("\"7.00 EUR\"");
    }

    @Test
    void readsMoneyFromText() throws Exception {
        Money money = mapper.readValue("\"19.99 USD\"", Money.class);
        assertThat(money.amount()).isEqualByComparingTo("19.99");
        assertThat(money.currency()).isEqualTo("USD");
    }
}
