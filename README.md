# 🚀 CacheFlow

CacheFlow is a secure RESTful backend application built using **Spring Boot** that demonstrates modern backend development concepts such as **authentication, authorization, Redis session management, Redis caching, Spring Security, PostgreSQL, Swagger API documentation, and role-based access control.**

---

## 📌 Features

### 👤 User Features
- User Registration
- User Login
- User Logout
- View Profile
- Update Profile
- Change Password
- Delete Own Account

### 🔐 Authentication & Security
- BCrypt Password Encryption
- Redis-Based Session Management
- Custom Session Authentication Filter
- Spring Security Integration
- Role-Based Authorization (ADMIN / USER)

### 👨‍💼 Admin Features
- View Dashboard Statistics
- View All Users
- Search User by ID
- Search User by Email
- Delete Any User

### ⚡ Redis
- Session Storage
- User Profile Caching
- Cache Eviction using `@CacheEvict`

### 📖 API Documentation
- Swagger UI
- OpenAPI Documentation

---

# 🛠 Tech Stack

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- PostgreSQL
- Redis
- Swagger / OpenAPI
- Maven

---

# 📂 Project Structure

```
src
│
├── config
│
├── controller
│   ├── UserController
│   └── AdminController
│
├── dto
│
├── entity
│
├── exception
│
├── repository
│
├── security
│
├── service
│   ├── UserService
│   ├── AdminService
│   └── SessionService
│
└── CacheFlowApplication
```

---

# 🔐 Authentication Flow

```
Client

    │

Login Request

    │

Spring Security

    │

UserService

    │

Password Verification

    │

Redis Session Created

    │

Session-Id Returned

    │

Authenticated Requests

    │

SessionAuthenticationFilter

    │

Authorized User
```

---

# ⚡ Redis Architecture

```
Client

    │

GET /users/me

    │

Redis Cache

 ┌───────────────┐
 │ Cache Hit     │
 └───────────────┘
        │
        ▼
Return Response

OR

Cache Miss
        │
        ▼
PostgreSQL
        │
        ▼
Store in Redis
        │
        ▼
Return Response
```

---

# 📌 API Endpoints

## User APIs

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/users/register` | Register User |
| POST | `/users/login` | Login User |
| POST | `/users/logout` | Logout User |
| GET | `/users/me` | View Profile |
| PUT | `/users/profile` | Update Profile |
| PUT | `/users/password` | Change Password |
| DELETE | `/users/account` | Delete Own Account |

---

## Admin APIs

| Method | Endpoint | Description |
|---------|----------|-------------|
| GET | `/admin/dashboard` | Dashboard Statistics |
| GET | `/admin/users` | Get All Users |
| GET | `/admin/users/{id}` | Get User By ID |
| GET | `/admin/users/email/{email}` | Search User By Email |
| DELETE | `/admin/users/{id}` | Delete User |

---

# 🔒 Security

- BCrypt Password Encryption
- Spring Security
- Session-Based Authentication
- Redis Session Store
- Role-Based Authorization
- Custom Authentication Filter

---

# 📖 Swagger

```
http://localhost:8080/swagger-ui/index.html
```

Swagger provides interactive API documentation for testing endpoints.

---

# 💾 Database

**PostgreSQL**

Main Table:

```
users
```

Columns

- id
- name
- email
- password
- role

---

# ⚡ Redis Usage

Redis is used for

- User Sessions
- User Profile Cache

---

# 🚀 Getting Started

## Clone Repository

```bash
git clone https://github.com/your-username/cacheflow.git
```

---

## Configure PostgreSQL

Update

```
application.properties
```

with your PostgreSQL credentials.

---

## Start Redis

```bash
redis-server
```

---

## Run Spring Boot

```bash
mvn spring-boot:run
```

---

# Future Enhancements

- JWT Authentication
- Email Verification
- Password Reset
- Docker Deployment
- Kubernetes Deployment
- Unit Testing
- Integration Testing
- CI/CD Pipeline
- Redis Cache TTL
- Login History
- Monitoring with Prometheus & Grafana

---

# 👨‍💻 Developer

**Your Name**

Backend Developer

---

# ⭐ Key Concepts Demonstrated

- Spring Boot
- Spring Security
- Redis
- PostgreSQL
- Session Management
- Caching
- REST APIs
- Swagger
- Role-Based Authorization
- Exception Handling
- Layered Architecture
- Dependency Injection

---

## 📄 License

This project is built for educational and portfolio purposes.
# CacheFlow
