-- Run once as root:  mysql -u root -p < setup.sql
CREATE DATABASE IF NOT EXISTS college;
CREATE USER IF NOT EXISTS 'student'@'localhost' IDENTIFIED BY 'java123';
GRANT ALL PRIVILEGES ON college.* TO 'student'@'localhost';

USE college;
DROP TABLE IF EXISTS student;
CREATE TABLE student (
    id      INT AUTO_INCREMENT PRIMARY KEY,
    name    VARCHAR(50) NOT NULL,
    program VARCHAR(30),
    marks   INT
);
INSERT INTO student (name, program, marks) VALUES ('Chiran', 'BE Software', 64);
