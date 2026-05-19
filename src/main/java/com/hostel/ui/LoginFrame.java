package com.hostel.ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import com.database.DatabaseConnection;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginFrame() {

        setTitle("Hostel Management System");
        setSize(1600, 900);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // BACKGROUND IMAGE
        ImageIcon bgIcon = new ImageIcon(
                getClass().getResource("/images/background.png")
        );

        Image bgImage = bgIcon.getImage().getScaledInstance(
                1600,
                900,
                Image.SCALE_SMOOTH
        );

        JLabel background = new JLabel(new ImageIcon(bgImage));
        background.setBounds(0, 0, 1600, 900);
        background.setLayout(null);

        add(background);

        // TITLE
        JLabel title = new JLabel("Hostel Management System");
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setForeground(Color.GREEN);
        title.setBounds(500, 70, 700, 60);

        background.add(title);

        // TRANSPARENT LOGIN PANEL
        JPanel panel = new JPanel();
        panel.setLayout(null);

        // FULL TRANSPARENT
        panel.setOpaque(false);

        // POSITION
        panel.setBounds(520, 260, 650, 350);

        background.add(panel);

        // USERNAME LABEL
        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("Arial", Font.BOLD, 18));
        userLabel.setForeground(Color.WHITE);
        userLabel.setBounds(270, 90, 150, 35);

        panel.add(userLabel);

        // USERNAME FIELD
        usernameField = new JTextField();
        usernameField.setBounds(370, 90, 220, 38);

        panel.add(usernameField);

        // PASSWORD LABEL
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Arial", Font.BOLD, 18));
        passLabel.setForeground(Color.WHITE);
        passLabel.setBounds(270, 180, 150, 35);

        panel.add(passLabel);

        // PASSWORD FIELD
        passwordField = new JPasswordField();
        passwordField.setBounds(370, 180, 220, 38);

        panel.add(passwordField);

        // LOGIN BUTTON
        JButton loginButton = new JButton("Login");
        loginButton.setFont(new Font("Arial", Font.BOLD, 18));
        loginButton.setBounds(270, 270, 130, 42);

        panel.add(loginButton);

        // SIGNUP BUTTON
        JButton signupButton = new JButton("Signup");
        signupButton.setFont(new Font("Arial", Font.BOLD, 18));
        signupButton.setBounds(450, 270, 130, 42);

        panel.add(signupButton);

        // LOGIN ACTION
        loginButton.addActionListener(e -> login());

        // ================= ENTER KEY FOR LOGIN =================

        getRootPane().setDefaultButton(loginButton);

        usernameField.addActionListener(e -> login());

        passwordField.addActionListener(e -> login());

        // SIGNUP ACTION
        signupButton.addActionListener(e -> {
            new SignupFrame();
            dispose();
        });

        setVisible(true);
    }

    // LOGIN METHOD
    private void login() {

        String username = usernameField.getText();
        String password = String.valueOf(passwordField.getPassword());

        try {

            Connection con = DatabaseConnection.getConnection();

            String query =
                    "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Login Successful"
                );

                new DashboardFrame();

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Username or Password"
                );
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage()
            );
        }
    }
}