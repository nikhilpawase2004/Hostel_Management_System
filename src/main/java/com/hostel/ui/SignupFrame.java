package com.hostel.ui;

import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import com.database.DatabaseConnection;

public class SignupFrame extends JFrame {

    JTextField usernameField;

    JPasswordField passwordField;

    JButton signupButton;

    public SignupFrame() {

        setTitle("Signup");

        setSize(500, 400);

        setLocationRelativeTo(null);

        setLayout(null);

        JLabel title = new JLabel("Signup");

        title.setBounds(180, 30, 200, 40);

        title.setFont(new Font("Arial", Font.BOLD, 32));

        add(title);

        JLabel userLabel = new JLabel("Username");

        userLabel.setBounds(60, 100, 100, 30);

        add(userLabel);

        usernameField = new JTextField();

        usernameField.setBounds(180, 100, 220, 35);

        add(usernameField);

        JLabel passLabel = new JLabel("Password");

        passLabel.setBounds(60, 180, 100, 30);

        add(passLabel);

        passwordField = new JPasswordField();

        passwordField.setBounds(180, 180, 220, 35);

        add(passwordField);

        signupButton = new JButton("Signup");

        signupButton.setBounds(180, 270, 120, 40);

        add(signupButton);

        signupButton.addActionListener(e -> signup());

        // ENTER KEY ENABLE
        getRootPane().setDefaultButton(signupButton);

        usernameField.addActionListener(
                e -> signupButton.doClick()
        );

        passwordField.addActionListener(
                e -> signupButton.doClick()
        );

        setVisible(true);
    }

    private void signup() {

        try {

            Connection con =
                    DatabaseConnection.getConnection();

            String query =
                    "INSERT INTO users(username,password) VALUES(?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, usernameField.getText());

            ps.setString(2,
                    String.valueOf(passwordField.getPassword()));

            int rows = ps.executeUpdate();

            if (rows > 0) {

                JOptionPane.showMessageDialog(this,
                        "Signup Successful");

                new LoginFrame();

                dispose();
            }

            con.close();

        } catch (Exception ex) {

            ex.printStackTrace();
        }
    }
}