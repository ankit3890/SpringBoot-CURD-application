# Spring Boot CRUD Application

A RESTful CRUD API application built with Spring Boot, Spring Data JPA, Hibernate, and PostgreSQL/MySQL.

## Key Spring Boot & Spring Framework Concepts Covered

- **Spring IoC & Dependency Injection**: Constructor injection for controllers and services (`@RestController`, `@Service`, `@Repository`).
- **RESTful API Architecture**: Request mappings (`GET`, `POST`, `PUT`, `PATCH`, `DELETE`) with HTTP response status codes.
- **DTO Pattern**: Separation of internal entities (`Student`) from Web payloads (`CreateStudentRequestDto`, `UpdateStudentRequestDto`, `CreateStudentResponseDto`, `UpdateStudentResponseDto`).
- **Jakarta Bean Validation**: Input validation with `@Valid`, `@NotBlank`, `@NotNull`, `@Size`, `@Min`, and `@Email`.
- **Spring Data JPA & Hibernate**: Database persistence, custom derived queries (`findByDeletedIsFalse`, `existsByEmail`), and entity lifecycle tracking.
- **Soft Delete Pattern**: Soft-deletion via `deleted` flag (`PATCH /api/students/delete-soft`) vs physical hard deletion (`DELETE /api/students`).
- **Global Exception Handling**: Centralized exception management using `@RestControllerAdvice` and `@ExceptionHandler` returning structured DTO responses.

## API Endpoints

| Method | Endpoint | Description | Query / Body |
| :--- | :--- | :--- | :--- |
| POST | `/api/students` | Create student | Body: `CreateStudentRequestDto` |
| GET | `/api/students/{id}` | Get student by ID | Path variable: `id` |
| GET | `/api/students` | Get all active students | None |
| PUT | `/api/students` | Update student | Query param: `id`, Body: `UpdateStudentRequestDto` |
| DELETE | `/api/students` | Hard delete student | Query param: `id` |
| PATCH | `/api/students/delete-soft` | Soft delete student | Query param: `id` |

## Setup & Running

1. **Configure Database**: Update `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:1234/student_crud_db
   spring.datasource.username=postgres
   spring.datasource.password=2006
   spring.jpa.hibernate.ddl-auto=update
   ```

2. **Run Application**:
   ```bash
   ./mvnw spring-boot:run
   ```
