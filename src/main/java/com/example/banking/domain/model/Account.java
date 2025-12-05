package com.example.banking.domain.model;

public record Account(
        String id,
        String name,
        String clientId,
        AccountType accountType,
        double balance
) {

    public Account {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("L'identifiant du compte ne peut pas être null ou vide");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Le nom du compte ne peut pas être null ou vide");
        }
        if (clientId == null || clientId.isBlank()) {
            throw new IllegalArgumentException("L'identifiant du client ne peut pas être null ou vide");
        }
        if (accountType == null) {
            throw new IllegalArgumentException("Le type de compte ne peut pas être null");
        }
    }
}