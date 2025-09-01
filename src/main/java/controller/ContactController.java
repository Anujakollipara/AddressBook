package controller;

import model.Contact;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ContactController {
    private final List<Contact> contacts = new ArrayList<>();

    // Add Contact
    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    // Edit Contact
    public boolean editContact(String name, Contact newContact) {
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).getName().equalsIgnoreCase(name)) {
                contacts.set(i, newContact);
                return true;
            }
        }
        return false;
    }

    // Delete Contact
    public boolean deleteContact(String name) {
        return contacts.removeIf(c -> c.getName().equalsIgnoreCase(name));
    }

    // Search Contact
    public List<Contact> search(String keyword) {
        return contacts.stream()
                .filter(c -> c.getName().equalsIgnoreCase(keyword) ||
                             c.getPhone().equalsIgnoreCase(keyword) ||
                             c.getEmail().equalsIgnoreCase(keyword))
                .collect(Collectors.toList());
    }

    // Sort Contacts
 // Sort Contacts
    public List<Contact> sortBy(String criteria) {
        List<Contact> sorted = new ArrayList<>(contacts);

        switch (criteria.toLowerCase()) {
            case "name":
                sorted.sort(Comparator.comparing(Contact::getName));
                break;
            case "phone":
                sorted.sort(Comparator.comparing(Contact::getPhone));
                break;
            case "email":
                sorted.sort(Comparator.comparing(Contact::getEmail));
                break;
            default:
                // no sorting
                break;
        }
        return sorted;
    }


    // Get All Contacts
    public List<Contact> getContacts() {
        return contacts;
    }
}
