package com.example.banking.infrastructure.driven.jpa.account;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
public interface AccountJpaRepository extends JpaRepository<AccountEntity, String> {

    List<AccountEntity> findByClientId(String clientId);
}
