package org.example;

import org.example.model.Contact;

import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        System.out.println("Hello world!");
//        System.out.println(System.getProperty("java.version"));

//        ContactRepository repo = new InMemoryContactRepository();
//        Contact a = repo.save(new Contact(0, "Asha", "asha@example.com"));
//        Contact b = repo.save(new Contact(0, "Ravi", "ravi@example.com"));
//        Contact c = repo.save(new Contact(0, "Meera", "meera@example.com"));
//        System.out.println(a.id() + " " + b.id() + " " + c.id());
//
//        repo.deleteById(b.id());
//        Contact d = repo.save(new Contact(0, "Karan", "karan@example.com"));
//        System.out.println(d.id());
//
//        System.out.println(repo.findAll());

//        ContactService service = new ContactService(new InMemoryContactRepository());
//        System.out.println(service.add("Asha", "asha@example.com"));

//        try {
////            service.add("", "x@example.com");
//            service.add("Bob", "Asha@Example.com");
//        } catch (ContactValidationException e) {
//            System.out.println("Rejected: " + e.getMessage());
//        }

//        service.add("Ravi", "ravi@example.com");
//        System.out.println(service.find("ra"));       // should show Ravi
//        service.delete(2);
//        System.out.println(service.listAll());
//        try {
//            service.delete(99);
//        } catch (ContactValidationException e) {// should throw; wrap it in try/catch
//            System.out.println("Rejected: " + e.getMessage());
//        }

        ContactService service = new ContactService(new FileContactRepository(new ContactFileStore(Path.of("contacts.csv"))));
        Scanner sc = new Scanner(System.in);

        System.out.println("Contact Manager started. Commands: add, list, find, delete quit");

        while(true) {
            System.out.print("> ");
            if (!sc.hasNextLine()) {
                break;
            }

            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }

            String[] parts = line.split("\\s+", 2);
            String command = parts[0].toLowerCase();
            String rest = parts.length > 1 ? parts[1].trim() : "";

            try {
                switch (command) {
                    case "add":
                        int lastSpace = rest.lastIndexOf(' ');
                        if (lastSpace < 0) {
                            System.out.println("Usage: add <name> <email>");
                            continue;
                        }
                        String name = rest.substring(0, lastSpace).trim();
                        String email = rest.substring(lastSpace + 1).trim();
                        Contact saved = service.add(name, email);
                        System.out.println("Added: " + saved);

                    case "list":
                        List<Contact> contacts = service.listAll();
                        if (contacts.isEmpty()) {
                            System.out.println("No contacts found.");
                        } else {
                            for (Contact c : contacts) {
                                System.out.println("- " + c);
                            }
                        }
                        break;

                    case "find":
                        if (rest.isEmpty()) {
                            System.out.println("Usage: find <text>");
                            continue;
                        }

                        List<Contact> matches = service.find(rest);
                        if(matches.isEmpty()) {
                            System.out.println("No matches found for: " + rest);
                        } else {
                            for(Contact c: matches) {
                                System.out.println("- " + c);
                            }
                        }
                        break;

                    case "delete":
                        if (rest.isEmpty()) {
                            System.out.println("Usage: delete <text>");
                            continue;
                        }

                        try {
                            int id = Integer.parseInt(rest);
                            service.delete(id);
                            System.out.println("Deleted: " + rest);
                        } catch (NumberFormatException e) {
                            System.out.println("The delete operation requires Id number to delete.");
                        }

                        break;

                    case "quit":
                        System.out.println("Goodbye!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Unknown command");
                        break;
                }
            }
            catch (ContactValidationException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("The id must be a number. Usage: delete <id>");
            } catch (RuntimeException e) {
                System.out.println("Unexpected error (this is a bug): " + e);
            }
        }
    }
}