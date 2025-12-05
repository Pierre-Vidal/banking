package com.example.banking.domain.port;

import com.example.banking.domain.model.Stock;

import java.util.List;
import java.util.Optional;

public interface StockRepository {
    Stock save(Stock stock);
    Optional<Stock> findById(String id);
    Optional<Stock> findByCode(String code);
    List<Stock> findAll();
    boolean existsByCode(String code);
}
