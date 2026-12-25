# Employee Management System

A Spring Boot REST API for employee management with JWT authentication, role-based authorization, JPA/MySQL persistence, pagination, validation, Swagger/OpenAPI documentation, and soft deletion.

## Features

- Employee create, read, update, and soft delete operations
- Search by employee name and department
- Filter by employee status
- Pagination and sorting
- JWT-based authentication
- `USER` and `ADMIN` roles
- DTO-based request and response models
- Global exception handling
- JUnit and Mockito tests
- Swagger UI API documentation

## Technology Stack

- Java 17
- Spring Boot 4.2.1
- Spring Data JPA
- Spring Security 7
- JWT (JJWT 0.12.6)
- MySQL 8
- Hibernate 7
- Lombok
- Springdoc OpenAPI
- Maven

## Default Users

The application creates these users when the database is available:

| Username | Password | Role |
|---|---|---|
| `admin` | `admin123` | `ADMIN` |
| `employee` | `employee123` | `USER` |

## Quick Start

See [SETUP_GUIDE.md](SETUP_GUIDE.md) for complete setup instructions.

```powershell
# Windows
.\mvnw.cmd spring-boot:run
```

Open:

- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

## API Overview

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/login` | Public |
| POST | `/api/employees` | ADMIN |
| GET | `/api/employees` | USER, ADMIN |
| GET | `/api/employees/{id}` | USER, ADMIN |
| PUT | `/api/employees/{id}` | ADMIN |
| DELETE | `/api/employees/{id}` | ADMIN |
| GET | `/api/employees/search?name=...` | USER, ADMIN |
| GET | `/api/employees/department/{department}` | USER, ADMIN |
| GET | `/api/employees/status/{status}` | USER, ADMIN |

Example pagination:

```text
GET /api/employees?page=0&size=10&sort=employeeName,asc
```

## Login Example

```json
{
  "username": "admin",
  "password": "admin123"
}
```

Copy the returned `token` and use:

```text
Authorization: Bearer <token>
```

## Tests

```powershell
.\mvnw.cmd test
```
