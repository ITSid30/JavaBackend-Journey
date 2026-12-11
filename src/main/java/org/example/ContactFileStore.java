package org.example;

import org.example.model.Contact;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.*;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ContactFileStore {

    private final Path file;

    public ContactFileStore(Path file) {
        this.file = file;
    }

    public List<Contact> load() {
        List<Contact> result = new ArrayList<>();
        if(!Files.exists(file)) {
            return result;
        }

        try {
            List<String> lines = Files.readAllLines(file);
            for (int i=0;i<lines.size();i++) {
                String c = lines.get(i);
                if(c.isEmpty()) continue;

                String[] res = c.split(",", 3);
                if(res.length != 3) {
                    System.err.println("Warning: skipping line " + (i+1) + " (expected id,email, name");
                    continue;
                }

                try {
                    int id = Integer.parseInt(res[0]);
                    if(id <= 0) {
                        System.err.println("Warning: skipping line " + (i+1) + " (id must be positive): " + c);
                        continue;
                    }
                    String email = res[1];
                    String name = res[2];

                    result.add(new Contact(id, name, email));
                } catch (NumberFormatException e) {
                    System.err.println("Warning: Invalid ID on line" + (i+1) + " (invalid id): " + c);
                }
            }

        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

        return result;
    }

    public void save(List<Contact> contacts) {
        List<String> lines = new ArrayList<>();
        for (Contact contact : contacts) {
            lines.add(contact.id() + ", " + contact.email() + ", " + contact.name());
        }

        try {
            Files.write(file, lines);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}