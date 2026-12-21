🎓 Student Management System

A backend-based Student Management System developed using Java, Spring Boot, and MySQL. This application provides REST APIs to manage student information through CRUD (Create, Read, Update, Delete) operations.

🚀 Features

Student Management (CRUD Operations)

- Add Student: Create and store new student records.
- View Students: Retrieve all student records.
- View Student by ID: Fetch individual student details using their ID.
- Update Student: Modify existing student information.
- Delete Student: Remove student records from the database.

Backend Features

- RESTful API development using Spring Boot.
- Database connectivity using MySQL.
- Data persistence using Spring Data JPA and Hibernate.
- Organized layered architecture.
- HTTP methods for CRUD operations.
- JSON request and response handling.

🛠️ Technologies Used

Backend

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- REST APIs
- Maven

Database

- MySQL

Development Tools

- IntelliJ IDEA
- Postman
- MySQL Workbench
- Git & GitHub

📂 Project Structure

Student-Management-System/
│
├── src/main/java/
│   └── com/example/studentmanagement/
│       ├── controller/
│       ├── service/
│       ├── repository/
│       ├── entity/
│       ├── dto/
│       └── exception/
│
├── src/main/resources/
│   └── application.properties
│
├── pom.xml
├── .gitignore
└── README.md

Note: Update the package name and folders according to your actual project structure.

⚙️ Getting Started

Prerequisites

- Java JDK 21
- Maven
- MySQL Server
- IntelliJ IDEA
- Postman

1. Clone the Repository

git clone https://github.com/karthikavelayudham/CRUDStudent.git

2. Navigate to the Project

cd CRUDStudent

3. Configure MySQL

Create a database:

CREATE DATABASE student_management;

Configure your MySQL username, password, and database connection in "application.properties".

4. Run the Application

mvn spring-boot:run

The Spring Boot application will start on:

http://localhost:8080

🔗 API Operations

HTTP Method| Operation| Description
POST| Create Student| Add a new student
GET| Get All Students| Retrieve all students
GET| Get Student by ID| Retrieve a student by ID
PUT| Update Student| Update student details
DELETE| Delete Student| Delete a student record
PATCH | partial update |Update specific student fields

API endpoint paths depend on the controller mappings defined in the project.

🎯 Project Objective

The main objective of this project is to develop a backend application that simplifies student information management by implementing RESTful APIs and database operations using Java Spring Boot and MySQL.

📚 Learning Outcomes

- Understanding CRUD operations.
- Developing RESTful APIs using Spring Boot.
- Implementing layered architecture.
- Database connectivity using MySQL.
- Working with Spring Data JPA and Hibernate.
- Testing APIs using Postman.
- Understanding backend development concepts.

👩‍💻 Author

Karthika V

Computer Science and Engineering

⭐ Support

If you find this project useful, consider giving this repository a star!
