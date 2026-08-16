package com.superapp.api.model;

/**
 * Saved recipient (contact) for Pix transfers.
 */
public record Contact(Long id, String name, PixKeyType pixKeyType, String pixKey) {
}
