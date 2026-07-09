# Smart Task Management System - Backend

A secure and scalable backend for the **Smart Task Management System** built using **Spring Boot**. This application provides REST APIs for authentication, project management, task management, user management, notifications, comments, and dashboard statistics.

---

## 🚀 Features

- JWT Authentication
- User Registration & Login
- Role-Based Access Control
- Project Management
- Task Management
- Task Assignment
- Dashboard Statistics
- User Profile Management
- Notification System
- Comment System
- RESTful APIs
- Global Exception Handling

---

## 👥 User Roles

- **Admin**
  - Manage users
  - Manage projects
  - Manage tasks
  - View dashboard

- **Manager**
  - Create and manage projects
  - Assign tasks
  - Track progress

- **Developer**
  - View assigned tasks
  - Update task status
  - Manage profile

---

## 🛠 Tech Stack

- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- JWT Authentication
- MySQL
- Maven

---

## 📂 Project Structure

```
src
 ├── controller
 ├── service
 ├── repository
 ├── entity
 ├── dto
 ├── security
 ├── config
 ├── exception
 └── resources
```

---

## ⚙️ Getting Started

### Clone Repository

```bash
git clone https://github.com/ashwinpatel09/smart-task-backend.git
```

### Configure Database

Update your `application.properties` file with your MySQL configuration.

### Run Project

```bash
mvn spring-boot:run
```

---

## 🔐 Authentication

This project uses **JWT (JSON Web Token)** for secure authentication and authorization.

---

## 📌 Future Enhancements

- Email Notifications
- File Attachments
- Activity Logs
- Report Generation
- Docker Support

---

## 👨‍💻 Developed By

**Ashwin Patel**

Java Full Stack Developer
