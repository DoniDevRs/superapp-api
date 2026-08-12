package com.superapp.api.service;

import com.superapp.api.data.FakeDataStore;
import com.superapp.api.model.Contact;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {

    private final FakeDataStore dataStore;

    public ContactService(FakeDataStore dataStore) {
        this.dataStore = dataStore;
    }

    public List<Contact> listContacts() {
        return dataStore.listContacts();
    }
}
