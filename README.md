# Student Record Manager

A small console-based application for maintaining student information. It supports the basic operations needed to manage a set of student records and stores the records locally between runs.

## Features

- Add a student with an ID, name, course and email address
- Display all saved student records
- Search for a student using their ID
- Update a student's details
- Delete a student record
- Save records to a local CSV file
- Validate menu input and prevent duplicate student IDs

## Built with

- Java 8 or later
- ArrayList and object-oriented programming
- Java file I/O
- Exception handling

## Project layout

```text
student-management-system/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── studentapp/
│                   ├── Student.java
│                   └── StudentManagementSystem.java
├── .gitignore
└── README.md
```

## Run the application

Make sure a JDK is installed. From the project root, compile the source files:

```bash
javac -d out src/main/java/com/studentapp/*.java
```

Run the application:

```bash
java -cp out com.studentapp.StudentManagementSystem
```

The program creates `students.csv` in the directory where it is launched. Keep that file if you want to retain your records.

## How it works

The application loads existing records from the CSV file into an `ArrayList` when it starts. The menu lets the user add, view, search, update or delete records. Changes are written back to the CSV file so they are available the next time the application runs.

## Possible improvements

- Connect the application to MySQL using JDBC
- Add a graphical interface with Java Swing
- Add stronger email validation and CSV escaping
- Add unit tests

## Author

Add your name and any project-specific changes here before publishing.
