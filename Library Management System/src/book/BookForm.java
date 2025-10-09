package book;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import db.DBConnection;

public class BookForm extends JFrame {

    private JTextField bookIdField, titleField, authorField, publisherField, quantityField;
    private JButton addButton, clearButton;

    public BookForm() {
        setTitle("Add Book");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header Panel
        JPanel headerPanel = new JPanel();
        JLabel headerLabel = new JLabel("Add New Book");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.setBackground(new Color(70, 130, 180));
        headerPanel.add(headerLabel);
        headerPanel.setPreferredSize(new Dimension(500, 60));
        add(headerPanel, BorderLayout.NORTH);

        // Form Panel
        JPanel centerPanel = new JPanel(new GridLayout(5, 2, 15, 15));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        bookIdField = new JTextField();
        titleField = new JTextField();
        authorField = new JTextField();
        publisherField = new JTextField();
        quantityField = new JTextField();

        JLabel[] labels = {
            new JLabel("Book ID:"), new JLabel("Title:"), new JLabel("Author:"),
            new JLabel("Publisher:"), new JLabel("Quantity:")
        };
        JTextField[] fields = {bookIdField, titleField, authorField, publisherField, quantityField};

        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);
        for (JLabel label : labels) label.setFont(labelFont);
        for (JTextField field : fields) field.setFont(fieldFont);

        for (int i = 0; i < labels.length; i++) {
            centerPanel.add(labels[i]);
            centerPanel.add(fields[i]);
        }

        add(centerPanel, BorderLayout.CENTER);

        // Buttons
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 10));
        addButton = new JButton("Add Book");
        clearButton = new JButton("Clear");
        addButton.setFont(fieldFont);
        clearButton.setFont(fieldFont);
        addButton.setBackground(new Color(34, 139, 34)); addButton.setForeground(Color.WHITE);
        clearButton.setBackground(new Color(220, 20, 60)); clearButton.setForeground(Color.WHITE);
        bottomPanel.add(addButton); bottomPanel.add(clearButton);
        add(bottomPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addBook());
        clearButton.addActionListener(e -> clearFields());
    }

    private void addBook() {
        String bookId = bookIdField.getText().trim();
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        String publisher = publisherField.getText().trim();
        int quantity;

        if (bookId.isEmpty() || title.isEmpty() || author.isEmpty() || publisher.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try { quantity = Integer.parseInt(quantityField.getText().trim()); }
        catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Quantity must be a number!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            JOptionPane.showMessageDialog(this, "Database not connected!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String query = "INSERT INTO books (id, title, author, publisher, quantity) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, Integer.parseInt(bookId));
            ps.setString(2, title);
            ps.setString(3, author);
            ps.setString(4, publisher);
            ps.setInt(5, quantity);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Book added successfully!");
            clearFields();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void clearFields() {
        bookIdField.setText(""); titleField.setText("");
        authorField.setText(""); publisherField.setText("");
        quantityField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BookForm().setVisible(true));
    }
}