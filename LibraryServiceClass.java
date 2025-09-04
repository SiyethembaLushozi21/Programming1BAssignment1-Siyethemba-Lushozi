/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.libraryapp;

import java.util.ArrayList;

public class LibraryServiceClass {

    private ArrayList<Book> books;

    public LibraryServiceClass() {
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public Book searchBook(String id) {
        for (Book b : books) {
            if (b.getId().equalsIgnoreCase(id)) {
                return b;
            }
        }
        return null;
    }

    public boolean borrowBook(String id) {
        Book b = searchBook(id);
        if (b != null && !b.isBorrowed()) {
            b.borrowBook();
            return true;
        }
        return false;
    }

    public boolean returnBook(String id) {
        Book b = searchBook(id);
        if (b != null && b.isBorrowed()) {
            b.returnBook();
            return true;
        }
        return false;
    }

    public void printLibraryReport() {
        System.out.println("\n=== Library Report ===");
        for (Book b : books) {
            System.out.println("ID: " + b.getId() +
                               " | Title: " + b.getTitle() +
                               " | Author: " + b.getAuthor() +
                               " | Borrowed: " + (b.isBorrowed() ? "Yes" : "No"));
        }
    }
}
