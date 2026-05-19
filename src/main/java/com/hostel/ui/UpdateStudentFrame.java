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

public class UpdateStudentFrame extends JFrame {

    JTextField idField;
    JTextField nameField;
    JTextField mobileField;
    JTextField emailField;
    JTextField roomField;

    JButton updateBtn;

    public UpdateStudentFrame() {

        setTitle("Update Student");

        setSize(550, 600);

        setLocationRelativeTo(null);

        setLayout(null);

        JLabel title = new JLabel("Update Student");

        title.setBounds(140, 20, 300, 40);

        title.setFont(new Font("Arial", Font.BOLD, 28));

        add(title);

        JLabel idLabel = new JLabel("ID");

        idLabel.setBounds(50, 100, 100, 30);

        add(idLabel);

        idField = new JTextField();

        idField.setBounds(180, 100, 250, 35);

        add(idField);

        JLabel nameLabel = new JLabel("Name");

        nameLabel.setBounds(50, 160, 100, 30);

        add(nameLabel);

        nameField = new JTextField();

        nameField.setBounds(180, 160, 250, 35);

        add(nameField);

        JLabel mobileLabel = new JLabel("Mobile");

        mobileLabel.setBounds(50, 220, 100, 30);

        add(mobileLabel);

        mobileField = new JTextField();

        mobileField.setBounds(180, 220, 250, 35);

        add(mobileField);

        JLabel emailLabel = new JLabel("Email");

        emailLabel.setBounds(50, 280, 100, 30);

        add(emailLabel);

        emailField = new JTextField();

        emailField.setBounds(180, 280, 250, 35);

        add(emailField);

        JLabel roomLabel = new JLabel("Room");

        roomLabel.setBounds(50, 340, 100, 30);

        add(roomLabel);

        roomField = new JTextField();

        roomField.setBounds(180, 340, 250, 35);

        add(roomField);

        updateBtn = new JButton("Update");

        updateBtn.setBounds(190, 430, 130, 40);

        add(updateBtn);

        updateBtn.addActionListener(e -> updateStudent());

        getRootPane().setDefaultButton(updateBtn);

        setVisible(true);
    }

    private void updateStudent() {

        try {

            Connection con =
                    DatabaseConnection.getConnection();

            String query =
                    "UPDATE students SET name=?, mobile=?, email=?, room=? WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, nameField.getText());

            ps.setString(2, mobileField.getText());

            ps.setString(3, emailField.getText());

            ps.setString(4, roomField.getText());

            ps.setInt(5,
                    Integer.parseInt(idField.getText()));

            int rows = ps.executeUpdate();

            if (rows > 0) {

                JOptionPane.showMessageDialog(this,
                        "Student Updated Successfully");

            } else {

                JOptionPane.showMessageDialog(this,
                        "Student ID Not Found");
            }

            con.close();

        } catch (Exception ex) {

            ex.printStackTrace();
        }
    }
}