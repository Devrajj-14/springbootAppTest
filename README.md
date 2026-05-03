# Student App - Spring Boot REST API

A simple Spring Boot application with 5-layer architecture for managing students.

## Tech Stack
- Java 25
- Spring Boot 3.4.5
- Spring Data JPA
- MySQL
- Maven

## Layers
| Layer | Description |
|---|---|
| Entity | `Student` — JPA entity mapped to `students` table |
| DTO | `StudentRequest` (input), `StudentResponse` (output) |
| Repository | `StudentRepository` extends `JpaRepository` |
| Service | Business logic with Java Streams |
| Controller | REST endpoints, handles DTO ↔ Entity conversion |

## API Endpoints

| Method | URL | Description |
|---|---|---|
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| POST | `/api/students` | Create a student |
| PUT | `/api/students/{id}` | Update a student |
| DELETE | `/api/students/{id}` | Delete a student |

## Sample Request Body (POST / PUT)
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "age": 21
}
```

## Setup

1. Create MySQL database:
```sql
CREATE DATABASE studentdb;
```

2. Update `src/main/resources/application.properties` with your MySQL credentials.

3. Run the app:
```bash
mvn spring-boot:run
```

4. App runs on `http://localhost:8080`
