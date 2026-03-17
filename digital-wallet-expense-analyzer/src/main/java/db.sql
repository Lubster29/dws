CREATE DATABASE digital_wallet;

USE digital_wallet;

CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100),
    password VARCHAR(100)
);

CREATE TABLE expenses (
    expense_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    amount DOUBLE,
    category VARCHAR(50),
    description VARCHAR(200),
    expense_date DATE,
    FOREIGN KEY(user_id) REFERENCES users(user_id)
);