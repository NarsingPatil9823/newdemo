package org.example.login.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class DashboardUI extends JFrame {

    private final DefaultTableModel tableModel;
    private final JTable transactionTable;
    private final String userRole;

    private static final String DB_URL = "jdbc:postgresql://localhost:5432/mydb";
    private static final String DB_USER = "postgres";
    private static final String DB_PASSWORD = "root";

    public DashboardUI(String userRole) {
        this.userRole = userRole;

        setTitle("Transaction Dashboard - " + userRole.toUpperCase());
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(0, 102, 204));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel lblWelcome = new JLabel("Welcome to Transaction Dashboard", SwingConstants.LEFT);
        lblWelcome.setForeground(Color.WHITE);
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> {
            dispose();
            new LoginUI().setVisible(true);
        });
        topPanel.add(lblWelcome, BorderLayout.WEST);
        topPanel.add(btnLogout, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // Left panel (buttons)
        JPanel leftPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton btnAdd = new JButton("Add Transaction");
        JButton btnView = new JButton("View Transactions");
        JButton btnUpdate = new JButton("Update Transaction");
        JButton btnDelete = new JButton("Delete Transaction");
        JButton btnReports = new JButton("Reports");

        JButton[] buttons = {btnAdd, btnView, btnUpdate, btnDelete, btnReports};
        for (JButton btn : buttons) {
            btn.setBackground(new Color(0, 102, 204));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            leftPanel.add(btn);
        }
        add(leftPanel, BorderLayout.WEST);

        if (!userRole.equalsIgnoreCase("admin")) {
            btnAdd.setEnabled(false);
            btnUpdate.setEnabled(false);
            btnDelete.setEnabled(false);
        }

        // Center panel (table)
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] columns = {"Transaction ID", "Date", "Description", "Amount", "Type"};
        tableModel = new DefaultTableModel(columns, 0);
        transactionTable = new JTable(tableModel);
        transactionTable.setFillsViewportHeight(true);
        centerPanel.add(new JScrollPane(transactionTable), BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        // Load table from DB
        createTransactionsTableIfNotExists();
        loadTransactionsFromDB();

        // Footer
        JLabel lblFooter = new JLabel("© 2025 My Transaction App", SwingConstants.CENTER);
        lblFooter.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        add(lblFooter, BorderLayout.SOUTH);

        // Button actions
        btnAdd.addActionListener(e -> addTransaction());
        btnView.addActionListener(e -> viewTransactions());
        btnUpdate.addActionListener(e -> updateTransaction());
        btnDelete.addActionListener(e -> deleteTransaction());
        btnReports.addActionListener(e -> generateReports());
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    private void createTransactionsTableIfNotExists() {
        String sql = "CREATE TABLE IF NOT EXISTS transactions (" +
                "id VARCHAR(50) PRIMARY KEY," +
                "date TIMESTAMP NOT NULL," +
                "description TEXT," +
                "amount NUMERIC(10,2)," +
                "type VARCHAR(10))";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error creating table: " + e.getMessage());
        }
    }

    private void loadTransactionsFromDB() {
        tableModel.setRowCount(0);
        String sql = "SELECT * FROM transactions ORDER BY date DESC";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                tableModel.addRow(new Object[]{
                        rs.getString("id"),
                        rs.getTimestamp("date").toLocalDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),
                        rs.getString("description"),
                        rs.getDouble("amount"),
                        rs.getString("type")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading transactions: " + e.getMessage());
        }
    }

/*    private void addTransaction() {
        JTextField txtDesc = new JTextField();
        JTextField txtAmount = new JTextField();
        JComboBox<String> cmbType = new JComboBox<>(new String[]{"Credit", "Debit"});

        Object[] fields = {
                "Description:", txtDesc,
                "Amount:", txtAmount,
                "Type:", cmbType
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Add Transaction", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            String generatedId = UUID.randomUUID().toString();  // AUTO ID
            LocalDateTime now = LocalDateTime.now();

            try (Connection conn = getConnection();
                 PreparedStatement ps = conn.prepareStatement(
                         "INSERT INTO transactions (id, date, description, amount, type) VALUES (?, ?, ?, ?, ?)"
                 )) {

                ps.setString(1, generatedId);
                ps.setTimestamp(2, Timestamp.valueOf(now));
                ps.setString(3, txtDesc.getText());
                ps.setDouble(4, Double.parseDouble(txtAmount.getText()));
                ps.setString(5, cmbType.getSelectedItem().toString());
                ps.executeUpdate();

                tableModel.addRow(new Object[]{
                        generatedId,
                        now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),
                        txtDesc.getText(),
                        txtAmount.getText(),
                        cmbType.getSelectedItem()
                });

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error adding transaction: " + e.getMessage());
            }
        }
    }

 */
