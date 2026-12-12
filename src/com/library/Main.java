package com.library;

import com.library.model.*;
import com.library.service.Library;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();

        // 1. Add
        lib.add(new Book("Clean Code", "Robert Martin", " Programming", 2008));
        lib.add(new Book("Coding For Dummies", "Nikhil Abraham", " Programming", 2015));
        lib.add(new Magazine("Tech Monthly", 12, 2024));

        System.out.println("=== All Items ===");
        for (LibraryItem i : lib.getAll()) System.out.println(i);

        // Same call, different output per class (Polymorphism)
        System.out.println("\n=== getDetails() ===");
        for (LibraryItem i : lib.getAll()) System.out.println(i.getDetails());

        // 2. Search
        System.out.println("\n=== Search 'java' ===");
        for (LibraryItem i : lib.search("java")) System.out.println(i);

        // 3. Borrow and Return
        System.out.println("\n=== Borrow ===");
        LibraryItem first = lib.getAll().get(0);
        if (first instanceof Borrowable) {
            Borrowable b = (Borrowable) first;
            b.borrow("Ana");
            System.out.println(first.getDetails());
            b.returnItem();
            System.out.println(first.getDetails());
        }

        // 4. Remove
        System.out.println("\n=== Remove ===");
        System.out.println("Remove index 0: " + lib.remove(0));
        System.out.println("Remove index 99: " + lib.remove(99)); // should be false

        // 5. Bad input must be rejected, not crash
        System.out.println("\n=== Validation ===");
        try {
            new Book("", "Author", "Genre", 2000);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new Book("Old Book", "Author", "Genre", 1200);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}