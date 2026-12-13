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
import java.awt.event.ActionEvent;

public class MainFrame extends JFrame {
    private final Library library = new Library(); // Only copy of the data

    private final DefaultTableModel tableModel;
    private final JTable table;
    private final JTextField titleField = new JTextField(10);
    private final JTextField authorField = new JTextField(10);
    private final JTextField genreField = new JTextField(10);
    private final JTextField yearField = new JTextField(6);

    // Chooses what to add (book, magazine)
    private final JComboBox<String> typeBox = new JComboBox<>(new String[]{"Book", "Magazine"});
    private final JTextField issueField = new JTextField(4);
    private final JLabel authorLabel = new JLabel("Author:");
    private final JLabel genreLabel = new JLabel("Genre:");
    private final JLabel issueLabel = new JLabel("Issue #:");

    public MainFrame() {
        setTitle("Library Manager");
        setSize(1200, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // FORM (NORTH)
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        formPanel.add(new JLabel("Type:"));
        formPanel.add(typeBox);
        formPanel.add(new JLabel("Title:"));
        formPanel.add(titleField);
        formPanel.add(authorLabel);
        formPanel.add(authorField);
        formPanel.add(genreLabel);
        formPanel.add(genreField);
        formPanel.add(new JLabel("Year:"));
        formPanel.add(yearField);
        formPanel.add(issueLabel);
        formPanel.add(issueField);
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
        JButton addButton = new JButton("Add");
        buttonPanel.add(addButton);
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(new JButton("Search"));
        buttonPanel.add(new JButton("Borrow/Return"));
        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(this::onAdd);
        editButton.addActionListener(this::onEdit);
        deleteButton.addActionListener(this::onDelete);
        table.getSelectionModel().addListSelectionListener(ev -> {
            if (!ev.getValueIsAdjusting()) fillFormFromSelection();
        });

        typeBox.addActionListener(ev -> updateFormForType());
        updateFormForType();

        refreshTable();
    }

    // Shows only Author/Genre for a Book and Issue # for a Magazine
    private void updateFormForType() {
        boolean isBook = typeBox.getSelectedItem().equals("Book");

        // Book fields
        authorLabel.setVisible(isBook);
        authorField.setVisible(isBook);
        genreLabel.setVisible(isBook);
        genreField.setVisible(isBook);

        // Magazine fields
        issueLabel.setVisible(!isBook);
        issueField.setVisible(!isBook);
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
                    "-", m.getYear(), m.isBorrowed() ? "Borrowed" : "Available"};
        }
        return new Object[]{item.getId(), "Item", item.getTitle(), "", "", item.getYear(), ""};
    }

    private void onAdd(ActionEvent e) {
        try {
            String title = titleField.getText();
            int year = Integer.parseInt(yearField.getText().trim());

            if (typeBox.getSelectedItem().equals("Book")) {
                String author = authorField.getText();
                String genre = genreField.getText();
                library.add(new Book(title, author, genre, year));
            } else {
                int issue = Integer.parseInt(issueField.getText().trim());
                library.add(new Magazine(title, issue, year));
            }
            refreshTable();
            clearForm();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Year and Issue must be whole numbers.",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        titleField.setText("");
        authorField.setText("");
        genreField.setText("");
        yearField.setText("");
        issueField.setText("");
        titleField.requestFocus();
    }

    private LibraryItem getSelectedItem() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row first.",
                    "Nothing selected", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        return library.findById(id);
    }

    private void fillFormFromSelection() {
        int row = table.getSelectedRow();
        if (row == -1) return;
        LibraryItem item = library.findById((int) tableModel.getValueAt(row, 0));
        if (item instanceof Book) {
            Book b = (Book) item;
            typeBox.setSelectedItem("Book");
            titleField.setText(b.getTitle());
            authorField.setText(b.getAuthor());
            genreField.setText(b.getGenre());
            yearField.setText(String.valueOf(b.getYear()));
        } else if (item instanceof Magazine) {
            Magazine m = (Magazine) item;
            typeBox.setSelectedItem("Magazine");
            titleField.setText(m.getTitle());
            yearField.setText(String.valueOf(m.getYear()));
            issueField.setText(String.valueOf(m.getIssueNumber()));
        }
    }

    private void onDelete(ActionEvent e) {
        LibraryItem item = getSelectedItem();
        if (item == null) return;

        int choice = JOptionPane.showConfirmDialog(this,
                "Delete \"" + item.getTitle() + "\"?",
                "Confirm delete", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            library.removeItem(item);
            refreshTable();
            clearForm();
        }
    }

    private void onEdit(ActionEvent e) {
        LibraryItem item = getSelectedItem();
        if (item == null) return;

        try {
            int year = Integer.parseInt(yearField.getText().trim());

            if (item instanceof Book) {
                Book book = (Book) item;
                book.setTitle(titleField.getText());
                book.setAuthor(genreField.getText());
                book.setGenre(genreField.getText());
                book.setYear(year);
            } else if (item instanceof Magazine) {
                Magazine mag = (Magazine) item;
                int issue = Integer.parseInt(issueField.getText().trim());
                mag.setTitle(titleField.getText());
                mag.setIssueNumber(issue);
                mag.setYear(year);
            }
            refreshTable();
            clearForm();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Year and issue number must be whole numbers.",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
        }
    }
}

