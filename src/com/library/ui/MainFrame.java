package com.library.ui;

import com.library.service.Library;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private final Library library = new Library(); // Only copy of the data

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

        // TABLE (CENTER) (placeholder for now)
        JTable table = new JTable();
        add(new JScrollPane(table), BorderLayout.CENTER);

        // BUTTONS (SOUTH)
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(new JButton("Add"));
        buttonPanel.add(new JButton("Edit"));
        buttonPanel.add(new JButton("Delete"));
        buttonPanel.add(new JButton("Search"));
        buttonPanel.add(new JButton("Borrow/Return"));
        add(buttonPanel, BorderLayout.SOUTH);
    }
}
