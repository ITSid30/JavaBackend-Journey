package org.example;

import org.example.model.Contact;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ContactService {

    private final ContactRepository repository;

    public ContactService(ContactRepository repository) {
        this.repository = repository;
    }

    public Contact add(String name, String email) {
        if(name == null || name.isBlank()) {
            throw new ContactValidationException("Name is required");
        }

        if(!isValidEmail(email)) {
            throw new ContactValidationException("Email is required and must be valid email, e.g. name@example.com");
        }

        String normailisedEmail = email.trim().toLowerCase();
        Optional<Contact> contact = repository.findByEmail(normailisedEmail);

        if(contact.isPresent()) {
            throw new ContactValidationException("Duplicate Email: " + normailisedEmail);
        }

        return repository.save(new Contact(0, name, email));
    }

    public List<Contact> listAll() {
        return repository.findAll();
    }

    public List<Contact> find(String text) {
        if(text.isBlank()) {
            return listAll();
        }

        String normalized = text.trim().toLowerCase();
        List<Contact> contacts = listAll();
        List<Contact> matches = new ArrayList<>();
        contacts.forEach(contact -> {
            if(contact.name().toLowerCase().contains(normalized) ||
                    contact.email().toLowerCase().contains(normalized)) {
                matches.add(contact);
            }
        });
        return matches;
    }

    public void delete(int id) {
        Optional<Contact> contact = repository.findById(id);
        if(contact.isEmpty()) {
            throw new ContactValidationException("No such Contact present with id: " + id);
        }
        repository.deleteById(id);
    }

    private static boolean isValidEmail(String email) {
        if (email == null) {
            return false;
        }
        String e = email.trim();
        int at = e.indexOf('@');
        int dot = e.lastIndexOf('.');
        return at > 0
                && dot > at + 1
                && dot < e.length() - 1
                && !e.contains(",")
                && !e.contains(" ");
    }

}
