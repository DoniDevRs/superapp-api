package com.superapp.api.data;

import com.superapp.api.model.Account;
import com.superapp.api.model.Contact;
import com.superapp.api.model.PixKeyType;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Fake, in-memory data source used in place of a real database.
 * All "persistence" for this API lives in this class while the application
 * is running (data is reset on every restart).
 */
@Component
public class FakeDataStore {

    /** Currently logged-in user's account in the super-app (fixed id used as sender in Pix transfers). */
    public static final Long CURRENT_ACCOUNT_ID = 1L;

    private final Map<Long, Account> accounts = new ConcurrentHashMap<>();
    private final Map<Long, Contact> contacts = new ConcurrentHashMap<>();

    public FakeDataStore() {
        accounts.put(1L, new Account(1L, "You", new BigDecimal("4120.58")));
        accounts.put(2L, new Account(2L, "Joana Lima", new BigDecimal("980.10")));
        accounts.put(3L, new Account(3L, "Carlos Souza", new BigDecimal("15230.00")));

        contacts.put(1L, new Contact(1L, "Joana Lima", PixKeyType.EMAIL, "joana.lima@email.com"));
        contacts.put(2L, new Contact(2L, "Carlos Souza", PixKeyType.CPF, "123.456.789-00"));
        contacts.put(3L, new Contact(3L, "Mercado Bom Preco", PixKeyType.CNPJ, "12.345.678/0001-90"));
        contacts.put(4L, new Contact(4L, "Ana Pereira", PixKeyType.PHONE, "+55 11 91234-5678"));
        contacts.put(5L, new Contact(5L, "Pedro Alves", PixKeyType.RANDOM, "a1b2c3d4-e5f6-7890-abcd-1234567890ef"));
    }

    public Map<Long, Account> getAccounts() {
        return accounts;
    }

    public Map<Long, Contact> getContacts() {
        return contacts;
    }

    public List<Contact> listContacts() {
        return List.copyOf(contacts.values());
    }
}
