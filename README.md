# Student Management System

A console-based Student Management System developed using Java, JDBC, and MySQL.

## Project Overview

This project helps manage student records through a simple console-based application. It connects Java with a MySQL database using JDBC.

## Features

- Add Student
- View All Students
- Search Student by ID
- Update Student Details
- Delete Student
- MySQL Database Connectivity

## Technologies Used

- Java
- JDBC
- MySQL
- Eclipse IDE

## Project Structure

```text
StudentManagementSystem/
├── src/
│   ├── com.studentmanagement/
│   │   ├── Main.java
│   │   ├── Student.java
│   │   ├── StudentService.java
│   │   ├── StudentFileManager.java
│   │   ├── DBConnection.java
│   │   └── ConnectionTest.java
│   └── module-info.java
├── .classpath
├── .project
└── .gitignore
```

## Database Configuration

1. Install MySQL Server and MySQL Workbench.
2. Create a database:

```sql
CREATE DATABASE student_management;
```

3. Create the students table:

```sql
CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    age INT,
    course VARCHAR(100),
    marks DOUBLE
);
```

4. Set the `DB_PASSWORD` environment variable with your local MySQL password.
5. Add MySQL Connector/J to the project Build Path.

## How to Run

1. Clone or download this repository.
2. Import the project into Eclipse.
3. Configure MySQL database connection.
4. Run `ConnectionTest.java` to verify the connection.
5. Run `Main.java` to start the application.

## Author

Rupali Salave
