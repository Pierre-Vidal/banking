package com.example.banking.infrastructure.driven.jpa.account;

import com.example.banking.domain.model.Account;

public class AccountEntityMapper {

    public static Account toModel(AccountEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Account(
                entity.getId(),
                entity.getName(),
                entity.getClientId(),
                entity.getAccountType(),
                entity.getBalance()
        );
    }

    public static AccountEntity toEntity(Account account) {
        if (account == null) {
            return null;
        }
        return new AccountEntity(
                account.id(),
                account.name(),
                account.clientId(),
                account.accountType(),
                account.balance()
        );
    }
}
