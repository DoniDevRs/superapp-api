package com.superapp.api.model;

import java.math.BigDecimal;

/**
 * Mocked in-memory bank account. The balance is mutable since it is debited
 * on every successful Pix transfer.
 */
public class Account {

    private final Long id;
    private final String ownerName;
    private BigDecimal balance;

    public Account(Long id, String ownerName, BigDecimal balance) {
        this.id = id;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public Long getId() {
        return id;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void debit(BigDecimal amount) {
        this.balance = this.balance.subtract(amount);
    }
}
