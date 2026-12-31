# Library Management System

A Java-based desktop application designed to support day-to-day library operations, including book management, member management, staff records, book issuing, and book returns.

## Overview

The **Library Management System** provides a graphical interface for managing library activities. It is built with Java Swing and connects to a MySQL database through JDBC.

## Features

- **Admin login** – application login interface.
- **Dashboard** – central navigation for library operations.
- **Book management** – manage book-related records.
- **Book availability** – view available book information.
- **Member management** – manage and search member records.
- **Staff management** – view and manage staff information.
- **Issue books** – record book issue information.
- **Return books** – process book returns and fines.
- **Issue and return lists** – view recorded transactions.

> Feature availability and exact permissions depend on the current implementation and database configuration.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Java Swing | Desktop graphical user interface |
| MySQL | Relational database |
| JDBC | Java-to-MySQL connectivity |
| Apache Maven | Dependency and build management |
| NetBeans IDE | Project development environment |

## Project Structure

```text
libraryManegmentSystem/
├── pom.xml
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/library/librarymanegmentsystem/
│   │           ├── LibraryManegmentSystem.java
│   │           ├── DBConnection.java
│   │           ├── loginPage.java
│   │           ├── MainDashboard.java
│   │           ├── BookManagement.java
│   │           ├── Book_Available.java
│   │           ├── Manage_Member.java
│   │           ├── View_Members.java
│   │           ├── ManageStaff.java
│   │           ├── Staff_Details.java
│   │           ├── Issue_Book.java
│   │           ├── Issue_List.java
│   │           ├── Return_Book.java
│   │           └── Return_List.java
│   └── test/
└── README.md
```

## Requirements

- JDK 25 (the Maven configuration currently specifies Java release 25)
- Apache Maven
- MySQL Server
- NetBeans IDE or another Java IDE that supports Maven projects

## Database Configuration

The application uses MySQL through the `DBConnection` class.

Before running the application:

1. Install and start MySQL Server.
2. Create the database expected by the application (`Library24`).
3. Create the tables and columns required by the application.
4. Configure the database URL, username, and password using your own local configuration.

**Important:** Do not commit database passwords, API keys, or other secrets to GitHub. Replace hard-coded credentials with environment variables or a local configuration file that is excluded from Git.

The current project archive does not include a database export or SQL schema. Therefore, the database tables must be obtained separately or exported from the working database before another person can reproduce the complete setup.

## Run the Application

### Using NetBeans

1. Open NetBeans.
2. Select **File → Open Project**.
3. Choose the `libraryManegmentSystem` folder (the folder containing `pom.xml`).
4. Allow Maven to resolve the project dependencies.
5. Configure the MySQL connection and database tables.
6. Run `com.library.librarymanegmentsystem.LibraryManegmentSystem`.

### Using Maven

From the directory containing `pom.xml`, run:

```bash
mvn clean package
```

To launch the configured main class, you can use:

```bash
mvn exec:java
```

Make sure the database is running and the required dependencies are available before launching.

## Configuration and Security

- Keep database credentials outside the source code.
- Do not upload private database exports containing real personal information.
- Use a dedicated database user with only the permissions the application needs.
- If credentials have already been published, change them immediately.

## Current Limitations / Setup Notes

- A database schema or SQL setup script is not included in the supplied project archive.
- The Maven configuration contains a locally stored `AbsoluteLayout` dependency. A fresh clone may need that dependency made available or replaced with a properly resolvable dependency.
- The project currently specifies Java 25 in `pom.xml`.

## Future Improvements

- Add a documented database schema and sample data.
- Move database settings to environment-based configuration.
- Add automated tests and input validation.
- Improve error handling and application documentation.
- Add screenshots and a short demonstration video.

## Author

**[A.M.P.D.Maduranga]**

## License

No license has been specified yet. Add a license if you want to define how others may use, modify, and distribute this project.

## 📸 Application Screenshots

### Login Page
![Login Page](Screenshots/login.phg.png)

### Dashboard
![Dashboard](Screenshots/Dashboard.png.png)

### Book Management
![Book Management](Screenshots/books.png.png)

### Member Management
![Member Management](Screenshots/members.png.png)

### Issue Book
![Issue Book](Screenshots/issue-book.png.png)

### Return Book
![Return Book](Screenshots/return-book.png.png)
