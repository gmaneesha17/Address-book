package com.book.address_book_mvc;

import controller.AddressBookController;
import model.Contact;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        AddressBookController controller = new AddressBookController();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Address Book Menu =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Delete Contact");
            System.out.println("3. Edit Contact");
            System.out.println("4. Search Contact");
            System.out.println("5. Sort Contacts");
            System.out.println("6. View All Contacts");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter address: ");
                    String address = sc.nextLine();
                    controller.addContact(new Contact(name, phone, email, address));
                    break;

                case 2:
                    System.out.print("Enter name to delete: ");
                    String delName = sc.nextLine();
                    controller.deleteContact(delName);
                    break;

                case 3:
                    System.out.print("Enter name to edit: ");
                    String editName = sc.nextLine();
                    System.out.print("Enter new phone: ");
                    String newPhone = sc.nextLine();
                    System.out.print("Enter new email: ");
                    String newEmail = sc.nextLine();
                    System.out.print("Enter new address: ");
                    String newAddress = sc.nextLine();
                    controller.editContact(editName, newPhone, newEmail, newAddress);
                    break;

                case 4:
                    System.out.print("Enter keyword to search: ");
                    String keyword = sc.nextLine();
                    controller.searchContact(keyword);
                    break;

                case 5:
                    System.out.print("Sort by (name/phone/email): ");
                    String criteria = sc.nextLine();
                    controller.sortContactsBy(criteria);
                    break;

                case 6:
                    controller.sortContactsBy("name"); // View all sorted by name
                    break;

                case 0:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
