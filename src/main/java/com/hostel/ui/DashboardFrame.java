package com.hostel.ui;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        setTitle("Hostel Dashboard");
        setSize(1500, 900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // LEFT PANEL
        JPanel sidePanel = new JPanel();
        sidePanel.setBounds(0, 0, 310, 900);
        sidePanel.setBackground(new Color(30, 30, 30));
        sidePanel.setLayout(null);

        JLabel title = new JLabel("HOSTEL SYSTEM");
        title.setBounds(20, 50, 260, 40);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 28));

        sidePanel.add(title);

        JButton addBtn = new JButton("Add Student");
        addBtn.setBounds(35, 180, 220, 50);

        JButton removeBtn = new JButton("Remove Student");
        removeBtn.setBounds(35, 270, 220, 50);

        JButton updateBtn = new JButton("Update Student");
        updateBtn.setBounds(35, 360, 220, 50);

        JButton listBtn = new JButton("Student List");
        listBtn.setBounds(35, 450, 220, 50);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(35, 730, 220, 50);

        Font btnFont = new Font("Arial", Font.BOLD, 18);

        addBtn.setFont(btnFont);
        removeBtn.setFont(btnFont);
        updateBtn.setFont(btnFont);
        listBtn.setFont(btnFont);
        logoutBtn.setFont(btnFont);

        sidePanel.add(addBtn);
        sidePanel.add(removeBtn);
        sidePanel.add(updateBtn);
        sidePanel.add(listBtn);
        sidePanel.add(logoutBtn);

        add(sidePanel);

        // MAIN PANEL
        JPanel mainPanel = new JPanel();
        mainPanel.setBounds(310, 0, 1190, 900);
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setLayout(null);

        JLabel welcome = new JLabel("Welcome To Hostel Management System");
        welcome.setBounds(170, 120, 900, 60);
        welcome.setFont(new Font("Arial", Font.BOLD, 40));

        mainPanel.add(welcome);

        add(mainPanel);

        // BUTTON ACTIONS

        addBtn.addActionListener(e -> new AddStudentFrame());

        removeBtn.addActionListener(e -> new RemoveStudentFrame());

        updateBtn.addActionListener(e -> new UpdateStudentFrame());

        listBtn.addActionListener(e -> new StudentListFrame());

        logoutBtn.addActionListener(e -> {

            new LoginFrame();

            dispose();
        });

        setVisible(true);
    }
}