package org.example;

import org.example.model.Contact;

import java.util.List;
import java.util.Optional;

public class FileContactRepository implements ContactRepository {
    private final InMemoryContactRepository memory = new InMemoryContactRepository();
    private final ContactFileStore store;

    public FileContactRepository(ContactFileStore store) {
        this.store = store;
        for(Contact c: store.load()) {
            memory.save(c);
        }
    }

    @Override
    public Contact save(Contact contact) {
        Contact saved = memory.save(contact);
        store.save(memory.findAll());
        return saved;
    }

    @Override
    public List<Contact> findAll() {
        return memory.findAll();
    }

    @Override
    public Optional<Contact> findById(int id) {
        return memory.findById(id);
    }

    @Override
    public Optional<Contact> findByEmail(String email) {
        return memory.findByEmail(email);
    }

    @Override
    public void deleteById(int id) {
        memory.deleteById(id);
        store.save(memory.findAll());
    }
}
