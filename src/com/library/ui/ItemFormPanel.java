package com.library.ui;

import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.model.Magazine;
import javax.swing.*;
import java.awt.*;

public class ItemFormPanel extends JPanel {

    // Chooses what to add (book or magazine)
    private final JComboBox<String> typeBox = new JComboBox<>(new String[]{"Book", "Magazine"});
    private final JTextField titleField = new JTextField(12);
    private final JTextField authorField = new JTextField(12);
    private final JTextField genreField = new JTextField(10);
    private final JTextField yearField = new JTextField(6);
    private final JTextField issueField = new JTextField(4);

    private final JLabel authorLabel = new JLabel("Author:");
    private final JLabel genreLabel = new JLabel("Genre:");
    private final JLabel issueLabel = new JLabel("Issue #:");

    public ItemFormPanel() {
        setLayout(new FlowLayout(FlowLayout.LEFT));

        add(new JLabel("Type:"));
        add(typeBox);
        add(new JLabel("Title:"));
        add(titleField);
        add(authorLabel);
        add(authorField);
        add(genreLabel);
        add(genreField);
        add(new JLabel("Year:"));
        add(yearField);
        add(issueLabel);
        add(issueField);

        typeBox.addActionListener(ev -> updateFormForType());
        updateFormForType();
    }

    // Shows Author/Genre for a Book only and Issue # for a Magazine
    private void updateFormForType() {
        boolean isBook = isBookSelected();

        authorLabel.setVisible(isBook);
        authorField.setVisible(isBook);
        genreLabel.setVisible(isBook);
        genreField.setVisible(isBook);

        issueLabel.setVisible(!isBook);
        issueField.setVisible(!isBook);
    }
    public boolean isBookSelected() {
        return "Book".equals(typeBox.getSelectedItem());
    }

    public String getTitleText() { return titleField.getText(); }
    public String getAuthorText() { return authorField.getText(); }
    public String getGenreText() { return genreField.getText(); }
    public String getYearText() { return yearField.getText(); }
    public String getIssueText() { return issueField.getText(); }

    public void fillFrom(LibraryItem item) {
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

    public void clear() {
        titleField.setText("");
        authorField.setText("");
        genreField.setText("");
        yearField.setText("");
        issueField.setText("");
        titleField.requestFocus();
    }
}