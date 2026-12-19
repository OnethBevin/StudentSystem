# Student System : Project Documentation

## 1. Project overview

Student System is a small Java backend application for managing student records through a REST API. It is built with Spring Boot and Spring Data JPA. The API currently supports the core CRUD operations: list students, fetch one student, create a student, update a student, and delete a student.

Student data includes an automatically generated ID, name, email, phone number, age, and a registration flag. Requests are represented by a validated request DTO, while responses are returned through a separate response DTO. The persistence layer uses an H2 database and a JPA entity mapped to the `students` table.

This repository contains a backend API only; no web or mobile user interface is present in the source tree.

## 2. Technology stack

- **Java 25** — configured as the Maven project Java version.
- **Spring Boot 4.1.2** — application bootstrap and framework configuration.
- **Spring Web MVC** — REST controller and HTTP request/response handling.
- **Jakarta Validation** — validation of incoming student payloads.
- **Spring Data JPA / Hibernate** — persistence and ORM mapping.
- **H2** — configured as the runtime database, with the H2 console enabled.
- **Maven** — build and dependency management (`pom.xml`, `mvnw`, `mvnw.cmd`).
- **JUnit / Spring Boot test support** — one context-load test is present.

## 3. What has been implemented

### Student REST API

The `StudentController` exposes five routes under `/student`:

| Method | Route | Purpose | Expected success response |
|---|---|---|---|
| `GET` | `/student/getStudent` | Return all students | `200 OK` with a JSON array |
| `GET` | `/student/getStudents/{id}` | Return one student by ID | `200 OK` with a JSON object |
| `POST` | `/student/addStudent` | Create a student from a request body | `201 Created` with the saved student |
| `PUT` | `/student/updateStudent/{id}` | Replace the student's editable fields | `200 OK` with the updated student |
| `DELETE` | `/student/deleteStudent/{id}` | Delete a student by ID | `204 No Content` |

### Validation on create and update

The controller marks incoming create and update request bodies with `@Valid`. The `StudentRequest` DTO defines these constraints:

- Name must not be blank.
- Email must not be blank and must have a valid email format.
- Phone number must not be blank.
- Age must be at least 1.
- `registered` is a boolean and currently has no explicit validation constraint.

Validation applies to POST and PUT payloads. The code does not define a project-specific validation error response format.

### Persistence and missing records

`StudentRepository` extends `JpaRepository<StudentList, Integer>`, giving the service standard database operations such as `findAll`, `findById`, `save`, `existsById`, and `deleteById` without a hand-written SQL repository implementation.

For single-record lookup, update, and delete, `StudentService` reports a missing ID with `ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found")`. The delete endpoint returns no body after a successful deletion.

### Data separation

- `StudentRequest` carries client-provided fields and validation rules.
- `StudentList` is the JPA entity persisted as a row in the `students` table.
- `StudentResponse` is the object returned to API clients.
- `StudentService` converts entity values into response DTOs, so the controller does not return JPA entities directly.

## 4. Application architecture

The application follows a conventional layered backend structure:

1. **HTTP client** sends a request to a controller route.
2. **Controller** matches the route, binds path/body data, and validates request DTOs where configured.
3. **Service** applies the operation and maps between request/response DTOs and entity data.
4. **Repository** performs persistence operations through Spring Data JPA.
5. **H2 database** stores student records in the `students` table.
6. The result returns through the same layers to the HTTP client as JSON or an appropriate status code.

### Create flow, in sequence

1. A client sends `POST /student/addStudent` with JSON fields for name, email, phone, age, and registration status.
2. Spring binds the JSON to `StudentRequest`.
3. `@Valid` applies the DTO's validation constraints.
4. `StudentController` calls `StudentService.addItem`.
5. The service creates a `StudentList` entity and calls `studentRepository.save`.
6. JPA persists it and supplies the generated ID.
7. The service maps the saved entity to `StudentResponse`.
8. The controller returns the response with `201 Created`.

### Read, update, and delete behavior

- **Read all:** repository `findAll` returns entities; the service converts each to a `StudentResponse`.
- **Read one:** repository `findById` is used; an absent ID causes a 404 `ResponseStatusException`.
- **Update:** the service first loads the existing entity, updates its name, email, phone, age, and registration status, then saves and maps the result. The ID comes from the URL and remains the existing entity ID.
- **Delete:** the service checks `existsById`; absent records cause a 404. Existing records are deleted, and the controller returns 204.

