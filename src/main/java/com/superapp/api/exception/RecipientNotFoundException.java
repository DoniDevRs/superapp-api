package com.superapp.api.exception;

public class RecipientNotFoundException extends RuntimeException {

    public RecipientNotFoundException(Long recipientId) {
        super("Destinatario nao encontrado: " + recipientId);
    }
}
