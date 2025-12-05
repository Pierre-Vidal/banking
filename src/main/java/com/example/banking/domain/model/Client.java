package com.example.banking.domain.model;

public record Client(
        String id,
        String firstName,
        String lastName
) {

    // Valider les champs du client
    public Client {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("L'identifiant du client ne peut pas être null ou vide");
        }
        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("Le prénom ne peut pas être null ou vide");
        }
        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Le nom de famille ne peut pas être null ou vide");
        }
    }
}