## 6. Controller description

### `StudentController`

**Source:** `src/main/java/com/Test/Oneth/CrudOperations/Controller/StudentController.java`

This is the only controller currently present in the project. It is annotated with `@RestController`, so its return values are written as HTTP response data, and `@RequestMapping("/student")`, which defines the shared route prefix. It delegates work to `StudentService` using constructor injection.

Its endpoints are:

- `getAllStudent()` — handles `GET /student/getStudent`; asks the service for all student response DTOs.
- `getStudentById(int id)` — handles `GET /student/getStudents/{id}`; returns the requested student or propagates the service's not-found exception.
- `addStudent(StudentRequest)` — handles `POST /student/addStudent`; validates the body and returns the created response with status 201.
- `updateStudent(int id, StudentRequest)` — handles `PUT /student/updateStudent/{id}`; validates the body, delegates the update, and returns status 200.
- `deleteStudent(int id)` — handles `DELETE /student/deleteStudent/{id}`; delegates deletion and returns status 204 with no response body.

## 7. Supporting classes

### `StudentService`

**Source:** `src/main/java/com/Test/Oneth/CrudOperations/Service/StudentService.java`

The service coordinates CRUD operations and response mapping. It performs entity-to-response conversion, creates entities from request data, updates existing entities, and reports missing student IDs using a 404 `ResponseStatusException`.

### `StudentRepository`

**Source:** `src/main/java/com/Test/Oneth/CrudOperations/Repository/StudentRepository.java`

A Spring Data repository interface parameterized with `StudentList` and integer IDs. It inherits the standard JPA CRUD methods used by the service.

### `StudentList`

**Source:** `src/main/java/com/Test/Oneth/CrudOperations/Repository/StudentList.java`

The JPA entity for a student record. It maps to table `students`. The primary key `sId` is generated using identity generation. Name and email have length limits and are non-null; phone, age, and registered are also configured non-null.

### `StudentRequest`

**Source:** `src/main/java/com/Test/Oneth/CrudOperations/src/StudentRequest.java`

Input DTO for create and update requests. It contains the editable student data and Jakarta Validation annotations. The identifier is omitted because it is generated and, during update, supplied as a path parameter.

### `StudentResponse`

**Source:** `src/main/java/com/Test/Oneth/CrudOperations/src/StudentResponse.java`

Output DTO returned by the API. It includes the student ID along with name, email, phone, age, and registration status. Its fields are populated by the service from a JPA entity.

### `CrudOperationsApplication`

**Source:** `src/main/java/com/Test/Oneth/CrudOperations/CrudOperationsApplication.java`

The Spring Boot entry point. Its `main` method starts the application with `SpringApplication.run`.

## 8. Database and configuration

Configuration is in `src/main/resources/application.properties`:

- Application name: `CrudOperations`.
- JDBC URL: `jdbc:h2:mem:studentdb` — an in-memory H2 database named `studentdb`.
- H2 driver: `org.h2.Driver`.
- Database username: `sa`; password is blank.
- H2 console is enabled at `/h2-console`.
- `spring.jpa.hibernate.ddl-auto=update` asks Hibernate to update the schema based on entity mappings.
- `spring.jpa.show-sql=true` enables SQL output in logs.
- `spring.jpa.open-in-view=false` disables Open EntityManager in View.

Because the URL uses `mem`, the database is in memory. Data is generally transient across application restarts. The repository also contains a file named `studentdb.mv.db`, but that file is not the database URL configured in the current application properties.

## 9. Error and response behavior

- Successful list and lookup operations return the DTO data through Spring MVC's JSON serialization.
- Successful create returns HTTP 201.
- Successful update returns HTTP 200.
- Successful delete returns HTTP 204 and no body.
- A missing student ID in lookup, update, or delete raises a 404 with the message `Student not found`.
- Invalid create/update input is rejected through Spring MVC's validation handling. No custom exception handler is defined in the source tree.

## 11. Running the application

From the project root, run the Maven wrapper:

```powershell
.\mvnw.cmd spring-boot:run
```

The API is served by Spring Boot's embedded web server on its default port unless configured otherwise. The configured H2 console path is `/h2-console`.


## 13. Current scope summary

The implemented scope is a single-resource student CRUD API with DTO-based input/output, basic field validation, service-layer mapping, JPA persistence, H2 configuration, and standard HTTP success statuses. The codebase currently has one controller, no authentication or authorization layer, no pagination or search endpoints, and one application-context test.
