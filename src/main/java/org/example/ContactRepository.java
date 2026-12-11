package org.example;

import org.example.model.Contact;

import java.util.List;
import java.util.Optional;

public interface ContactRepository {
    Contact save(Contact contact);
    List<Contact> findAll();
    Optional<Contact> findById(int id);
    Optional<Contact> findByEmail(String email);
    void deleteById(int id);
}
