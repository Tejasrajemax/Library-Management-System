# 📚 Library Management System

A console-based **Library Management System** developed using **Core Java**. The project manages students, librarians, books, book issuing and returning, fine calculation, and transaction records using **Object-Oriented Programming, Java Collections, and File Handling**.

## 🚀 Features

* 👨‍🎓 Student Management
* 👨‍💼 Librarian Management
* 📚 Book Management
* 🔐 Librarian Authentication
* 📖 Issue Books
* 🔄 Return Books
* 📅 Track Issue and Return Dates
* 💰 Fine Calculation
* 💵 Track Fine Amount Collected
* 📊 Maintain Transaction Records
* 📁 Store application data using File Handling
* 🔍 Search and manage library records
* 📈 Update available and issued book counts

## 🛠️ Technologies Used

* **Java**
* **Core Java**
* **Object-Oriented Programming (OOP)**
* **Java Collections**
* **File Handling**
* **Exception Handling**
* **Java Date & Time API**
* **Git & GitHub**

## 🧠 Java Concepts Implemented

This project demonstrates practical use of:

* Classes and Objects
* Encapsulation
* Inheritance
* Constructors
* Methods
* Interfaces
* ArrayList
* HashMap
* Iterator
* Exception Handling
* File I/O
* `LocalDate`
* `ChronoUnit`
* Collections Framework

## 📂 Project Structure

```text
Library-Management-System/
│
├── Main.java
│
├── model/
│   ├── Book.java
│   ├── Student.java
│   ├── Librarian.java
│   └── FTransaction.java
│
├── LibServices/
│   └── Library.java
│
├── Student Details/
├── Books Details/
├── Librarian Details/
└── Fine Amount List/
```

> The application generates and updates library records through file handling during execution.

## 📖 Main Functionalities

### 1. Student Management

The system stores student information and keeps track of their library activity, including the number of books currently issued.

### 2. Book Management

The system maintains book information such as:

* Book ID
* Book title
* Author
* Total books
* Available books

The available book count is updated whenever a book is issued or returned.

### 3. Book Issue

When a student issues a book:

1. Student information is verified.
2. Book availability is checked.
3. The student's issued-book count is updated.
4. Available book count is decreased.
5. The issue transaction is recorded.

### 4. Book Return

When a book is returned:

1. The student's issued-book record is checked.
2. The issue date is retrieved.
3. The number of issued days is calculated.
4. Any applicable fine is calculated.
5. The student's book count is updated.
6. The book's available quantity is increased.
7. The return transaction is recorded.

### 5. Fine Management

The system calculates fines based on the number of days a book remains issued beyond the allowed period.

The collected fine amount is also maintained through the application's file-based records.

### 6. Transaction Management

Book issue and return operations are recorded as transactions so that library activity can be tracked.

## ▶️ How to Run

### Prerequisites

Install:

* **JDK 8 or higher**
* Git (optional, if cloning from GitHub)

Check Java installation:

```bash
java -version
```

Check Java compiler:

```bash
javac -version
```

### Clone the Repository

```bash
git clone https://github.com/Tejasrajemax/Library-Management-System.git
```

Move into the project directory:

```bash
cd Library-Management-System
```

### Compile the Project

```bash
javac Main.java model/*.java LibServices/*.java
```

### Run the Application

```bash
java Main
```

## 💾 Data Storage

This project currently uses **text files for data persistence** instead of a relational database.

Application records are stored and updated through Java File Handling.

This approach was used to practice:

* File creation
* Reading files
* Writing files
* Updating records
* Appending data
* Managing structured text-based records

## 🔮 Future Improvements

Possible improvements include:

* Replace text-file storage with **MySQL/PostgreSQL**
* Build a GUI using **JavaFX or Swing**
* Add role-based authentication
* Add password hashing
* Add advanced book search and filtering
* Add database-backed transaction history
* Add REST API integration
* Add automated testing using JUnit
* Improve exception and input validation
* Add a web-based frontend

## 🎯 Learning Objectives

The main objective of this project was to apply Core Java concepts to a real-world problem.

Through this project, the following practical skills were developed:

* Object-Oriented Programming
* Data Structures and Collections
* File Handling
* Application Logic
* Date and Time Operations
* Exception Handling
* CRUD-style operations
* Git and GitHub
* Real-world problem solving

## 👨‍💻 Author

**Tejas Raj**

B.Tech Computer Science & Engineering Student

### GitHub

https://github.com/Tejasrajemax

---

⭐ If you find this project useful, consider giving it a star.
