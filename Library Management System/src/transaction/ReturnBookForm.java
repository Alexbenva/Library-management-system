package transaction;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import db.DBConnection;

public class ReturnBookForm extends JFrame {

    private JTextField transactionIdField;
    private JButton returnButton;

    public ReturnBookForm() {
        setTitle("Return Book");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel();
        JLabel headerLabel = new JLabel("Return Book");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.setBackground(new Color(70, 130, 180));
        headerPanel.add(headerLabel);
        headerPanel.setPreferredSize(new Dimension(400, 60));
        add(headerPanel, BorderLayout.NORTH);

        // Form
        JPanel formPanel = new JPanel(new GridLayout(1, 2, 15, 15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel transLabel = new JLabel("Transaction ID:");
        transLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        transactionIdField = new JTextField();
        transactionIdField.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        formPanel.add(transLabel);
        formPanel.add(transactionIdField);
        add(formPanel, BorderLayout.CENTER);

        // Button
        JPanel buttonPanel = new JPanel();
        returnButton = new JButton("Return Book");
        returnButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        returnButton.setBackground(new Color(34, 139, 34));
        returnButton.setForeground(Color.WHITE);
        buttonPanel.add(returnButton);
        add(buttonPanel, BorderLayout.SOUTH);

        returnButton.addActionListener(e -> returnBook());
    }

    private void returnBook() {
        String transId = transactionIdField.getText().trim();

        if(transId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Transaction ID!");
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {
            // Check if transaction exists and not returned
            PreparedStatement checkTrans = conn.prepareStatement(
                    "SELECT book_id, returned FROM transactions WHERE id=?"
            );
            checkTrans.setString(1, transId);
            ResultSet rs = checkTrans.executeQuery();
            if(!rs.next()) {
                JOptionPane.showMessageDialog(this, "Transaction not found!");
                return;
            }
            boolean returned = rs.getBoolean("returned");
            String bookId = rs.getString("book_id");
            if(returned) {
                JOptionPane.showMessageDialog(this, "Book already returned!");
                return;
            }

            // Mark transaction as returned
            PreparedStatement updateTrans = conn.prepareStatement(
                    "UPDATE transactions SET returned=true, return_date=? WHERE id=?"
            );
            updateTrans.setDate(1, java.sql.Date.valueOf(LocalDate.now()));
            updateTrans.setString(2, transId);
            updateTrans.executeUpdate();

            // Increase book quantity
            PreparedStatement updateBook = conn.prepareStatement(
                    "UPDATE books SET quantity = quantity + 1 WHERE id=?"
            );
            updateBook.setString(1, bookId);
            updateBook.executeUpdate();

            JOptionPane.showMessageDialog(this, "Book returned successfully!");
            transactionIdField.setText("");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}