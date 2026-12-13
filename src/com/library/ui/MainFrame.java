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
    private final ItemFormPanel form = new ItemFormPanel();
    private final JTextField searchField = new JTextField(15);

    public MainFrame() {
        setTitle("Library Manager");
        setSize(1200, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        //MENU BAR (SAVE, LOAD, EXIT)
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem loadItem = new JMenuItem("Load");
        JMenuItem exitItem = new JMenuItem("Exit");
        fileMenu.add(saveItem);
        fileMenu.add(loadItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);

        exitItem.addActionListener(e -> System.exit(0));

        // FORM (NORTH)
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Search title:"));
        searchPanel.add(searchField);
        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.add(form, BorderLayout.NORTH);
        northPanel.add(searchPanel, BorderLayout.SOUTH);
        add(northPanel, BorderLayout.NORTH);

        // TABLE (CENTER)
        String[] columns = {"ID", "Type", "Title", "Author / Issue", "Genre", "Year", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // User cannot type directly into the table
            }
        };
        table = new JTable(tableModel);
        table.setAutoCreateRowSorter(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // BUTTONS (SOUTH)
        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");
        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");
        JButton borrowButton = new JButton("Borrow/Return");

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(borrowButton);
        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(this::onAdd);
        editButton.addActionListener(this::onEdit);
        deleteButton.addActionListener(this::onDelete);
        searchButton.addActionListener(this::onSearch);
        clearButton.addActionListener(this::onClear);
        borrowButton.addActionListener(this::onBorrowReturn);


        // Clicking a row fills the form with it
        table.getSelectionModel().addListSelectionListener(ev -> {
            if (ev.getValueIsAdjusting()) return;
            int row = table.getSelectedRow();
            if (row != -1) row = table.convertRowIndexToModel(row);
            if (row < 0 || row >= tableModel.getRowCount()) return;
            int id = (int) tableModel.getValueAt(row, 0);
            LibraryItem item = library.findById(id);
            if (item != null) form.fillFrom(item);
        });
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
                    "-", m.getYear(), m.isBorrowed() ? "Borrowed" : "Available"};
        }
        return new Object[]{item.getId(), "Item", item.getTitle(), "", "", item.getYear(), ""};
    }

    private LibraryItem getSelectedItem() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row first.",
                    "Nothing selected", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        row = table.convertRowIndexToModel(row);
        int id = (int) tableModel.getValueAt(row, 0);
        return library.findById(id);
    }

    private void onAdd(ActionEvent e) {
        try {
            String title = form.getTitleText();
            int year;
            try {
                year = Integer.parseInt(form.getYearText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Year must be a whole number.",
                        "Invalid input", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (form.isBookSelected()) {
                library.add(new Book(title, form.getAuthorText(), form.getGenreText(), year));
            } else {
                int issue;
                try {
                    issue = Integer.parseInt(form.getIssueText().trim());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Issue number must be a whole number.",
                            "Invalid input", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                library.add(new Magazine(title, issue, year));
            }
            refreshTable();
            form.clear();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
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
            form.clear();
        }
    }

    private void onEdit(ActionEvent e) {
        LibraryItem item = getSelectedItem();
        if (item == null) return;

        try {
            int year = Integer.parseInt(form.getYearText().trim());

            if (item instanceof Book) {
                Book book = (Book) item;
                book.setTitle(form.getTitleText());
                book.setAuthor(form.getAuthorText());
                book.setGenre(form.getGenreText());
                book.setYear(year);
            } else if (item instanceof Magazine) {
                Magazine mag = (Magazine) item;
                int issue = Integer.parseInt(form.getIssueText().trim());
                mag.setTitle(form.getTitleText());
                mag.setIssueNumber(issue);
                mag.setYear(year);
            }
            refreshTable();
            form.clear();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Year and issue number must be whole numbers.",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onSearch(ActionEvent e) {
        String keyword = searchField.getText();
        List<LibraryItem> results = library.search(keyword);
        refreshTable(results);
        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No items match \"" + keyword.trim() + "\".",
                    "Search", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void onClear(ActionEvent e) {
        searchField.setText("");
        refreshTable();
        form.clear();
    }

    private void onBorrowReturn(ActionEvent e) {
        LibraryItem item = getSelectedItem();
        if (item == null) return;

        if (!(item instanceof Borrowable)) {
            JOptionPane.showMessageDialog(this, "This item cannot be borrowed",
                    "Not supported", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        Borrowable b = (Borrowable) item;

        try {
            if (b.isBorrowed()) {
                int choice = JOptionPane.showConfirmDialog(this,
                        "\"" + item.getTitle() + "\" is borrowed. Return it?",
                        "Return item", JOptionPane.YES_NO_OPTION);
                if (choice == JOptionPane.YES_OPTION) {
                    b.returnItem();
                }
            } else {
                String name = JOptionPane.showInputDialog(this,
                        "Borrower's name:", "Borrow item", JOptionPane.QUESTION_MESSAGE);
                if (name == null) return;
                b.borrow(name);
            }
            refreshTable();
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
        }
    }
}

