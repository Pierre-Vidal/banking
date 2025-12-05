package com.example.banking.domain.exception;

public class NoAccountFoundException extends RuntimeException {

    public NoAccountFoundException(String clientId) {
        super("Le client avec l'ID '" + clientId + "' n'a aucun compte bancaire");
    }
}