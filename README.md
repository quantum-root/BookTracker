
# 📚 BookTracker

<p align="center">
  <strong>A Java-based Book Management and Tracking Application</strong>
  <br>
  An academic project developed to practice Object-Oriented Programming, database management, and software design principles.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk&logoColor=white">
  <img src="https://img.shields.io/badge/SQLite-Database-blue?style=for-the-badge&logo=sqlite&logoColor=white">
  <img src="https://img.shields.io/badge/Maven-Build%20Tool-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white">
  <img src="https://img.shields.io/badge/License-MIT-green?style=for-the-badge">
</p>

---

## 📖 About The Project

**BookTracker** is a console-based book management application developed as part of an academic school project.

The application allows users to manage their personal book collections, track reading progress, rate books, and manage book lending operations.

The project was developed with a focus on applying core Java concepts, Object-Oriented Programming (OOP), database integration, and the Strategy Design Pattern.

## ✨ Features

| Feature | Description |
|:---|:---|
| 📕 Book Management | Add, list, search, and delete books. |
| 🔍 Search | Search books by title or author. |
| ⭐ Rating System | Rate books from 1 to 5. |
| 📊 Sorting | Sort books alphabetically or by rating. |
| 📂 Categories | Organize books into predefined categories. |
| 🤝 Lending System | Track borrowed books and their borrowers. |
| 📈 Statistics | View the number of books in each category. |
| 🏆 Highest Rating | Find the highest-rated book in the collection. |
| 💾 Data Persistence | Store book information using an SQLite database. |

## 🛠️ Technologies & Tools

- **Java 17** – Core programming language.
- **SQLite** – Lightweight relational database.
- **JDBC** – Database connectivity.
- **Maven** – Dependency management and project build tool.
- **Git & GitHub** – Version control and project hosting.

## 🧠 Concepts Applied

- **Object-Oriented Programming:** Encapsulation, classes, objects, and interfaces.
- **Strategy Design Pattern:** Flexible book sorting through the `BookSorter` interface.
- **Java Collections Framework:** `ArrayList`, `List`, `Map`, and `EnumMap`.
- **Exception Handling:** Input validation and error management.
- **Database Operations:** CRUD operations using JDBC and SQLite.
- **Enums:** Structured book category management.

## 📁 Project Structure

```text
BookTracker/
├── src/
│   ├── Book.java
│   ├── BookManager.java
│   ├── BookSorter.java
│   ├── Category.java
│   ├── DatabaseManager.java
│   ├── Main.java
│   ├── RatingSorter.java
│   └── TitleSorter.java
├── pom.xml
├── README.md
└── LICENSE
```

## ⚙️ Getting Started

### Prerequisites

- Java Development Kit (JDK) 17 or later
- Apache Maven

### Installation

**1. Clone the repository**

```bash
git clone https://github.com/quantum-root/BookTracker.git
```

**2. Navigate to the project directory**

```bash
cd BookTracker
```

**3. Build and run the application**

```bash
mvn compile exec:java -Dexec.mainClass=Main
```

> The SQLite JDBC dependency is managed through Maven. The database file (`booktracker.db`) is created automatically when the application starts.

## 🖥️ Application Menu

```text
========== BOOK TRACKER ==========
 1. Add a book
 2. List books (sorted)
 3. Search by title/author
 4. Delete a book
 5. Lend a book
 6. Return a book
 7. Summary: books per category
 8. Summary: highest-rated book
 0. Exit
==================================
```

## 🎯 Project Purpose

The main purpose of this academic project was to strengthen my understanding of Java programming and apply theoretical concepts in a practical application.

Through this project, I gained experience with:

- Designing and organizing Java classes.
- Working with relational databases.
- Implementing database operations using JDBC.
- Applying interfaces and design patterns.
- Managing dependencies with Maven.
- Building a functional console-based application.

## 👨‍💻 Developer

Developed as an academic school project to improve my Java programming,
Object-Oriented Programming, and database management skills.

## 📄 License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.
