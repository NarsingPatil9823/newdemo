package org.example.login.ui;

import org.example.login.service.AuthService;

import javax.swing.*;
import java.awt.*;

public class LoginUI extends JFrame {

    private final AuthService authService = new AuthService();

    public LoginUI() {

        // Window settings
        setTitle("Login Page");
        setSize(400, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        // ---------- MAIN BACKGROUND PANEL ----------
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(235, 235, 235));
        add(mainPanel);

        // ---------- BOX PANEL (Bordered) ----------
        JPanel boxPanel = new JPanel(new GridBagLayout());
        boxPanel.setBackground(new Color(235, 245, 255));
        boxPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 2),
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        ));
        mainPanel.add(boxPanel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 10, 0);

        // ---------- TITLE ----------
        JLabel lblTitle = new JLabel("LOGIN", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(new Color(0, 51, 102));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        boxPanel.add(lblTitle, gbc);

        // ---------- USERNAME ----------
        JLabel lblUser = new JLabel("Username:");
        lblUser.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        boxPanel.add(lblUser, gbc);

        JTextField txtUser = new JTextField(18);
        txtUser.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1;
        boxPanel.add(txtUser, gbc);

        gbc.gridx = 0; // reset

        // ---------- PASSWORD ----------
        JLabel lblPass = new JLabel("Password:");
        lblPass.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridy = 2;
        boxPanel.add(lblPass, gbc);

        JPasswordField txtPass = new JPasswordField(18);
        txtPass.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1;
        boxPanel.add(txtPass, gbc);

        // ---------- LOGIN BUTTON ----------
        JButton btnLogin = new JButton("Login");
        btnLogin.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogin.setBackground(new Color(0, 102, 204));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect
        btnLogin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnLogin.setBackground(new Color(0, 80, 180));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnLogin.setBackground(new Color(0, 102, 204));
            }
        });

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        boxPanel.add(btnLogin, gbc);

        // Make Enter key trigger login
        getRootPane().setDefaultButton(btnLogin);

        // ---------- LOGIN ACTION ----------
        btnLogin.addActionListener(e -> {
            try {
                String user = txtUser.getText().trim();
                String pass = new String(txtPass.getPassword()).trim();

                // Get role from AuthService (checks admin or user credentials)
                String role = authService.getRole(user, pass);

                if (role != null) {
                    JOptionPane.showMessageDialog(this, "Login Successful! Role: " + role);
                    new DashboardUI(role).setVisible(true); // pass role to Dashboard
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Credentials!");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
    }

    // ---------- MAIN ----------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginUI().setVisible(true));
    }
}
