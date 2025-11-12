package com.smartbuild;

import javax.swing.*;
import java.awt.*;

public class SmartBuildUI {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SmartBuildUI::new);
    }

    public SmartBuildUI() {
        JFrame frame = new JFrame("SmartBuild - Plataforma de Gestión de Proyectos");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // Panel principal
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(240, 245, 250));

        // Logo / Título
        JLabel title = new JLabel("SMARTBUILD", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(new Color(25, 118, 210));
        title.setBorder(BorderFactory.createEmptyBorder(30, 0, 10, 0));

        // Panel de login
        JPanel loginPanel = new JPanel();
        loginPanel.setPreferredSize(new Dimension(300, 200));
        loginPanel.setBackground(Color.WHITE);
        loginPanel.setLayout(new GridBagLayout());
        loginPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 0, 8, 0);

        JLabel lblUser = new JLabel("Usuario:");
        JTextField txtUser = new JTextField(15);

        JLabel lblPass = new JLabel("Contraseña:");
        JPasswordField txtPass = new JPasswordField(15);

        JButton btnLogin = new JButton("Iniciar Sesión");
        btnLogin.setBackground(new Color(25, 118, 210));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));

        gbc.gridx = 0;
        gbc.gridy = 0;
        loginPanel.add(lblUser, gbc);

        gbc.gridy++;
        loginPanel.add(txtUser, gbc);

        gbc.gridy++;
        loginPanel.add(lblPass, gbc);

        gbc.gridy++;
        loginPanel.add(txtPass, gbc);

        gbc.gridy++;
        loginPanel.add(btnLogin, gbc);

        // Panel central (centrar login)
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(new Color(240, 245, 250));
        centerPanel.add(loginPanel);

        // Agregar todo al frame
        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        frame.add(mainPanel);

        frame.setVisible(true);
    }
}
