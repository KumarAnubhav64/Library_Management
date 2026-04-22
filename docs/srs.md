# Software Requirements Specification (SRS)

## 1. Introduction

### 1.1 Purpose
This SRS describes the requirements for the Library Management System (LMS) built with JavaFX and SQLite. The LMS will manage books, users, borrowing/returning, and provide role-based access for admins, librarians, and students.

### 1.2 Scope
The LMS automates library operations, including book inventory, user management, borrowing/returning, and reporting. It provides a GUI for all roles and ensures secure, auditable transactions.

### 1.3 Definitions
- **LMS:** Library Management System
- **Admin:** User with full privileges
- **Librarian:** User who manages books and borrowing
- **Student:** User who borrows/returns books

---

## 2. Overall Description

### 2.1 Product Perspective
The LMS is a standalone desktop application using JavaFX for UI and SQLite for persistent storage.

### 2.2 Product Functions
- User authentication (role-based)
- Book management (CRUD)
- Borrow/return management
- User management (by admin)
- Dashboard and reporting

### 2.3 User Classes and Characteristics
- **Admin:** Manages users, books, and system settings
- **Librarian:** Manages books and borrowing/returning
- **Student:** Borrows and returns books

### 2.4 Operating Environment
- OS: Windows, Linux, macOS
- Java 17+, JavaFX 21+, SQLite

### 2.5 Design and Implementation Constraints
- JavaFX for GUI
- SQLite for DB
- Modular MVC architecture

---

## 3. System Features (Modules)

### 3.1 Authentication Module
- **Description:** Handles login/logout, password hashing, and role-based access.
- **Inputs:** Username, password
- **Outputs:** Access to system modules based on role

### 3.2 User Management Module
- **Description:** Admin can add, update, delete, and list users. Assign roles.
- **Inputs:** User details (username, password, role)
- **Outputs:** User records in DB

### 3.3 Book Management Module
- **Description:** CRUD operations for books. Track inventory.
- **Inputs:** Book details (title, author, ISBN, copies)
- **Outputs:** Book records in DB

### 3.4 Borrow/Return Module
- **Description:** Allows users to borrow and return books. Updates inventory and records transactions.
- **Inputs:** User ID, Book ID
- **Outputs:** Borrow/return records, updated inventory

### 3.5 Dashboard Module
- **Description:** Provides navigation and summary for each role. Links to other modules.
- **Inputs:** User role
- **Outputs:** Navigation UI

### 3.6 Reporting Module
- **Description:** Generates reports (e.g., borrowed books, overdue, inventory status).
- **Inputs:** Query parameters
- **Outputs:** Reports (tables, charts)

---

## 4. External Interface Requirements

### 4.1 User Interfaces
- JavaFX GUI: Login, dashboard, book management, borrow/return, user management, reports

### 4.2 Hardware Interfaces
- Standard PC/laptop

### 4.3 Software Interfaces
- Java 17+, JavaFX 21+, SQLite JDBC

---

## 5. Other Nonfunctional Requirements

### 5.1 Performance
- Should support 10+ concurrent users (single machine)

### 5.2 Security
- Passwords hashed (bcrypt)
- Role-based access

### 5.3 Reliability & Availability
- Local DB, no network required

### 5.4 Maintainability
- Modular code, clear documentation

---

## 6. Appendix
- Sample data
- Glossary
- References
