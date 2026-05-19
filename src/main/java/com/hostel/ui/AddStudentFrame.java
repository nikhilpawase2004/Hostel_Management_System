package com.hostel.ui;

import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import com.database.DatabaseConnection;

public class AddStudentFrame extends JFrame {

    JTextField nameField;
    JTextField mobileField;
    JTextField emailField;
    JTextField roomField;

    JButton addButton;

    public AddStudentFrame() {

        setTitle("Add Student");
        setSize(550, 500);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel title = new JLabel("Add Student");
        title.setBounds(180, 30, 250, 40);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title);

        JLabel nameLabel = new JLabel("Name");
        nameLabel.setBounds(60, 120, 100, 30);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(180, 120, 250, 35);
        add(nameField);

        JLabel mobileLabel = new JLabel("Mobile");
        mobileLabel.setBounds(60, 180, 100, 30);
        add(mobileLabel);

        mobileField = new JTextField();
        mobileField.setBounds(180, 180, 250, 35);
        add(mobileField);

        JLabel emailLabel = new JLabel("Email");
        emailLabel.setBounds(60, 240, 100, 30);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(180, 240, 250, 35);
        add(emailField);

        JLabel roomLabel = new JLabel("Room");
        roomLabel.setBounds(60, 300, 100, 30);
        add(roomLabel);

        roomField = new JTextField();
        roomField.setBounds(180, 300, 250, 35);
        add(roomField);

        addButton = new JButton("Add");
        addButton.setBounds(200, 380, 120, 40);
        add(addButton);

        getRootPane().setDefaultButton(addButton);

        addButton.addActionListener(e -> addStudent());

        setVisible(true);
    }

    private void addStudent() {

        String name = nameField.getText();
        String mobile = mobileField.getText();
        String email = emailField.getText();
        String room = roomField.getText();

        if(name.isEmpty() || mobile.isEmpty() ||
                email.isEmpty() || room.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please Fill All Fields");

            return;
        }

        try {

            Connection con = DatabaseConnection.getConnection();

            if(con == null) {

                JOptionPane.showMessageDialog(this,
                        "Database Connection Failed");

                return;
            }

            String query =
                    "INSERT INTO students(name,mobile,email,room) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, mobile);
            ps.setString(3, email);
            ps.setString(4, room);

            int result = ps.executeUpdate();

            if(result > 0) {

                JOptionPane.showMessageDialog(this,
                        "Student Added Successfully");

                nameField.setText("");
                mobileField.setText("");
                emailField.setText("");
                roomField.setText("");

            } else {

                JOptionPane.showMessageDialog(this,
                        "Failed To Add Student");
            }

        } catch (Exception ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(this,
                    ex.getMessage());
        }
    }
}