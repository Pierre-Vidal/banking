package com.example.banking.domain.port;

import com.example.banking.domain.model.Account;
import java.util.List;

public interface AccountRepository {

    Account save(Account account);

    List<Account> findByClientId(String clientId);
}