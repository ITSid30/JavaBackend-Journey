package org.example;

import org.example.model.Contact;

import java.util.*;

public class InMemoryContactRepository implements ContactRepository {

    private final Map<Integer, Contact> contacts = new LinkedHashMap<>();
    private int nextId = 1;

    @Override
    public Contact save(Contact contact) {
        int id = contact.id() == 0 ? nextId : contact.id();
        Contact c = new Contact(id, contact.name(), contact.email());
        contacts.put(id, c);
        nextId = Math.max(nextId, id+ 1);
        return c;
    }

    @Override
    public List<Contact> findAll() {
        return new ArrayList<>(contacts.values());
    }

    @Override
    public Optional<Contact> findById(int id) {
        return Optional.ofNullable(contacts.get(id));
    }

    @Override
    public Optional<Contact> findByEmail(String email) {
        String normalized = email.toLowerCase();
        return contacts.values().stream().filter(c -> c.email().equals(normalized)).findFirst();
    }

    @Override
    public void deleteById(int id) {
        // code
        contacts.remove(id);
    }
}
