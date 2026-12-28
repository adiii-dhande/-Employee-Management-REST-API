# 🚀 Employee Management System

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-orange?logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/MySQL-Database-4479A1?logo=mysql&logoColor=white" />
  <img src="https://img.shields.io/badge/Spring_Boot-Basic-6DB33F?logo=springboot&logoColor=white" />
  <img src="https://img.shields.io/badge/JDBC-Database_Access-blue" />
  <img src="https://img.shields.io/badge/JUnit-5-25A162?logo=junit5&logoColor=white" />
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven&logoColor=white" />
</p>

<p align="center">A beginner-friendly Java backend project for managing employee records through basic REST APIs.</p>

## 📌 About
Employee Management System is a small backend application built to practise Core Java, object-oriented programming, JDBC, SQL and basic REST API development. It supports creating, viewing, updating and deleting employee records stored in MySQL.

Spring Boot is used only to expose CRUD operations as REST endpoints. Database access uses JDBC through Spring's `JdbcTemplate`; this project does not use Spring Data JPA or advanced Spring features.

## ✨ Features
- Add an employee
- View all employees
- Find an employee by ID
- Update employee details
- Delete an employee
- Validate required employee fields
- Return common HTTP error status codes
- Unit tests for service logic

## 🧰 Tech Stack
| Area | Technology |
|---|---|
| Language | Java 17 |
| Core concepts | OOP, classes, objects, encapsulation, interfaces, exception handling |
| API | Basic REST, HTTP methods, JSON |
| Framework | Basic Spring Boot, Spring Web |
| Database access | JDBC, JdbcTemplate |
| Database | MySQL |
| Testing | JUnit 5, Mockito, Postman |
| Build | Maven |
| Version control | Git, GitHub |

## 🏗️ Application Flow
```mermaid
flowchart TD
    A[Postman / API Client] --> B[EmployeeController]
    B --> C[EmployeeService]
    C --> D[EmployeeRepository]
    D --> E[JDBC / JdbcTemplate]
    E --> F[(MySQL)]
```

- **Controller:** receives HTTP requests and returns API responses.
- **Service:** contains simple validation and application logic.
- **Repository:** defines employee data operations.
- **JDBC repository:** runs SQL statements using `JdbcTemplate`.
- **Model:** represents an employee using Java fields, constructors and methods.

## 📂 Project Structure
```text
employee-management-system/
├── database/employee_management.sql
├── src/
│   ├── main/java/com/aditya/employeemanagement/
│   │   ├── controller/
│   │   ├── model/
│   │   ├── repository/
│   │   ├── service/
│   │   └── EmployeeManagementApplication.java
│   ├── main/resources/
│   │   ├── application.properties
│   │   └── schema.sql
│   └── test/java/com/aditya/employeemanagement/service/
├── pom.xml
└── README.md
```

## 🔗 REST API Endpoints
Base URL: `http://localhost:8080`

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/employees` | Create an employee |
| `GET` | `/employees` | Get all employees |
| `GET` | `/employees/{id}` | Get one employee |
| `PUT` | `/employees/{id}` | Update an employee |
| `DELETE` | `/employees/{id}` | Delete an employee |

### Example: Create Employee
`POST /employees`

```json
{
  "name": "Rahul Sharma",
  "email": "rahul@example.com",
  "department": "IT",
  "salary": 35000
}
```

Example response:
```json
{
  "id": 1,
  "name": "Rahul Sharma",
  "email": "rahul@example.com",
  "department": "IT",
  "salary": 35000.0
}
```

Successful create returns `201 Created`; reads and updates return `200 OK`; successful delete returns `204 No Content`. Invalid input returns `400 Bad Request`, and missing employees return `404 Not Found`.

## ⚙️ Run Locally

### Prerequisites
- JDK 17
- MySQL Server
- Maven 3.6+
- IntelliJ IDEA or Eclipse
- Postman (optional)

### 1. Clone the repository
```bash
git clone https://github.com/adiii-dhande/-Employee-Management-REST-API.git
cd -Employee-Management-REST-API
```

### 2. Create the database
Run `database/employee_management.sql` in MySQL Workbench. It creates the database and table and inserts two sample employees.

### 3. Configure database credentials
Open `src/main/resources/application.properties` and set your local MySQL username and password. The defaults are `root` / `root`; replace them if your local credentials differ.

You can alternatively set environment variables `DB_URL`, `DB_USERNAME` and `DB_PASSWORD`. Do not commit real passwords to GitHub.

### 4. Start the application
```bash
mvn spring-boot:run
```
The API starts at `http://localhost:8080`.

### 5. Test the endpoints
Use Postman to send the requests listed above. Create an employee first, then try GET, PUT and DELETE.

## 🧪 Run Unit Tests
```bash
mvn test
```
The tests cover valid employee creation, blank-name validation, employee lookup and missing employee handling.

## 📚 Concepts Practised
- Java classes, objects, constructors and methods
- Encapsulation and interfaces
- Exception handling
- SQL queries and relational database basics
- JDBC database operations
- Basic Spring Boot setup and REST controllers
- HTTP methods and status codes
- JUnit and Mockito
- Maven and Git

## 🔭 Possible Improvements
- Add stricter email validation
- Search employees by department
- Add pagination
- Add logging
- Deploy the application to AWS

## 👨‍💻 Author
**Aditya Dhande** · [GitHub Profile](https://github.com/adiii-dhande)

<p align="center">Built to practise Java backend development ☕</p>
