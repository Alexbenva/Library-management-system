package main;

import book.BookForm;
import book.BookView;
import member.MemberForm;
import member.MemberView;
import transaction.IssueBookForm;
import transaction.ReturnBookForm;

import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::showDashboard);
    }

    private static void showDashboard() {
        JFrame frame = new JFrame("Library Management System");
        frame.setSize(500, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        // ===== Top Header =====
        JPanel topPanel = new JPanel();
        JLabel header = new JLabel("Library Management Dashboard");
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setForeground(Color.WHITE);
        topPanel.setBackground(new Color(170, 130, 180)); // Purple tone
        topPanel.add(header);
        topPanel.setPreferredSize(new Dimension(500, 70));
        frame.add(topPanel, BorderLayout.NORTH);

        // ===== Button Panel =====
        JPanel buttonPanel = new JPanel(new GridLayout(6, 1, 15, 15));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 60, 20, 60));

        JButton bookFormBtn = createStyledButton("Manage Books (Add)");
        JButton bookViewBtn = createStyledButton("View Books");
        JButton memberFormBtn = createStyledButton("Manage Members (Add)");
        JButton memberViewBtn = createStyledButton("View Members");
        JButton issueBtn = createStyledButton("Issue Book");
        JButton returnBtn = createStyledButton("Return Book");

        JButton[] buttons = {bookFormBtn, bookViewBtn, memberFormBtn, memberViewBtn, issueBtn, returnBtn};
        for (JButton b : buttons) {
            buttonPanel.add(b);
        }

        frame.add(buttonPanel, BorderLayout.CENTER);

        // ===== Button Actions =====
        bookFormBtn.addActionListener(e -> new BookForm().setVisible(true));
        bookViewBtn.addActionListener(e -> new BookView().setVisible(true));
        memberFormBtn.addActionListener(e -> new MemberForm().setVisible(true));
        memberViewBtn.addActionListener(e -> new MemberView().setVisible(true));
        issueBtn.addActionListener(e -> new IssueBookForm().setVisible(true));
        returnBtn.addActionListener(e -> new ReturnBookForm().setVisible(true));

        frame.setVisible(true);
    }

    // ===== Helper: Create styled buttons =====
    private static JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(new Color(70, 130, 180)); // Steel Blue
        button.setForeground(Color.YELLOW);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(new Color(25, 25, 112), 2)); // Dark Blue border
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(70, 149, 237)); // Lighter blue
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(70, 130, 180));
            }
        });
        return button;
    }
}