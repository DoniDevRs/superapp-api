package com.superapp.api.model;

import java.math.BigDecimal;

/**
 * Conta bancaria mockada em memoria. O saldo e mutavel pois e debitado
 * a cada transferencia Pix realizada com sucesso.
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
