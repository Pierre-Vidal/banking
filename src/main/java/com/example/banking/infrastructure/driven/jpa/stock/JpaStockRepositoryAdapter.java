package com.example.banking.infrastructure.driven.jpa.stock;

import com.example.banking.domain.model.Stock;
import com.example.banking.domain.port.StockRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaStockRepositoryAdapter implements StockRepository {

    private final StockJpaRepository jpaRepository;

    public JpaStockRepositoryAdapter(StockJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Stock save(Stock stock) {
        StockEntity entity = StockEntityMapper.toEntity(stock);
        StockEntity savedEntity = jpaRepository.save(entity);
        return StockEntityMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Stock> findById(String id) {
        return jpaRepository.findById(id)
                .map(StockEntityMapper::toDomain);
    }

    @Override
    public Optional<Stock> findByCode(String code) {
        return jpaRepository.findByCode(code)
                .map(StockEntityMapper::toDomain);
    }

    @Override
    public List<Stock> findAll() {
        return jpaRepository.findAll().stream()
                .map(StockEntityMapper::toDomain)
                .toList();
    }

    @Override
    public boolean existsByCode(String code) {
        return jpaRepository.existsByCode(code);
    }
}
