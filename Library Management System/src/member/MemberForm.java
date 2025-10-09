package member;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import db.DBConnection;

public class MemberForm extends JFrame {

    private JTextField memberIdField, nameField, emailField, phoneField;
    private JButton addButton, clearButton;

    public MemberForm() {
        setTitle("Add Member");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel();
        JLabel headerLabel = new JLabel("Add New Member");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.setBackground(new Color(70, 130, 180));
        headerPanel.add(headerLabel);
        headerPanel.setPreferredSize(new Dimension(500, 60));
        add(headerPanel, BorderLayout.NORTH);

        // Form
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 15, 15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        memberIdField = new JTextField();
        nameField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();

        JLabel[] labels = {
            new JLabel("Member ID:"), new JLabel("Name:"), new JLabel("Email:"), new JLabel("Phone:")
        };
        JTextField[] fields = {memberIdField, nameField, emailField, phoneField};

        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);
        for (JLabel label : labels) label.setFont(labelFont);
        for (JTextField field : fields) field.setFont(fieldFont);

        for (int i = 0; i < labels.length; i++) {
            formPanel.add(labels[i]);
            formPanel.add(fields[i]);
        }

        add(formPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 10));
        addButton = new JButton("Add Member");
        clearButton = new JButton("Clear");
        addButton.setFont(fieldFont);
        clearButton.setFont(fieldFont);
        addButton.setBackground(new Color(34, 139, 34)); addButton.setForeground(Color.WHITE);
        clearButton.setBackground(new Color(220, 20, 60)); clearButton.setForeground(Color.WHITE);
        buttonPanel.add(addButton); buttonPanel.add(clearButton);
        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addMember());
        clearButton.addActionListener(e -> clearFields());
    }

    private void addMember() {
        String memberId = memberIdField.getText().trim();
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();

        if (memberId.isEmpty() || name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            JOptionPane.showMessageDialog(this, "Database not connected!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String sql = "INSERT INTO members (id, name, email, phone) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, Integer.parseInt(memberId));
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Member added successfully!");
            clearFields();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void clearFields() {
        memberIdField.setText(""); nameField.setText("");
        emailField.setText(""); phoneField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MemberForm().setVisible(true));
    }
}