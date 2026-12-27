# 🚀 Employee Management REST API

### A Simple Java Backend Application | Spring Boot · REST API · MySQL

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-orange?logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?logo=springboot&logoColor=white" />
  <img src="https://img.shields.io/badge/MySQL-Database-4479A1?logo=mysql&logoColor=white" />
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven&logoColor=white" />
  <img src="https://img.shields.io/badge/API-REST-blue?logo=fastapi&logoColor=white" />
  <img src="https://img.shields.io/badge/Testing-JUnit_5-25A162?logo=junit5&logoColor=white" />
</p>

<p align="center">
  <b>A beginner-friendly backend project demonstrating Java, OOP concepts, RESTful API development, database integration, and unit testing.</b>
</p>

---

## 📌 About The Project

The **Employee Management REST API** is a basic backend application developed using Java and Spring Boot.

It provides RESTful endpoints to manage employee records, allowing users to create, retrieve, update, and delete employee information.

The application uses MySQL for persistent data storage and follows a simple layered architecture to maintain clean and organized code.

## ✨ Features

| Feature | Description |
|---|---|
| ➕ Create Employee | Add new employee records |
| 📋 View Employees | Retrieve all employee records |
| 🔍 Search Employee | Find employees using their ID |
| ✏️ Update Employee | Modify existing employee details |
| 🗑️ Delete Employee | Remove employee records |
| 🗄️ Database Integration | Store records in MySQL |
| 🧪 Unit Testing | Test basic application functionality |

## 🛠️ Tech Stack

| Category | Technologies |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.x |
| API Development | Spring Web, REST API |
| Database | MySQL |
| ORM | Spring Data JPA, Hibernate |
| Build Tool | Maven |
| API Testing | Postman |
| Unit Testing | JUnit 5 |
| Version Control | Git & GitHub |

## 🏗️ Application Architecture

The project follows a layered architecture to separate responsibilities and make the application easier to understand and maintain.

```mermaid
flowchart TD
    A["👤 Client / Postman"] --> B["🌐 REST Controller"]
    B --> C["⚙️ Service Layer"]
    C --> D["📦 Repository Layer"]
    D --> E[("🗄️ MySQL Database")]

    style A fill:#dbeafe,stroke:#2563eb,color:#111827
    style B fill:#dcfce7,stroke:#16a34a,color:#111827
    style C fill:#fef3c7,stroke:#d97706,color:#111827
    style D fill:#f3e8ff,stroke:#9333ea,color:#111827
    style E fill:#fee2e2,stroke:#dc2626,color:#111827
```

### 📂 Project Structure

```text
employee-management-rest-api/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/employee/
│   │   │       ├── controller/
│   │   │       ├── service/
│   │   │       ├── repository/
│   │   │       ├── entity/
│   │   │       └── EmployeeApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│           └── com/example/employee/
│
├── pom.xml
└── README.md
```

## 🔗 REST API Documentation

**Base URL:** `http://localhost:8080`

| HTTP Method | Endpoint | Operation |
|---|---|---|
| 🟢 POST | `/employees` | Create employee |
| 🔵 GET | `/employees` | Get all employees |
| 🔵 GET | `/employees/{id}` | Get employee by ID |
| 🟠 PUT | `/employees/{id}` | Update employee |
| 🔴 DELETE | `/employees/{id}` | Delete employee |

### 📥 Sample Request

**POST** `/employees`

```json
{
  "name": "Rahul Sharma",
  "email": "rahul@gmail.com",
  "department": "IT",
  "salary": 35000
}
```

## ⚙️ Getting Started

Follow these steps to run the project locally.

### 1️⃣ Prerequisites

- Java JDK 17
- IntelliJ IDEA or Eclipse
- MySQL Server
- Maven
- Postman

### 2️⃣ Clone Repository

```bash
git clone https://github.com/YOUR_USERNAME/employee-management-rest-api.git
```

### 3️⃣ Create Database

```sql
CREATE DATABASE employee_management;
```

### 4️⃣ Configure Database

Update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_management
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

### 5️⃣ Run Application

```bash
mvn spring-boot:run
```

Application runs at:

`http://localhost:8080`

## 🧪 Testing

The REST endpoints can be tested using Postman.

Basic unit tests can be written using JUnit 5 to verify:

- Employee creation.
- Employee retrieval.
- Employee update.
- Employee deletion.
- Handling invalid employee IDs.

## 🧠 Concepts Learned

- Core Java Programming
- Object-Oriented Programming (OOP)
- Classes, Objects and Constructors
- Encapsulation, Inheritance and Polymorphism
- Interfaces and Exception Handling
- Spring Boot Fundamentals
- REST API Development
- HTTP Methods and Status Codes
- MySQL Database Connectivity
- Basic Unit Testing with JUnit
- Git and GitHub

## 🚀 Future Enhancements

- Input validation.
- Global exception handling.
- Employee search functionality.
- Logging implementation.
- Basic AWS deployment.

## 👨‍💻 Author

**Aditya Dhande**

[![GitHub](https://img.shields.io/badge/GitHub-adiii--dhande-181717?logo=github)](https://github.com/adiii-dhande)

---

<p align="center">
  ⭐ If you find this project useful, consider giving it a star!
  <br/>
  <b>Built with Java ☕ and Spring Boot</b>
</p>
