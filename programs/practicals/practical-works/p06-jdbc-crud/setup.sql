-- Practical 6 database. Run once:  mysql -u root -p < setup.sql
CREATE DATABASE IF NOT EXISTS cosmos_lab;
CREATE USER IF NOT EXISTS 'student'@'localhost' IDENTIFIED BY 'java123';
GRANT ALL PRIVILEGES ON cosmos_lab.* TO 'student'@'localhost';

USE cosmos_lab;
DROP TABLE IF EXISTS student;
CREATE TABLE student (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    roll     VARCHAR(10) NOT NULL UNIQUE,         -- duplicate roll numbers are rejected
    name     VARCHAR(50) NOT NULL,
    program  VARCHAR(20) NOT NULL,
    semester INT NOT NULL CHECK (semester BETWEEN 1 AND 8),
    marks    INT NOT NULL CHECK (marks BETWEEN 0 AND 100)
);
INSERT INTO student (roll, name, program, semester, marks) VALUES
    ('IT-01', 'Aarav',  'BE IT',       5, 78),
    ('CE-07', 'Bina',   'BE Computer', 5, 91),
    ('SE-03', 'Chiran', 'BE Software', 3, 64);
