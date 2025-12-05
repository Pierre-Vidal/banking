package com.example.banking.domain.exception;

public class UserAlreadyExistsException extends RuntimeException {

    public UserAlreadyExistsException(String login) {
        super("Un utilisateur avec le login '" + login + "' existe déjà");
    }
}
