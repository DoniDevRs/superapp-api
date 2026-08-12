package com.superapp.api.service;

import com.superapp.api.data.FakeDataStore;
import com.superapp.api.dto.BalanceResponse;
import com.superapp.api.exception.AccountNotFoundException;
import com.superapp.api.model.Account;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    private final FakeDataStore dataStore;

    public AccountService(FakeDataStore dataStore) {
        this.dataStore = dataStore;
    }

    public BalanceResponse getBalance(Long accountId) {
        Account account = dataStore.getAccounts().get(accountId);
        if (account == null) {
            throw new AccountNotFoundException(accountId);
        }
        return new BalanceResponse(account.getId(), account.getBalance());
    }
}
