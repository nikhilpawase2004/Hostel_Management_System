DROP DATABASE IF EXISTS hostel_management;

CREATE DATABASE hostel_management;

USE hostel_management;

CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(100) NOT NULL,
    password VARCHAR(100) NOT NULL
);

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    mobile VARCHAR(20) NOT NULL,
    email VARCHAR(100) NOT NULL,
    room VARCHAR(20) NOT NULL
);

SELECT * FROM users;

SELECT * FROM students;