package com.hostel;

import java.sql.Connection;

import com.database.DatabaseConnection;

public class TestConnection {

    public static void main(String[] args) {

        try {

            Connection con = DatabaseConnection.getConnection();

            if (con != null) {
                System.out.println("DATABASE CONNECTED SUCCESSFULLY");
            } else {
                System.out.println("DATABASE CONNECTION FAILED");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}