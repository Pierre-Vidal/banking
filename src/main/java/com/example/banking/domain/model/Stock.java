package com.example.banking.domain.model;

import java.math.BigDecimal;

public record Stock(
        String id,
        String name,
        String code,
        BigDecimal price
) {
}