private String generateUniqueId(Connection conn) throws SQLException {
    String id;

    String sql = "SELECT COUNT(*) FROM transactions WHERE id = ?";

    do {
        id = UUID.randomUUID().toString(); // Generate new ID

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            rs.next();

            // If count == 0, ID does NOT exist
            if (rs.getInt(1) == 0) {
                break;
            }
        }
    } while (true);

    return id;
}


    private void addTransaction() {
        JTextField txtDesc = new JTextField();
        JTextField txtAmount = new JTextField();
        JComboBox<String> cmbType = new JComboBox<>(new String[]{"Credit", "Debit"});

        Object[] fields = {
                "Description:", txtDesc,
                "Amount:", txtAmount,
                "Type:", cmbType
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Add Transaction", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            LocalDateTime now = LocalDateTime.now();

            try (Connection conn = getConnection()) {

                // Generate unique transaction ID
                String generatedId = generateUniqueId(conn);

                try (PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO transactions (id, date, description, amount, type) VALUES (?, ?, ?, ?, ?)")) {

                    ps.setString(1, generatedId);
                    ps.setTimestamp(2, Timestamp.valueOf(now));
                    ps.setString(3, txtDesc.getText());
                    ps.setDouble(4, Double.parseDouble(txtAmount.getText()));
                    ps.setString(5, cmbType.getSelectedItem().toString());
                    ps.executeUpdate();

                    tableModel.addRow(new Object[]{
                            generatedId,
                            now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),
                            txtDesc.getText(),
                            txtAmount.getText(),
                            cmbType.getSelectedItem()
                    });

                }

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error adding transaction: " + e.getMessage());
            }
        }
    }



    private void viewTransactions() {
        if (tableModel.getRowCount() == 0)
            JOptionPane.showMessageDialog(this, "No transactions found.");
        else
            JOptionPane.showMessageDialog(this, "Transactions are displayed in the table.");
    }

    private void updateTransaction() {
        int row = transactionTable.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Select a transaction to update."); return; }

        JTextField txtId = new JTextField(tableModel.getValueAt(row, 0).toString());
        JTextField txtDesc = new JTextField(tableModel.getValueAt(row, 2).toString());
        JTextField txtAmount = new JTextField(tableModel.getValueAt(row, 3).toString());
        JComboBox<String> cmbType = new JComboBox<>(new String[]{"Credit", "Debit"});
        cmbType.setSelectedItem(tableModel.getValueAt(row, 4));

        Object[] fields = {"Transaction ID:", txtId, "Description:", txtDesc, "Amount:", txtAmount, "Type:", cmbType};
        int option = JOptionPane.showConfirmDialog(this, fields, "Update Transaction", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try (Connection conn = getConnection();
                 PreparedStatement ps = conn.prepareStatement("UPDATE transactions SET description=?, amount=?, type=? WHERE id=?")) {
                ps.setString(1, txtDesc.getText());
                ps.setDouble(2, Double.parseDouble(txtAmount.getText()));
                ps.setString(3, cmbType.getSelectedItem().toString());
                ps.setString(4, txtId.getText());
                ps.executeUpdate();

                tableModel.setValueAt(txtDesc.getText(), row, 2);
                tableModel.setValueAt(txtAmount.getText(), row, 3);
                tableModel.setValueAt(cmbType.getSelectedItem(), row, 4);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error updating transaction: " + e.getMessage());
            }
        }
    }

    private void deleteTransaction() {
        int row = transactionTable.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Select a transaction to delete."); return; }

        String id = tableModel.getValueAt(row, 0).toString();
        int option = JOptionPane.showConfirmDialog(this, "Are you sure?", "Delete", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            try (Connection conn = getConnection();
                 PreparedStatement ps = conn.prepareStatement("DELETE FROM transactions WHERE id=?")) {
                ps.setString(1, id);
                ps.executeUpdate();
                tableModel.removeRow(row);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error deleting transaction: " + e.getMessage());
            }
        }
    }

    private void generateReports() {
        double totalCredit = 0, totalDebit = 0;
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String type = tableModel.getValueAt(i, 4).toString();
            double amount = Double.parseDouble(tableModel.getValueAt(i, 3).toString());
            if (type.equalsIgnoreCase("Credit")) totalCredit += amount;
            else totalDebit += amount;
        }
        JOptionPane.showMessageDialog(this,
                "Total Transactions: " + tableModel.getRowCount() +
                        "\nTotal Credit: " + totalCredit +
                        "\nTotal Debit: " + totalDebit);
    }
}
