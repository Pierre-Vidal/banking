package com.example.banking.infrastructure.driven.jpa.stock;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StockJpaRepository extends JpaRepository<StockEntity, String> {

    Optional<StockEntity> findByCode(String code);

    boolean existsByCode(String code);
}
