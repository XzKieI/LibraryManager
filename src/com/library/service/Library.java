package com.library.service;

import com.library.model.LibraryItem;
import java.util.ArrayList;
inmport java.util.List;

public class Library {
    private final ArrayList<LibraryItem> items = new ArrayList<>();

    public void add(LibraryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        items.add(item);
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
}
