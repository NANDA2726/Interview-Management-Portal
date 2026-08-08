# Interview Management Portal

A full-stack Interview Management Portal built using **Spring Boot, React, MySQL, and JWT authentication**.

The application enables HR teams to manage candidates, interviewers, and interview schedules through a centralized portal.

Its key feature is a **load-balanced interviewer assignment system** that automatically selects an eligible interviewer based on required skill, availability, scheduling conflicts, and current interview workload.

---

## Features

- JWT-based authentication
- Protected frontend routes
- Candidate management
- Interviewer management
- Interview scheduling
- Automatic interviewer assignment
- Skill-based interviewer filtering
- Interviewer availability checking
- Time-slot conflict prevention
- Load-balanced interviewer selection
- Maximum interviewer workload support
- Interviewer workload updates after assignment
- Interview schedule overview
- Dashboard with live application data
- Assignment summary explaining the selected interviewer
- Frontend and backend validation for interview scheduling

---

## Load-Balanced Interviewer Assignment

Instead of requiring HR to manually select an interviewer for every interview, the backend automatically determines a suitable interviewer.

When an interview is scheduled, the system:

1. Finds interviewers matching the required skill.
2. Filters out unavailable interviewers.
3. Excludes interviewers who have reached their maximum interview load.
4. Checks for overlapping interviews during the requested time slot.
5. Compares the current interview load of the remaining eligible interviewers.
6. Selects the interviewer with the lowest current load.
7. Uses last assignment time and employee ID as tie-breakers.
8. Saves the interview.
9. Updates the selected interviewer's workload.
10. Returns an assignment summary to the frontend.

The assignment logic is implemented separately in `InterviewAssignmentService` and `InterviewAssignmentServiceImpl`, keeping business logic outside the controller layer.

---

## Tech Stack

### Backend

- Java
- Spring Boot
- Spring Web MVC
- Spring Security
- Spring Data JPA
- Hibernate
- JWT
- Maven

### Frontend

- React
- JavaScript
- React Router
- Axios
- CSS
- Vite

### Database

- MySQL

### Development Tools

- IntelliJ IDEA
- Visual Studio Code
- MySQL Workbench
- Git
- GitHub

---

## Application Architecture

```text
React Frontend
      |
      | REST API
      | Authorization: Bearer <JWT>
      v
Spring Boot Controllers
      |
      v
Service Layer
      |
      |-- CRUD Business Logic
      |-- Load-Balanced Assignment Logic
      |
      v
Spring Data JPA Repositories
      |
      v
Hibernate / JPA
      |
      v
MySQL Database
```

The backend follows a layered architecture:

- **Controller Layer** handles HTTP requests and responses.
- **Service Layer** contains business logic.
- **Repository Layer** handles persistence through Spring Data JPA.
- **DTO Layer** separates request/response data from persistence entities.
- **Config Layer** manages Spring Security, CORS, and JWT authentication.

---

## Backend Project Structure

```text
src/main/java/com/nanda/interviewportal
|
|-- InterviewPortalApplication.java
|
|-- config/
|   |-- JwtAuthenticationFilter.java
|   `-- SecurityConfig.java
|
|-- controller/
|   |-- AuthController.java
|   |-- CandidateController.java
|   |-- InterviewController.java
|   `-- InterviewerController.java
|
|-- dto/
|   |-- CandidateRequest.java
|   |-- InterviewerRequest.java
|   |-- LoginRequest.java
|   |-- RegisterRequest.java
|   |-- ScheduleInterviewRequest.java
|   `-- ScheduleInterviewResponse.java
|
|-- entity/
|   |-- Admin.java
|   |-- AuthUser.java
|   |-- Candidate.java
|   |-- Employee.java
|   |-- HR.java
|   |-- Interview.java
|   |-- Interviewer.java
|   |-- InterviewStatus.java
|   `-- User.java
|
|-- repository/
|   |-- AuthUserRepository.java
|   |-- CandidateRepository.java
|   |-- InterviewerRepository.java
|   `-- InterviewRepository.java
|
`-- service/
    |-- CandidateService.java
    |-- InterviewAssignmentService.java
    |-- InterviewerService.java
    |-- InterviewService.java
    |-- JwtService.java
    |
    `-- impl/
        `-- InterviewAssignmentServiceImpl.java
```

---

## Frontend Project Structure

