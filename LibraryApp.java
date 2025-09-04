package com.mycompany.libraryapp;

import java.util.Scanner;

public class LibraryApp {

    public static void main(String[] args) {
        LibraryServiceClass library = new LibraryServiceClass();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Library Menu ===");
            System.out.println("1. Add Book");
            System.out.println("2. Search Book");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. View Library Report");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input! Enter a number between 1-6.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Enter Book Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();
                    library.addBook(new Book(id, title, author));
                    System.out.println("✅ Book added successfully!");
                    break;
                case 2:
                    System.out.print("Enter Book ID to search: ");
                    id = scanner.nextLine();
                    Book found = library.searchBook(id);
                    if (found != null) {
                        System.out.println("✅ Found: " + found.getTitle() +
                                           " by " + found.getAuthor() +
                                           " | Borrowed: " + (found.isBorrowed() ? "Yes" : "No"));
                    } else {
                        System.out.println("❌ Book not found.");
                    }
                    break;
                case 3:
                    System.out.print("Enter Book ID to borrow: ");
                    id = scanner.nextLine();
                    if (library.borrowBook(id)) {
                        System.out.println("✅ Book borrowed successfully!");
                    } else {
                        System.out.println("❌ Book cannot be borrowed (already borrowed or not found).");
                    }
                    break;
                case 4:
                    System.out.print("Enter Book ID to return: ");
                    id = scanner.nextLine();
                    if (library.returnBook(id)) {
                        System.out.println("✅ Book returned successfully!");
                    } else {
                        System.out.println("❌ Book cannot be returned (not borrowed or not found).");
                    }
                    break;
                case 5:
                    library.printLibraryReport();
                    break;
                case 6:
                    System.out.println("Exiting application. Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }
}
