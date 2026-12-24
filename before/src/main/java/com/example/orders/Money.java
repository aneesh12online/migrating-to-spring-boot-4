package com.example.orders;

import java.math.BigDecimal;

/** A small value type that the application serializes as "12.50 EUR". */
public record Money(BigDecimal amount, String currency) {
    public static Money parse(String text) {
        String[] parts = text.trim().split(" ");
        return new Money(new BigDecimal(parts[0]), parts[1]);
    }

    @Override
    public String toString() {
        return amount.setScale(2, java.math.RoundingMode.HALF_UP).toPlainString() + " " + currency;
    }
}
