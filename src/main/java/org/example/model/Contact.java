package org.example.model;

public record Contact(int id, String name, String email) {
    public Contact {
        id = id;
        name = name != null ? name.trim() : "";
        email = email != null ? email.trim().toLowerCase() : "";
    }
}
