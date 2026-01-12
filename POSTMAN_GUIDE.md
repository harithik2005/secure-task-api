# Postman API Testing Guide

## Authentication
### Register
POST /auth/register
{
  "email": "user@example.com",
  "password": "password123"
}

### Login
POST /auth/login
Response returns JWT token.

## Tasks (Protected)
Add header:
Authorization: Bearer <JWT_TOKEN>

- GET /tasks
- POST /tasks
- PUT /tasks/{id}
- DELETE /tasks/{id}

---
Import endpoints manually or generate a collection from Swagger.
