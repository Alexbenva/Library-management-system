package member;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import db.DBConnection;

public class MemberView extends JFrame {

    private JTable memberTable;
    private DefaultTableModel tableModel;

    public MemberView() {
        setTitle("View Members");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel headerPanel = new JPanel();
        JLabel headerLabel = new JLabel("Member List");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.setBackground(new Color(70, 130, 180));
        headerPanel.add(headerLabel);
        headerPanel.setPreferredSize(new Dimension(700, 60));
        add(headerPanel, BorderLayout.NORTH);

        String[] columns = {"Member ID", "Name", "Email", "Phone"};
        tableModel = new DefaultTableModel(columns, 0);
        memberTable = new JTable(tableModel);
        memberTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        memberTable.setRowHeight(25);
        memberTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        memberTable.getTableHeader().setBackground(new Color(70, 130, 180));
        memberTable.getTableHeader().setForeground(Color.WHITE);
        add(new JScrollPane(memberTable), BorderLayout.CENTER);

        populateTableFromDB();
    }

    private void populateTableFromDB() {
        Connection conn = DBConnection.getConnection();
        if (conn == null) return;

        String sql = "SELECT * FROM members";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            tableModel.setRowCount(0);
            while (rs.next()) {
                tableModel.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error fetching members: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MemberView().setVisible(true));
    }
}