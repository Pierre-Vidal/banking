package com.example.banking.domain.usecase;

import com.example.banking.domain.exception.StockNotFoundException;
import com.example.banking.domain.model.Stock;
import com.example.banking.domain.port.StockRepository;

import java.math.BigDecimal;

public class UpdateStock {

    private final StockRepository stockRepository;

    public UpdateStock(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    public Stock update(String id, String name, String code, BigDecimal price) {
        Stock existingStock = stockRepository.findById(id)
                .orElseThrow(() -> new StockNotFoundException("Action non trouvée : " + id));

        Stock updatedStock = new Stock(id, name, code, price);
        return stockRepository.save(updatedStock);
    }
}
