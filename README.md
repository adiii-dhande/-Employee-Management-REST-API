# 🚀 Employee Management System

### Core Java | OOP | JDBC | MySQL | Basic Spring Boot

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-orange?logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/OOP-Concepts-blue" />
  <img src="https://img.shields.io/badge/MySQL-Database-4479A1?logo=mysql&logoColor=white" />
  <img src="https://img.shields.io/badge/Spring_Boot-Basic-6DB33F?logo=springboot&logoColor=white" />
  <img src="https://img.shields.io/badge/JDBC-Database_Access-red" />
  <img src="https://img.shields.io/badge/JUnit-Testing-25A162?logo=junit5&logoColor=white" />
</p>

<p align="center">
  A beginner-friendly Java application to manage employee records using Core Java, Object-Oriented Programming, JDBC, and basic REST API functionality.
</p>

---

## 📌 About The Project

The **Employee Management System** is a beginner-level Java development project designed to perform basic employee record management operations.

The application allows users to add, view, search, update, and delete employee information.

The main focus of this project is to strengthen Core Java programming, understand OOP principles, work with MySQL using JDBC, and gain basic exposure to REST API development using Spring Boot.

## ✨ Features

| Feature | Description |
|---|---|
| ➕ Add Employee | Register a new employee |
| 📋 View Employees | Display all employee records |
| 🔍 Search Employee | Find an employee using ID |
| ✏️ Update Employee | Modify employee information |
| 🗑️ Delete Employee | Remove employee records |
| 💾 Database Connectivity | Store records using MySQL and JDBC |
| 🌐 REST API | Perform basic employee operations through HTTP requests |
| 🧪 Unit Testing | Test basic Java functionality |

## 🛠️ Technologies & Tools

| Category | Technology |
|---|---|
| Programming Language | Java 17 |
| Core Concepts | OOP, Collections, Exception Handling |
| Database Connectivity | JDBC |
| Database | MySQL |
| API Development | Basic REST API |
| Framework | Basic Spring Boot |
| Testing | JUnit 5, Postman |
| Build Tool | Maven |
| Version Control | Git & GitHub |

## 🧠 Core Java Concepts Used

This project focuses primarily on fundamental Java programming concepts.

- Classes and Objects
- Constructors and Methods
- Encapsulation
- Inheritance
- Polymorphism
- Abstraction
- Interfaces
- ArrayList and Collections
- Exception Handling
- Basic SQL Queries
- JDBC Connectivity

## 🏗️ Application Workflow

```mermaid
flowchart TD
    A["👤 User"] --> B["Employee Management Application"]
    B --> C["Core Java Business Logic"]
    C --> D["JDBC Connectivity"]
    D --> E[("MySQL Database")]
    B -.-> F["Basic REST API"]
```

## 📂 Project Structure

```text
employee-management-system/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/employee/
│   │   │       ├── model/
│   │   │       │   └── Employee.java
│   │   │       ├── dao/
│   │   │       │   └── EmployeeDAO.java
│   │   │       ├── service/
│   │   │       │   └── EmployeeService.java
│   │   │       ├── controller/
│   │   │       │   └── EmployeeController.java
│   │   │       └── Main.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│
├── pom.xml
└── README.md
```

## 🗄️ Database Design

**Database Name:** `employee_management`

### Employee Table

| Column | Data Type | Description |
|---|---|---|
| id | INT | Employee ID (Primary Key) |
| name | VARCHAR(100) | Employee Name |
| email | VARCHAR(100) | Employee Email |
| department | VARCHAR(100) | Department |
| salary | DOUBLE | Employee Salary |

### Create Database

```sql
CREATE DATABASE employee_management;

USE employee_management;

CREATE TABLE employees (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    department VARCHAR(100),
    salary DOUBLE
);
```

## 🌐 Basic REST API Endpoints

The project includes simple REST endpoints for employee management.

**Base URL:** `http://localhost:8080`

| HTTP Method | Endpoint | Operation |
|---|---|---|
| POST | `/employees` | Add Employee |
| GET | `/employees` | View All Employees |
| GET | `/employees/{id}` | Search Employee |
| PUT | `/employees/{id}` | Update Employee |
| DELETE | `/employees/{id}` | Delete Employee |

### Sample JSON Request

```json
{
  "name": "Rahul Sharma",
  "email": "rahul@gmail.com",
  "department": "IT",
  "salary": 30000
}
```

## ⚙️ Installation & Setup

### Prerequisites

- Java JDK 17
- MySQL Server
- IntelliJ IDEA or Eclipse
- Maven
- Postman
- Git

### 1. Clone Repository

```bash
git clone https://github.com/YOUR_USERNAME/employee-management-system.git
```

### 2. Create MySQL Database

Execute the SQL commands provided in the Database Design section.

### 3. Configure Database Connection

For JDBC, configure your database connection using your MySQL credentials.

For the basic Spring Boot REST API module, update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_management
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### 4. Run Application

Run the main Java application from your IDE.

For the Spring Boot REST API module, run:

```bash
mvn spring-boot:run
```

The API will be available at:

`http://localhost:8080`

## 🧪 Testing

The application can be tested using:

- JUnit 5 for basic unit testing.
- Postman for REST API testing.
- MySQL queries for database verification.

## 🚀 Future Enhancements

- Add input validation.
- Improve exception handling.
- Add employee search by department.
- Add basic logging.
- Explore AWS deployment.

## 👨‍💻 Author

**Aditya Dhande**

[![GitHub](https://img.shields.io/badge/GitHub-adiii--dhande-181717?logo=github)](https://github.com/adiii-dhande)

---

<p align="center">
  ☕ Built with Java | Focused on Learning Backend Development
  <br/><br/>
  ⭐ If you find this project useful, consider giving it a star!
</p>
