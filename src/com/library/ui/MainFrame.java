package com.library.ui;

import com.library.model.Book;
import com.library.model.Borrowable;
import com.library.model.LibraryItem;
import com.library.model.Magazine;
import com.library.service.Library;

import javax.swing.table.DefaultTableModel;
import java.util.List;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private final Library library = new Library(); // Only copy of the data

    private final DefaultTableModel tableModel;
    private final JTable table;

    public MainFrame() {
        setTitle("Library Manager");
        setSize(800,500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // FORM (NORTH) (placeholder for now)
        JPanel formPanel = new JPanel();
        formPanel.add(new JLabel("Form goes here"));
        add(formPanel, BorderLayout.NORTH);

        // TABLE (CENTER)
        String[] columns = {"ID", "Type", "Title", "Author / Issue", "Genre", "Year", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // User cannot type directly into the table
            }
        };

        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // BUTTONS (SOUTH)
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(new JButton("Add"));
        buttonPanel.add(new JButton("Edit"));
        buttonPanel.add(new JButton("Delete"));
        buttonPanel.add(new JButton("Search"));
        buttonPanel.add(new JButton("Borrow/Return"));
        add(buttonPanel, BorderLayout.SOUTH);

        // Temporary data for testing
        library.add(new Book("Clean Code", "Robert Martin", "Programming", 2008));
        library.add(new Magazine("Tech Monthly", 12, 2024));

        refreshTable();
    }

    // Clears the table and reloads it every row from Library
    private void refreshTable() {
        refreshTable(library.getAll());
    }

    // Same thing, but for any list
    private void refreshTable(List<LibraryItem> items) {
        tableModel.setRowCount(0);
        for (LibraryItem item : items) {
            tableModel.addRow(toRow(item));
        }
    }

    // Turns one LibraryItem into one table row
    private Object[] toRow(LibraryItem item) {
        if (item instanceof Book) {
            Book b = (Book) item;
            return new Object[]{b.getId(), "Book", b.getTitle(), b.getAuthor(),
                    b.getGenre(), b.getYear(), b.isBorrowed() ? "Borrowed" : "Available"};
        } else if (item instanceof Magazine) {
            Magazine m = (Magazine) item;
            return new Object[]{m.getId(), "Magazine", m.getTitle(), "Issue " + m.getIssueNumber(),
                    "-", m.getYear(), "-"};
        }
        return new Object[]{item.getId(), "Item", item.getTitle(), "", "", item.getYear(), ""};
    }
}
