CREATE DATABASE IF NOT EXISTS employee_management;
USE employee_management;

CREATE TABLE IF NOT EXISTS employees (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL,
    department VARCHAR(100) NOT NULL,
    salary DECIMAL(12, 2) NOT NULL
);

INSERT INTO employees (name, email, department, salary)
VALUES
('Rahul Sharma', 'rahul@example.com', 'IT', 35000.00),
('Priya Patel', 'priya@example.com', 'HR', 32000.00);
