package com.database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    private static Connection con;

    public static Connection getConnection() {

        try {

            if (con == null || con.isClosed()) {

                Class.forName("com.mysql.cj.jdbc.Driver");

                con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/hostel_management",
                        "root",
                        "root"
                );

                System.out.println("Database Connected Successfully");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return con;
    }
}