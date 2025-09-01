package view;

import controller.ContactController;
import model.Contact;

import java.util.List;
import java.util.Scanner;

public class ContactView {
    private final ContactController controller;
    private final Scanner scanner = new Scanner(System.in);

    public ContactView(ContactController controller) {
        this.controller = controller;
    }

    public void addContact() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter phone: ");
        String phone = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter address: ");
        String address = scanner.nextLine();

        controller.addContact(new Contact(name, phone, email, address));
        System.out.println("✅ Contact added!");
    }

    public void editContact() {
        System.out.print("Enter name of contact to edit: ");
        String name = scanner.nextLine();

        System.out.println("Enter new details:");
        System.out.print("Name: ");
        String newName = scanner.nextLine();
        System.out.print("Phone: ");
        String newPhone = scanner.nextLine();
        System.out.print("Email: ");
        String newEmail = scanner.nextLine();
        System.out.print("Address: ");
        String newAddress = scanner.nextLine();

        boolean updated = controller.editContact(name, new Contact(newName, newPhone, newEmail, newAddress));
        if (updated) System.out.println("✅ Contact updated!");
        else System.out.println("❌ Contact not found!");
    }

    public void deleteContact() {
        System.out.print("Enter name of contact to delete: ");
        String name = scanner.nextLine();

        if (controller.deleteContact(name))
            System.out.println("✅ Contact deleted!");
        else
            System.out.println("❌ Contact not found!");
    }

    public void searchContact() {
        System.out.print("Enter name/phone/email to search: ");
        String keyword = scanner.nextLine();

        List<Contact> results = controller.search(keyword);
        if (results.isEmpty()) {
            System.out.println("❌ No contacts found!");
        } else {
            results.forEach(System.out::println);
        }
    }

    public void sortContacts() {
        System.out.print("Sort by (name/phone/email): ");
        String criteria = scanner.nextLine();

        List<Contact> sorted = controller.sortBy(criteria);
        sorted.forEach(System.out::println);
    }

    public void viewAllContacts() {
        List<Contact> contacts = controller.getContacts();
        if (contacts.isEmpty()) {
            System.out.println("📂 No contacts available.");
        } else {
            contacts.forEach(System.out::println);
        }
    }
}
