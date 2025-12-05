package com.example.banking.infrastructure.driven.jpa.account;

import com.example.banking.domain.model.AccountType;
import jakarta.persistence.*;

@Entity
@Table(name = "accounts")
public class AccountEntity {

    @Id
    @Column(name = "id", length = 26, nullable = false)
    private String id;

    @Column(name = "name", length = 100, nullable = false)
    private String name;

    @Column(name = "client_id", length = 26, nullable = false)
    private String clientId;

    @Enumerated(EnumType.STRING)
    @Column(name = "account_type", length = 20, nullable = false)
    private AccountType accountType;

    @Column(name = "balance", nullable = false)
    private double balance;

    // obligatoire pour JPA
    protected AccountEntity() {
    }

    // Constructeur
    public AccountEntity(String id, String name, String clientId, AccountType accountType, double balance) {
        this.id = id;
        this.name = name;
        this.clientId = clientId;
        this.accountType = accountType;
        this.balance = balance;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getClientId() {
        return clientId;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    // Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
