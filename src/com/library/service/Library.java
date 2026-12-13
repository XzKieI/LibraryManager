package com.library.service;

import com.library.model.LibraryItem;
import java.util.ArrayList;
import java.util.List;
import com.library.model.Magazine;
import com.library.model.Book;

public class Library {
    private final ArrayList<LibraryItem> items = new ArrayList<>();

    public void add(LibraryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        if (isDuplicate(item)) {
            throw new IllegalArgumentException("This item is already in the library.");
        }
        items.add(item);
    }

    // Stops the same item from being added twice
    private boolean isDuplicate(LibraryItem newItem) {
        for (LibraryItem existing : items) {
            if (newItem instanceof Book && existing instanceof Book) {
                Book a = (Book) newItem;
                Book b = (Book) existing;
                if (a.getTitle().equalsIgnoreCase(b.getTitle())
                        && a.getAuthor().equalsIgnoreCase(b.getAuthor())
                        && a.getYear() == b.getYear()) {
                    return true;
                }
            } else if (newItem instanceof Magazine && existing instanceof Magazine) {
                Magazine a = (Magazine) newItem;
                Magazine b = (Magazine) existing;
                if (a.getTitle().equalsIgnoreCase(b.getTitle())
                        && a.getIssueNumber() == b.getIssueNumber()
                        && a.getYear() == b.getYear()) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean remove(int index) {
        if (index < 0 || index >= items.size()) {
            return false;
        }
        items.remove(index);
        return true;
    }

    public boolean update(int index, LibraryItem newItem) {
        if (index < 0 || index >= items.size() || newItem == null) {
            return false;
        }
        items.set(index, newItem);
        return true;
    }

    public List<LibraryItem> getAll() {
        return new ArrayList<>(items);
    }

    public List<LibraryItem> search(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAll();
        }
        List<LibraryItem> results = new ArrayList<>();
        String k = keyword.trim().toLowerCase();
        for (LibraryItem item: items) {
            if (item.getTitle().toLowerCase().contains(k)) {
                results.add(item);
            }
        }
        return results;
    }

    public LibraryItem findById(int id) {
        for (LibraryItem item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    public boolean removeItem(LibraryItem item) {
        return items.remove(item);
    }
}
