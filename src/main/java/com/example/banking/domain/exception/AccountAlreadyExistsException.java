package com.example.banking.domain.exception;

public class AccountAlreadyExistsException extends RuntimeException {

    public AccountAlreadyExistsException(String accountNumber) {
        super("Un compte avec le numéro '" + accountNumber + "' existe déjà");
    }
}
