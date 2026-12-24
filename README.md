# Student Management System

A Java-based Student Management System that uses SQLite as its database to store and manage student information.

## Features

- Add new student records.
- View student details.
- Manage student information.
- Store student data using an SQLite database.
- Connect Java application with SQLite using JDBC.

## Technologies Used

- **Programming Language:** Java
- **Database:** SQLite
- **Database Connectivity:** JDBC
- **IDE:** VS Code
- **Version Control:** Git and GitHub

## Project Structure

```text
StudentApp/
│
├── DBConnection.java
├── Main.java
├── Student.java
├── StudentDAO.java
├── manifest.txt
├── sqlite-jdbc-3.36.0.3.jar
└── README.md
```

## Prerequisites

- Java JDK installed.
- SQLite JDBC driver.
- VS Code or any Java-supported IDE.

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/abhiramss12/StudentApp.git
```

2. Navigate to the project directory:

```bash
cd StudentApp
```

3. Compile the Java files:

```bash
javac -cp ".;sqlite-jdbc-3.36.0.3.jar" *.java
```

4. Run the application:

```bash
java -cp ".;sqlite-jdbc-3.36.0.3.jar" Main
```

## Database

This project uses SQLite for database management and JDBC for connecting the Java application to the database.

## Author

**Abhiram S S**

GitHub: https://github.com/abhiramss12

## License

This project is created for educational purposes.
