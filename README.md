# SecureTask – Scalable Task Management System (Backend + Frontend)

SecureTask is a full-stack web application built as part of a Backend Developer Intern assignment.  
The project demonstrates secure authentication, role-based access control, CRUD operations, and a clean integration between a Spring Boot backend and a React frontend.

The primary focus of this project is **backend design, security, and scalability**, with a supporting frontend UI for API interaction and validation.

---

## 🚀 Features Overview

### 🔐 Authentication & Authorization

- User registration with **BCrypt password hashing**
- User login with **JWT-based authentication**
- Secure token handling (stateless authentication)
- Protected routes using JWT
- Role-based access for secured APIs

### 🧾 Task Management (CRUD)

- Create new tasks
- Read all tasks / single task
- Update existing tasks
- Delete tasks
- All task APIs are **protected and require authentication**

### 🌐 Frontend (React)

- Register & Login pages with validation and error handling
- Protected Dashboard (JWT required)
- Full Task CRUD from UI
- Clean, modern UI with responsive styling
- Logout functionality

### 🛡 Security

- JWT authentication filter
- Password encryption using BCrypt
- CORS properly configured
- CSRF disabled for stateless APIs
- Authorization headers validated on every request

### 📄 API Documentation

- Swagger UI for complete API documentation
- All endpoints documented and testable via browser

---

## 🧠 Tech Stack

### Backend

- Java 17
- Spring Boot
- Spring Security
- JWT (JSON Web Tokens)
- Hibernate / JPA
- MySQL / H2 (configurable)
- Swagger (OpenAPI)

### Frontend

- React.js
- React Router
- Axios
- Inline CSS (custom styling)

---

## 🗂 Project Structure

```
SecureTask/
│
├── backend-intern-assignment/
│   └── secure-task-api/
│       ├── controller/
│       ├── security/
│       ├── service/
│       ├── repository/
│       ├── model/
│       └── SecureTaskApiApplication.java
│
├── frontend-intern-assignment/
│   ├── src/
│   │   ├── pages/ (Register, Login, Dashboard)
│   │   ├── api/
│   │   ├── utils/
│   │   └── components/
│   └── main.jsx
```

---

## 🔑 API Endpoints Summary

### Auth APIs

- `POST /auth/register` – Register new user
- `POST /auth/login` – Login and receive JWT

### Task APIs (JWT Required)

- `GET /tasks`
- `GET /tasks/{id}`
- `POST /tasks`
- `PUT /tasks/{id}`
- `DELETE /tasks/{id}`

### Health Check

- `GET /health`

---

## 📘 Swagger Documentation

Swagger UI is available at:

```
http://localhost:8080/swagger-ui/index.html
```

---

## ⚙️ Setup Instructions

### Backend Setup

```bash
cd backend-intern-assignment/secure-task-api
mvn spring-boot:run
```

Backend runs on:

```
http://localhost:8080
```

---

### Frontend Setup

```bash
cd frontend-intern-assignment
npm install
npm run dev
```

Frontend runs on:

```
http://localhost:5174
```

---

## 🔐 Authentication Flow

1. User registers via `/auth/register`
2. Password is encrypted using BCrypt
3. User logs in via `/auth/login`
4. JWT token is issued
5. Token is stored in browser localStorage
6. Axios interceptor attaches JWT to every protected request
7. Protected routes validate JWT before access

---

## 📈 Scalability Notes

- Stateless JWT authentication allows horizontal scaling
- Backend can be easily converted into microservices
- Redis can be introduced for caching and token blacklisting
- Load balancers can distribute traffic across instances
- Docker support can be added for containerized deployment

---

## 👨‍💻 Author & Credits

**Developed entirely by:**  
**Harithik Sharma**

This project was built independently as part of the **Backend Developer (Intern) – Project Assignment**.

---

## ✅ Status

✔ Backend APIs complete  
✔ Authentication & Security implemented  
✔ Frontend integrated  
✔ Swagger documentation available  
✔ Ready for submission
