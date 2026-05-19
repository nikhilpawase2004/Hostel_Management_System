package com.hostel.ui;

import java.awt.BorderLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.database.DatabaseConnection;

public class StudentListFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    public StudentListFrame() {

        setTitle("Student List");
        setSize(700, 500);
        setLocationRelativeTo(null);

        String[] columns = {
                "ID",
                "Name",
                "Mobile",
                "Email",
                "Room"
        };

        model = new DefaultTableModel(columns, 0);

        table = new JTable(model);

        JScrollPane pane = new JScrollPane(table);

        add(pane, BorderLayout.CENTER);

        loadStudents();

        setVisible(true);
    }

    private void loadStudents() {

        try {

            Connection con =
                    DatabaseConnection.getConnection();

            String query =
                    "SELECT * FROM students";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            model.setRowCount(0);

            while (rs.next()) {

                Object[] row = {

                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("mobile"),
                        rs.getString("email"),
                        rs.getString("room")
                };

                model.addRow(row);
            }

        } catch (Exception ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(this,
                    ex.getMessage());
        }
    }
}