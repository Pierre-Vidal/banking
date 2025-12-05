package com.example.banking.domain.usecase;

import com.example.banking.domain.exception.ClientNotFoundException;
import com.example.banking.domain.model.Account;
import com.example.banking.domain.model.AccountType;
import com.example.banking.domain.port.AccountRepository;
import com.example.banking.domain.port.ClientRepository;
import de.huxhorn.sulky.ulid.ULID;

public class CreateAccount {

    private final AccountRepository accountRepository;
    private final ClientRepository clientRepository;
    private final ULID ulidGenerator = new ULID();

    public CreateAccount(AccountRepository accountRepository, ClientRepository clientRepository) {
        this.accountRepository = accountRepository;
        this.clientRepository = clientRepository;
    }

    public Account save(String name, String clientId, AccountType accountType, double initialBalance) {

        // On ne peut créer un compte que pour un client existant
        if (!clientRepository.findById(clientId).isPresent()) {
            throw new ClientNotFoundException(clientId);
        }


        String id = ulidGenerator.nextULID();

        Account account = new Account(id, name, clientId, accountType, initialBalance);
        return accountRepository.save(account);
    }
}