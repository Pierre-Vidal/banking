package com.example.banking.domain.model;

public enum AccountType {
    COURANT("Compte Courant"),
    LIVRET_A("Livret A"),
    PEA("Plan d'Épargne en Actions"),
    PEL("Plan d'Épargne Logement"),
    ASSURANCE_VIE("Assurance Vie");

    private final String displayName;

    AccountType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}