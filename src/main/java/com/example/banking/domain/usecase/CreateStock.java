package com.example.banking.domain.usecase;

import com.example.banking.domain.exception.StockAlreadyExistsException;
import com.example.banking.domain.model.Stock;
import com.example.banking.domain.port.StockRepository;
import de.huxhorn.sulky.ulid.ULID;

import java.math.BigDecimal;

public class CreateStock {

    private final StockRepository stockRepository;
    private final ULID ulid;

    public CreateStock(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
        this.ulid = new ULID();
    }

    public Stock save(String name, String code, BigDecimal price) {
        if (stockRepository.existsByCode(code)) {
            throw new StockAlreadyExistsException("Une action avec le code " + code + " existe déjà");
        }

        String id = ulid.nextULID();
        Stock stock = new Stock(id, name, code, price);
        return stockRepository.save(stock);
    }
}
