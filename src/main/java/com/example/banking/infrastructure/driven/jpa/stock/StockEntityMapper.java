package com.example.banking.infrastructure.driven.jpa.stock;

import com.example.banking.domain.model.Stock;

public class StockEntityMapper {

    public static StockEntity toEntity(Stock stock) {
        return new StockEntity(
                stock.id(),
                stock.name(),
                stock.code(),
                stock.price()
        );
    }

    public static Stock toDomain(StockEntity entity) {
        return new Stock(
                entity.getId(),
                entity.getName(),
                entity.getCode(),
                entity.getPrice()
        );
    }
}
