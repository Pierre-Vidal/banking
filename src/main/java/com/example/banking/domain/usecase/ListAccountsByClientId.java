package com.example.banking.domain.usecase;

import com.example.banking.domain.model.Account;
import com.example.banking.domain.port.AccountRepository;
import java.util.List;


public class ListAccountsByClientId {

    private final AccountRepository accountRepository;

    public ListAccountsByClientId(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public List<Account> findByClientId(String clientId) {
        return accountRepository.findByClientId(clientId);
    }
}

