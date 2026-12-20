# library_lending_machine
# Library Lending System

A console-based Library Lending System developed using Java. This project helps manage books, borrowers, and lending operations efficiently.

## Features

- **Add Books:** Add books with unique IDs, titles, authors, and total copies.
- **Register Borrowers:** Register new borrowers with unique IDs.
- **Display Books:** View all books and their available copies.
- **Display Borrowers:** View registered borrowers and their borrowed books.
- **Issue Books:** Issue available books to registered borrowers.
- **Return Books:** Return previously borrowed books.
- **Search Books:** Search for books using their unique ID.
- **Validation:** Prevent duplicate book IDs, duplicate borrower IDs, unavailable book lending, and invalid return operations.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- ArrayList
- Visual Studio Code

## Project Structure

```text
LibraryLendingSystem/
│
├── Book.java
├── Borrower.java
├── Library.java
├── main.java
└── README.md
```

## Java Concepts Used

- Classes and Objects
- Encapsulation
- Constructors
- Methods
- ArrayList
- Loops and Conditional Statements

## How to Run

### Prerequisites

- Java Development Kit (JDK)
- Visual Studio Code or any Java-supported IDE

### Installation

1. Clone the repository:

   ```bash
   git clone https://github.com/AkshayKolhar/library_lending_machine.git
   ```

2. Navigate to the project directory:

   ```bash
   cd library_lending_machine
   ```

3. Compile the Java files:

   ```bash
   javac Book.java Borrower.java Library.java main.java
   ```

4. Run the application:

   ```bash
   java main
   ```

## Application Menu

```text
===== LIBRARY LENDING SYSTEM =====

1. Add Book
2. Register Borrower
3. Display Books
4. Display Borrowers
5. Issue Book
6. Return Book
7. Search Book
8. Exit

Enter your choice:
```

## Future Enhancements

- MySQL database integration for permanent data storage.
- Graphical User Interface (GUI).
- Book search by title and author.
- Borrowing limits for registered borrowers.
- Due date tracking and fine calculation.
- Book lending history and reports.

## Author

**Akshay Kolhar**

GitHub: https://github.com/AkshayKolhar

---

If you find this project useful, consider giving it a star!
