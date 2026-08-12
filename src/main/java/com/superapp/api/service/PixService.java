package com.superapp.api.service;

import com.superapp.api.data.FakeDataStore;
import com.superapp.api.dto.PixTransferRequest;
import com.superapp.api.dto.PixTransferResponse;
import com.superapp.api.exception.AccountNotFoundException;
import com.superapp.api.exception.InsufficientBalanceException;
import com.superapp.api.exception.RecipientNotFoundException;
import com.superapp.api.model.Account;
import com.superapp.api.model.Contact;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PixService {

    private final FakeDataStore dataStore;

    public PixService(FakeDataStore dataStore) {
        this.dataStore = dataStore;
    }

    public PixTransferResponse transfer(PixTransferRequest request) {
        Account sender = dataStore.getAccounts().get(FakeDataStore.CURRENT_ACCOUNT_ID);
        if (sender == null) {
            throw new AccountNotFoundException(FakeDataStore.CURRENT_ACCOUNT_ID);
        }

        Contact recipient = dataStore.getContacts().get(request.recipientId());
        if (recipient == null) {
            throw new RecipientNotFoundException(request.recipientId());
        }

        if (sender.getBalance().compareTo(request.amount()) < 0) {
            throw new InsufficientBalanceException();
        }

        sender.debit(request.amount());

        return new PixTransferResponse(
                UUID.randomUUID().toString(),
                "SUCCESS",
                recipient.id(),
                recipient.name(),
                request.amount(),
                sender.getBalance()
        );
    }
}
