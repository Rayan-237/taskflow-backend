# TaskFlow Backend

Spring Boot REST API for TaskFlow Pro Max.

## Tech Stack
- Java 21
- Spring Boot
- Spring Data JPA
- PostgreSQL

## Features
- CRUD operations for tasks
- RESTful API
- PostgreSQL persistence

## API Endpoints
- GET /api/tasks
- POST /api/tasks
- PUT /api/tasks/{id}
- DELETE /api/tasks/{id}

## How to Run

1. Configure PostgreSQL in `application.properties`
2. Run:
```bash
./mvnw spring-boot:run
