# Employee Management System Setup Guide

## 1. Requirements

Install the following:

- Java JDK 17 or newer
- Apache Maven or use the included Maven Wrapper
- MySQL 8
- VS Code or another Java IDE
- Postman, Swagger UI, or the VS Code REST client

## 2. Create the Database

Open MySQL Workbench or a MySQL client and run:

```sql
CREATE DATABASE IF NOT EXISTS ems;
```

Create or identify a MySQL user that can access the database.

## 3. Configure the Application

Set database credentials in `src/main/resources/application.properties` or provide environment variables.

The project supports these properties:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ems
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

jwt.secret=${JWT_SECRET}
jwt.expiration-millis=3600000
```

For a safe local setup on Windows PowerShell:

```powershell
$env:DB_PASSWORD="your_mysql_password"
$env:JWT_SECRET="replace-with-a-long-random-secret-key"
```

Then run Maven in the same terminal.

## 4. Build and Run

Open a terminal in the project directory.

### Windows

```powershell
.\mvnw.cmd clean test
.\mvnw.cmd spring-boot:run
```

### Linux/macOS or Git Bash

```bash
./mvnw clean test
./mvnw spring-boot:run
```

The application starts at:

```text
http://localhost:8080
```

## 5. Login

Send a `POST` request to:

```text
http://localhost:8080/api/auth/login
```

Request body:

```json
{
  "username": "admin",
  "password": "admin123"
}
```

Copy the `token` from the response. In Swagger or Postman, provide it as:

```text
Authorization: Bearer <token>
```

## 6. Open Swagger

```text
http://localhost:8080/swagger-ui/index.html
```

Click **Authorize**, enter the JWT with `Bearer ` before the token, and test secured endpoints.

## 7. Employee JSON Example

```json
{
  "employeeName": "John Doe",
  "emailAddress": "john.doe@example.com",
  "mobileNumber": "9876543210",
  "department": "IT",
  "designation": "Developer",
  "salary": 50000,
  "joiningDate": "2026-01-10",
  "employeeStatus": "ACTIVE"
}
```

## 8. Main Endpoints

```text
POST   /api/auth/login
POST   /api/employees
GET    /api/employees
GET    /api/employees/{id}
PUT    /api/employees/{id}
DELETE /api/employees/{id}
GET    /api/employees/search?name=John
GET    /api/employees/department/IT
GET    /api/employees/status/ACTIVE
GET    /api/employees?page=0&size=10&sort=employeeName,asc
```

## 9. Postman Import

A Postman collection is not required because Swagger is available. To test manually:

1. Create an environment variable named `baseUrl` with `http://localhost:8080`.
2. Create an environment variable named `token`.
3. Call `/api/auth/login`.
4. Copy the returned token into `token`.
5. Set the Authorization type to **Bearer Token**.

## 10. Run Tests

```powershell
.\mvnw.cmd test
```

## 11. Submission Package

Before sharing the project:

- Remove database passwords and JWT secrets from source files.
- Remove `target/` build output.
- Remove IDE-specific folders.
- Include `pom.xml`, `src/`, `README.md`, and `SETUP_GUIDE.md`.
