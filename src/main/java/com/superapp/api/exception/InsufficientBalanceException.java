package com.superapp.api.exception;

public class InsufficientBalanceException extends RuntimeException {

    public InsufficientBalanceException() {
        super("Saldo insuficiente para realizar esta transferencia");
    }
}
