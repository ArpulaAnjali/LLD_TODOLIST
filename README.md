# LLD TODOLIST

A Java-based todo management system designed using Low-Level Design (LLD) principles.

## Project Overview

This project demonstrates object-oriented design using inheritance and task management relationships between users and tasks.

## Features

- User base class with shared profile details
- Customer role for viewing and updating personal tasks
- Admin role for creating and assigning tasks
- Task model with title, description, status, priority, and due date
- Basic console-based workflow for task assignment and tracking

## Class Design

- `User` — base class for all users
- `Customer` — extends `User` and works with assigned tasks
- `Admin` — extends `User` and manages tasks for customers
- `Task` — contains task details and status information
- `App` — entry point to demonstrate the system

## Folder Structure

```text
TODOLIST/
├── src/
│   ├── App.java
│   ├── User.java
│   ├── Customer.java
│   ├── Admin.java
│   └── Task.java
├── README.md
├── bin/
├── lib/
└── .gitignore
```

## How to Run

From the project root, run:

```bash
javac src/*.java
java -cp src App
```

Or in a single command:

```bash
javac src/*.java && java -cp src App
```

## Example Output

```text
=== ADMIN DASHBOARD ===
Tasks for Bob:
Task{taskId='T1', title='Prepare Project Plan', ...}

=== CUSTOMER TASK REPORT ===
Tasks for Bob:
Task{taskId='T1', title='Prepare Project Plan', ...}
```

## GitHub Repository

https://github.com/ArpulaAnjali/LLD_TODOLIST

## Notes

This project is intended for learning and practicing Java object-oriented design and task management patterns.

