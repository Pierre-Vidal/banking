package com.example.banking.infrastructure.driven.jpa.account;

import com.example.banking.domain.model.Account;
import com.example.banking.domain.port.AccountRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Adapter JPA pour le repository Account.
 */
@Repository
public class JpaAccountRepositoryAdapter implements AccountRepository {

    private final AccountJpaRepository jpaRepository;

    public JpaAccountRepositoryAdapter(AccountJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Account save(Account account) {
        AccountEntity entity = AccountEntityMapper.toEntity(account);
        AccountEntity savedEntity = jpaRepository.save(entity);
        return AccountEntityMapper.toModel(savedEntity);
    }

    @Override
    public List<Account> findByClientId(String clientId) {
        return jpaRepository.findByClientId(clientId)
                .stream()
                .map(AccountEntityMapper::toModel)
                .toList();
    }
}
