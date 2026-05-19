# Hostel Management System

A desktop-based Hostel Management System developed using **Java Swing**, **JDBC**, and **MySQL**.
This project helps manage hostel student records with features like login, signup, add student, update student, remove student, and view student list.

---

# Features

* User Login
* User Signup
* Add Student
* Update Student
* Remove Student
* View Student List
* MySQL Database Connectivity
* Transparent Modern UI
* Keyboard Enter Key Support
* Dashboard System

---

# Technologies Used

## Frontend / GUI

* Java Swing

## Backend

* Java

## Database

* MySQL

## Connectivity

* JDBC

## Build Tool

* Maven

## IDE

* VS Code / IntelliJ / Eclipse

---

# Project Structure

```bash
HostelManagementSystem
│
├── src
│   └── main
│       ├── java
│       │   └── com
│       │       ├── database
│       │       │   └── DatabaseConnection.java
│       │       │
│       │       ├── hostel
│       │       │   └── ui
│       │       │       ├── LoginFrame.java
│       │       │       ├── SignupFrame.java
│       │       │       ├── DashboardFrame.java
│       │       │       ├── AddStudentFrame.java
│       │       │       ├── UpdateStudentFrame.java
│       │       │       ├── RemoveStudentFrame.java
│       │       │       └── StudentListFrame.java
│       │       │
│       │       └── Main.java
│       │
│       └── resources
│           └── images
│               ├── background.png
│               └── home.png
│
└── pom.xml
```

---

# Database Setup

## Step 1: Open MySQL Workbench

Run the following SQL code:

```sql
CREATE DATABASE hostel_management;

USE hostel_management;

CREATE TABLE users(
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(100),
    password VARCHAR(100)
);

CREATE TABLE students(
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    mobile VARCHAR(20),
    email VARCHAR(100),
    room VARCHAR(20)
);

SELECT * FROM students;
```

---

# Database Configuration

Update your `DatabaseConnection.java` file:

```java
package com.database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hostel_management",
                    "root",
                    "your_password"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }

        return con;
    }
}
```

Replace:

```java
your_password
```

with your MySQL password.

---

# Maven Dependency

Add this dependency inside `pom.xml`

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>8.0.33</version>
</dependency>
```

---

# How To Run Project

## Step 1

Open project in VS Code / IntelliJ.

## Step 2

Configure MySQL database.

## Step 3

Run Maven install.

```bash
mvn clean install
```

## Step 4

Run project.

```bash
mvn exec:java "-Dexec.mainClass=com.hostel.Main"
```

---

# Screenshots

## Login Page

* Transparent Login Panel
* Background Image
* Login & Signup System

## Dashboard

* Add Student
* Remove Student
* Update Student
* Student List

---

# Functionalities

## Login

User can login using username and password.

## Signup

New users can create accounts.

## Add Student

Store student details in database.

## Update Student

Modify existing student details.

## Remove Student

Delete student records.

## Student List

Display all student records using JTable.

---

# Future Enhancements

* Room Allocation System
* Fee Management
* Attendance System
* Admin Panel
* Report Generation
* PDF Export
* Email Notifications

---

# Author

## Developed By

Nikhil Pawase

---

# License

This project is for educational purposes only.