```text
frontend/src
|
|-- App.jsx
|-- index.css
|-- main.jsx
|
|-- components/
|   |-- ProtectedRoute.jsx
|   `-- Sidebar.jsx
|
|-- pages/
|   |-- Candidates.jsx
|   |-- Dashboard.jsx
|   |-- Interviewers.jsx
|   |-- Interviews.jsx
|   |-- Login.jsx
|   `-- ScheduleInterview.jsx
|
|-- services/
|   `-- api.js
|
`-- styles/
    |-- candidates.css
    |-- dashboard.css
    |-- interviewers.css
    |-- interviews.css
    |-- login.css
    `-- schedule.css
```

---

## Core Workflow

```text
HR Login
   ↓
Dashboard
   ↓
Manage Candidates
   ↓
Manage Interviewers
   ↓
Schedule Interview
   ↓
Required Skill Check
   ↓
Find Eligible Interviewers
   ↓
Check Availability
   ↓
Check Maximum Load
   ↓
Check Time-Slot Conflicts
   ↓
Compare Current Interview Load
   ↓
Auto-Assign Interviewer
   ↓
Save Interview
   ↓
Update Interviewer Load
   ↓
Display Assignment Summary
```

---

## Authentication

The application uses **JWT-based stateless authentication**.

### Registration

```http
POST /api/auth/register
```

### Login

```http
POST /api/auth/login
```

After successful login, the backend returns a JWT.

Protected API requests send the token using:

```text
Authorization: Bearer <JWT_TOKEN>
```

The frontend stores the token locally and Axios automatically attaches it to protected API requests.

Passwords are hashed using BCrypt before being stored in the database.

---

## REST API Endpoints

### Candidates

```text
POST   /api/candidates
GET    /api/candidates
GET    /api/candidates/{id}
PUT    /api/candidates/{id}
DELETE /api/candidates/{id}
```

### Interviewers

```text
POST   /api/interviewers
GET    /api/interviewers
GET    /api/interviewers/{id}
PUT    /api/interviewers/{id}
DELETE /api/interviewers/{id}
```

### Interviews

```text
POST /api/interviews
GET  /api/interviews
GET  /api/interviews/{id}
```

---

## Database

The project uses MySQL.

Create the database before starting the backend:

```sql
CREATE DATABASE interview_portal;
```

The backend connects to:

```text
jdbc:mysql://localhost:3306/interview_portal
```

Hibernate automatically manages the schema based on the JPA entity definitions.

---

## Environment Variables

Sensitive configuration is not stored directly in source code.

Configure the following environment variables before starting the backend:

```text
DB_PASSWORD=<your MySQL password>
JWT_SECRET=<your JWT secret>
```

`application.properties` references these values using environment variable placeholders.

---

## Running the Backend

From the project root on Windows:

```bash
mvnw.cmd spring-boot:run
```

The backend runs on:

```text
http://localhost:8080
```

---

## Running the Frontend

Open another terminal:

```bash
cd frontend
npm install
npm run dev
```

The frontend runs on:

```text
http://localhost:5173
```

---

## Validation and Testing

The application has been manually tested for:

- Successful login
- Invalid login attempts
- JWT-protected API access
- Protected React routes
- Candidate creation and persistence
- Interviewer creation and persistence
- Skill-based interviewer filtering
- Automatic load-balanced assignment
- Interviewer workload updates
- Time-slot conflict prevention
- Interview persistence
- Invalid start/end time validation
- Frontend-to-backend integration
- MySQL persistence after browser refresh

### Time Conflict Validation

If an interviewer already has an interview during the requested time slot, that interviewer is excluded from the eligible pool and another suitable interviewer is selected.

### Invalid Time Validation

The system rejects an interview when the end time is not later than the start time.

Example:

```text
Start Time: 15:00
End Time:   12:00

Result:
End time must be after start time.
```

Validation is performed both on the frontend for user experience and on the backend for data integrity.

---

## Current Scope

The current version focuses on the main HR scheduling workflow:

- Authentication
- Candidate management
- Interviewer management
- Interview scheduling
- Automatic interviewer assignment
- Interview overview

---

## Future Enhancements

- Multiple skills per interviewer
- Full role-based authorization for Admin, HR, Interviewer, and Candidate
- Interview feedback and evaluation workflow
- Manual interviewer override
- Email notifications
- Calendar-based scheduling
- Reporting and analytics
- Automated unit and integration tests
- Cloud deployment

---

## Author

**Nanda K**
