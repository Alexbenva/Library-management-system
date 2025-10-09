package transaction;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import db.DBConnection;
import java.time.LocalDate;

public class IssueBookForm extends JFrame {

    private JTextField transactionIdField, memberIdField, bookIdField;
    private JButton issueButton;

    public IssueBookForm() {
        setTitle("Issue Book");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== Header =====
        JPanel headerPanel = new JPanel();
        JLabel headerLabel = new JLabel("Issue Book");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.setBackground(new Color(70, 130, 180));
        headerPanel.add(headerLabel);
        headerPanel.setPreferredSize(new Dimension(450, 60));
        add(headerPanel, BorderLayout.NORTH);

        // ===== Form Panel =====
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel transLabel = new JLabel("Transaction ID:");
        JLabel memberLabel = new JLabel("Member ID:");
        JLabel bookLabel = new JLabel("Book ID:");

        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
        transLabel.setFont(labelFont);
        memberLabel.setFont(labelFont);
        bookLabel.setFont(labelFont);

        transactionIdField = new JTextField();
        memberIdField = new JTextField();
        bookIdField = new JTextField();
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);
        transactionIdField.setFont(fieldFont);
        memberIdField.setFont(fieldFont);
        bookIdField.setFont(fieldFont);

        formPanel.add(transLabel); formPanel.add(transactionIdField);
        formPanel.add(memberLabel); formPanel.add(memberIdField);
        formPanel.add(bookLabel); formPanel.add(bookIdField);
        add(formPanel, BorderLayout.CENTER);

        // ===== Button Panel =====
        JPanel buttonPanel = new JPanel();
        issueButton = new JButton("Issue Book");
        issueButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        issueButton.setBackground(new Color(34, 139, 34));
        issueButton.setForeground(Color.WHITE);
        buttonPanel.add(issueButton);
        add(buttonPanel, BorderLayout.SOUTH);

        issueButton.addActionListener(e -> issueBook());
    }

    private void issueBook() {
        String transId = transactionIdField.getText().trim();
        String memberId = memberIdField.getText().trim();
        String bookId = bookIdField.getText().trim();

        if(transId.isEmpty() || memberId.isEmpty() || bookId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fill all fields!");
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {
            // Check if member exists
            PreparedStatement checkMember = conn.prepareStatement("SELECT * FROM members WHERE id=?");
            checkMember.setString(1, memberId);
            ResultSet rsMember = checkMember.executeQuery();
            if(!rsMember.next()) {
                JOptionPane.showMessageDialog(this, "Member ID not found!");
                return;
            }

            // Check if book exists and available
            PreparedStatement checkBook = conn.prepareStatement("SELECT quantity FROM books WHERE id=?");
            checkBook.setString(1, bookId);
            ResultSet rsBook = checkBook.executeQuery();
            if(!rsBook.next()) {
                JOptionPane.showMessageDialog(this, "Book ID not found!");
                return;
            }
            int quantity = rsBook.getInt("quantity");
            if(quantity <= 0) {
                JOptionPane.showMessageDialog(this, "Book not available!");
                return;
            }

            // Insert transaction
            PreparedStatement insertTrans = conn.prepareStatement(
                    "INSERT INTO transactions (id, member_id, book_id, issue_date, returned) VALUES (?, ?, ?, ?, ?)"
            );
            insertTrans.setString(1, transId);
            insertTrans.setString(2, memberId);
            insertTrans.setString(3, bookId);
            insertTrans.setDate(4, java.sql.Date.valueOf(LocalDate.now()));
            insertTrans.setBoolean(5, false);
            insertTrans.executeUpdate();

            // Update book quantity
            PreparedStatement updateBook = conn.prepareStatement("UPDATE books SET quantity = quantity - 1 WHERE id=?");
            updateBook.setString(1, bookId);
            updateBook.executeUpdate();

            JOptionPane.showMessageDialog(this, "Book issued successfully!");
            transactionIdField.setText(""); memberIdField.setText(""); bookIdField.setText("");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
