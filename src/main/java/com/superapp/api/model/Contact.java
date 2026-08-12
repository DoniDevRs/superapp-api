package com.superapp.api.model;

/**
 * Destinatario salvo (contato) para transferencias Pix.
 */
public record Contact(Long id, String name, PixKeyType pixKeyType, String pixKey) {
}
