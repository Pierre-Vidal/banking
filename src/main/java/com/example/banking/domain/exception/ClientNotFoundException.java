package com.example.banking.domain.exception;

public class ClientNotFoundException extends RuntimeException {

    public ClientNotFoundException(String id) {
        super("Client avec l'ID '" + id + "' introuvable");
    }
}
