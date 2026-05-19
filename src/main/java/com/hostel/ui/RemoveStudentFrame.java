package com.hostel.ui;

import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import com.database.DatabaseConnection;

public class RemoveStudentFrame extends JFrame {

    JTextField idField;

    JButton removeBtn;

    public RemoveStudentFrame() {

        setTitle("Remove Student");

        setSize(400, 250);

        setLocationRelativeTo(null);

        setLayout(null);

        JLabel label = new JLabel("Student ID");

        label.setBounds(40, 60, 100, 30);

        add(label);

        idField = new JTextField();

        idField.setBounds(150, 60, 180, 35);

        add(idField);

        removeBtn = new JButton("Remove");

        removeBtn.setBounds(130, 130, 120, 40);

        add(removeBtn);

        removeBtn.addActionListener(e -> removeStudent());

        // ENTER KEY SUPPORT
        getRootPane().setDefaultButton(removeBtn);

        setVisible(true);
    }

    private void removeStudent() {

        try {

            Connection con = DatabaseConnection.getConnection();

            String query =
                    "DELETE FROM students WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, Integer.parseInt(idField.getText()));

            int rows = ps.executeUpdate();

            if (rows > 0) {

                JOptionPane.showMessageDialog(this,
                        "Student Removed Successfully");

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