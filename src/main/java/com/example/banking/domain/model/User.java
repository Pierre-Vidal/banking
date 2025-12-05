package com.example.banking.domain.model;

public record User(
        String id,
        String login,
        String password,
        String clientId
) {

    public User {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("L'identifiant de l'utilisateur ne peut pas être null ou vide");
        }
        if (login == null || login.isBlank()) {
            throw new IllegalArgumentException("Le login ne peut pas être null ou vide");
        }
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Le mot de passe ne peut pas être null ou vide");
        }
        if (clientId == null || clientId.isBlank()) {
            throw new IllegalArgumentException("L'identifiant du client ne peut pas être null ou vide");
        }
    }
}