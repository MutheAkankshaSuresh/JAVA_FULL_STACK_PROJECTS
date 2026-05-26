# Railway Management System

Railway Management System is a console-based Java application used to manage train and passenger records. It supports CRUD operations for trains and passengers, stores data in a MySQL database using JDBC, and includes a multithreaded ticket booking simulation with synchronization.

## Technologies Used

- Java
- JDBC
- MySQL
- SQL
- OOP concepts
- Exception handling
- Multithreading
- DAO design pattern

## Features

- Add, view, update, and delete train records
- Add, view, update, and delete passenger records
- Search train and passenger details by ID
- Store records permanently in MySQL
- Book tickets using Java threads
- Use synchronization to avoid incorrect seat booking during concurrent booking
- Handle invalid train and passenger IDs using custom exceptions

## Project Structure

```text
src/
  dao/         Database operation classes
  exception/   Custom exception class
  main/        Main menu-driven application
  model/       Train and Passenger model classes
  thread/      Ticket booking thread classes
  util/        JDBC database connection class
```

## Database Setup

Create a MySQL database named `railwaydb`, then run the SQL script in `database/schema.sql`.

Update the username and password in `src/util/DBConnection.java` according to your local MySQL configuration.

## Resume Summary

Developed a console-based Railway Management System using Java, JDBC, and MySQL. Implemented CRUD operations for train and passenger management using the DAO design pattern. Added custom exception handling for invalid records and implemented a synchronized multithreaded ticket booking feature to manage concurrent booking requests.

