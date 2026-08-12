package com.superapp.api.exception;

public class AccountNotFoundException extends RuntimeException {

    public AccountNotFoundException(Long accountId) {
        super("Conta nao encontrada: " + accountId);
    }
}
