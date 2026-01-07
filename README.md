# Examination Management System

A console-based Java application for managing students, exams, and exam registrations using MySQL database.

## Features

- **Student Management**
  - Add new students
  - View all students
  
- **Exam Management**
  - Create new exams with subject and date
  - View all scheduled exams
  
- **Registration Management**
  - Register students for exams
  - View all exam registrations

## Prerequisites

- Java Development Kit (JDK) 8 or higher
- MySQL Server (5.7 or higher)
- MySQL Connector/J (included in `lib/` directory)

## Database Setup

1. Install and start MySQL Server

2. Create the database:
```sql
CREATE DATABASE exam_db;
USE exam_db;
```

3. Create the required tables:
```sql
CREATE TABLE student (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE exam (
    id INT PRIMARY KEY AUTO_INCREMENT,
    subject VARCHAR(100) NOT NULL,
    exam_date DATE NOT NULL
);

CREATE TABLE registration (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT,
    exam_id INT,
    FOREIGN KEY (student_id) REFERENCES student(id),
    FOREIGN KEY (exam_id) REFERENCES exam(id)
);
```

4. Update database credentials in `src/DBConnection.java`:
```java
private static final String URL = "jdbc:mysql://localhost:3306/exam_db";
private static final String USER = "your_username";
private static final String PASSWORD = "your_password";
```

## Project Structure

```
ExaminationSystem/
├── lib/
│   └── mysql-connector-j-9.5.0.jar
├── src/
│   ├── DBConnection.java      # Database connection utility
│   ├── ExamDAO.java           # Exam data access operations
│   ├── Main.java              # Application entry point
│   ├── RegistrationDAO.java   # Registration data access operations
│   └── StudentDAO.java        # Student data access operations
└── README.md
```

## Compilation

Navigate to the project directory and compile the Java files:

```bash
javac -cp "lib/mysql-connector-j-9.5.0.jar" -d . src/*.java
```

## Running the Application

```bash
java -cp ".;lib/mysql-connector-j-9.5.0.jar" Main
```

**Note for Linux/Mac users:** Use `:` instead of `;` as the classpath separator:
```bash
java -cp ".:lib/mysql-connector-j-9.5.0.jar" Main
```

## Usage

Once the application starts, you'll see a menu with the following options:

1. **Add Student** - Enter student name and email
2. **View Students** - Display all registered students
3. **Add Exam** - Create a new exam with subject and date (format: yyyy-mm-dd)
4. **View Exams** - Display all scheduled exams
5. **Register Student for Exam** - Link a student to an exam using their IDs
6. **View Registrations** - Display all exam registrations
7. **Exit** - Close the application

## Example Workflow

1. Add students to the system
2. Create exams with subjects and dates
3. Register students for specific exams
4. View registrations to see which students are enrolled in which exams

## Technologies Used

- **Java** - Core programming language
- **JDBC** - Database connectivity
- **MySQL** - Relational database management
- **MySQL Connector/J 9.5.0** - JDBC driver for MySQL

## Author

Created on January 7, 2026

## License

This project is open source and available for educational purposes.
