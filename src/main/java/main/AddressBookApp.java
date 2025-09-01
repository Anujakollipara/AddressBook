package main;

import controller.ContactController;
import view.ContactView;

import java.util.Scanner;

public class AddressBookApp {
    public static void main(String[] args) {
        ContactController controller = new ContactController();
        ContactView view = new ContactView(controller);
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Address Book =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Edit Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Search Contact");
            System.out.println("5. Sort Contacts");
            System.out.println("6. View All Contacts");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
            case 1:
                view.addContact();
                break;
            case 2:
                view.editContact();
                break;
            case 3:
                view.deleteContact();
                break;
            case 4:
                view.searchContact();
                break;
            case 5:
                view.sortContacts();
                break;
            case 6:
                view.viewAllContacts();
                break;
            case 7:
                System.out.println("👋 Exiting... Goodbye!");
                return;
            default:
                System.out.println("❌ Invalid choice, try again.");
        }

        }
    }
}
