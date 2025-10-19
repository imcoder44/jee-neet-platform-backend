# JEE/NEET Competitive Learning Platform - Backend

This repository contains the backend source code for a gamified, competitive learning platform designed for students preparing for the JEE (Joint Entrance Examination) and NEET (National Eligibility cum Entrance Test) in India.

The application is built with a modern Java technology stack and provides a robust, secure, and scalable foundation for a LeetCode-style educational experience. It features a complete authentication system, a hierarchical content management API, and a core gameplay loop for submitting answers and tracking scores.

## Core Features Implemented (v1.0)

*   **User Authentication & Security:**
    *   Secure user registration with BCrypt password hashing.
    *   Stateless, JWT (JSON Web Token) based authentication for all protected endpoints.
    *   Graceful error handling for duplicate registrations and invalid login credentials.
*   **Role-Based Authorization:**
    *   Clear distinction between `USER` and `ADMIN` roles.
    *   Content creation APIs (for subjects, chapters, questions) are protected and accessible only by `ADMIN`s.
*   **Content Management System:**
    *   RESTful APIs to create and manage a three-level content hierarchy: **Subjects -> Chapters -> Questions**.
    *   Support for multiple question types (`MCQ`, `THEORY`, `NUMERICAL`) and difficulty levels (`EASY`, `MEDIUM`, `HARD`).
    *   Support for creating MCQ options with a designated correct answer.
*   **Interactive Gameplay Loop:**
    *   A dedicated endpoint (`/api/questions/{id}/submit`) for users to submit answers.
    *   A validation service that checks the submitted answer against the correct one based on the question type.
    *   A scoring system that awards points based on question difficulty.
*   **Gamification & Competition:**
    *   A persistent scoring system that tracks each user's total score.
    *   A public leaderboard API (`/api/leaderboard`) that displays users sorted by their scores in real-time.

## Tech Stack

*   **Language:** Java 21
*   **Framework:** Spring Boot 3.2+
*   **Security:** Spring Security 6
*   **Database:** MySQL
*   **Data Access:** Spring Data JPA (Hibernate)
*   **Authentication:** JSON Web Tokens (JWT)
*   **Build Tool:** Maven

## Getting Started

### Prerequisites

*   Java JDK 21 or later
*   Apache Maven
*   MySQL Server (or a Docker container with a MySQL image)
*   An IDE like IntelliJ IDEA
*   An API client like Postman or the IntelliJ HTTP Client

### 1. Database Setup

1.  Open your MySQL client (e.g., MySQL Workbench).
2.  Create a new database schema for the project.
    ```sql
    CREATE DATABASE jee_neet_platform_db;
    ```

### 2. Configure the Application

1.  Clone the repository:
    ```bash
    git clone https://github.com/<YourUsername>/jee-neet-platform-backend.git
    cd jee-neet-platform-backend
    ```
2.  Navigate to `src/main/resources/` and open the `application.properties` file.
3.  Update the database connection details to match your local MySQL setup.
    ```properties
    # Database Connection URL
    spring.datasource.url=jdbc:mysql://localhost:3306/jee_neet_platform_db

    # Database Credentials
    spring.datasource.username=your_mysql_username
    spring.datasource.password=your_mysql_password
    ```
4.  (Optional) You can also configure the JWT secret and expiration time in this file.
    ```properties
    jwt.secret=aVeryLongAndSecureSecretKeyForYourApplication
    jwt.expiration=86400000 # 24 hours
    ```

### 3. Run the Application

1.  Open the project in your IDE.
2.  Build the project using Maven to download all dependencies.
3.  Run the main application class `JeeNeetPlatformApplication.java`.
4.  The server will start on `http://localhost:8080`. Spring Boot with `ddl-auto=update` will automatically create all the necessary tables in your database on the first run.

## API Endpoints Overview

A Postman collection or `.http` file with all requests would be ideal here.

### Authentication (`/api/auth`)

*   `POST /register`: Register a new user. Default role is `USER`.
*   `POST /login`: Log in to receive a JWT access token.

### Content Management (Admin Only)

*   `POST /api/subjects`: Create a new subject (e.g., "Physics").
*   `POST /api/subjects/{subjectId}/chapters`: Create a new chapter for a subject.
*   `POST /api/subjects/{subjectId}/chapters/{chapterId}/questions`: Create a new question (MCQ, Theory, etc.) for a chapter.

### Gameplay (User Authenticated)

*   `GET /api/subjects`: Get a list of all subjects.
*   `POST /api/questions/{questionId}/submit`: Submit an answer to a question.

### Public

*   `GET /api/leaderboard`: Get a list of all users sorted by score.

---

*This project was built as a guided, step-by-step development exercise. It demonstrates best practices in modern backend development with Spring Boot.*```
