-- setup.sql   (run once:  mysql -u root -p < setup.sql)
CREATE DATABASE IF NOT EXISTS cosmos;
USE cosmos;
CREATE USER IF NOT EXISTS 'student'@'localhost' IDENTIFIED BY 'java123';
GRANT ALL PRIVILEGES ON cosmos.* TO 'student'@'localhost';

CREATE TABLE IF NOT EXISTS account (
    id      INT PRIMARY KEY,
    holder  VARCHAR(50),
    balance DECIMAL(10,2));
INSERT INTO account VALUES (1,'Ram',5000), (2,'Sita',3000);

CREATE TABLE IF NOT EXISTS users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(30) UNIQUE,
    password VARCHAR(60));
INSERT INTO users(username, password) VALUES ('admin','secret'), ('ram','ram@123');
