package com.example.banking.infrastructure.driving.rest.dto;

import com.example.banking.domain.model.Stock;

import java.math.BigDecimal;

public record StockDTO(
        String id,
        String name,
        String code,
        BigDecimal price
) {
    public static StockDTO fromDomain(Stock stock) {
        return new StockDTO(
                stock.id(),
                stock.name(),
                stock.code(),
                stock.price()
        );
    }
}
