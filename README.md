# Enterprise Java Lab (`enterprise-java-lab`)

## <u>Project Overview</u>
This repository contains the complete implementation of **Experiments 1–9** for the Enterprise Java laboratory course using Spring Boot. Across these experiments, a Student Management REST API is built step-by-step—starting from basic endpoints and in-memory CRUD, then progressing to MySQL persistence, JPA entity relationships, bean validation, centralized exception handling, `curl` API testing, and Spring Security HTTP Basic authentication.

### <u>Technology Stack</u>
- **Language:** Java 21
- **Framework:** Spring Boot (Spring Web, Spring Data JPA, Jakarta Bean Validation, Spring Security)
- **Build Tool:** Maven (`pom.xml`)
- **Database:** MySQL 8.0 (`studentdb`)
- **IDE & Testing Tools:** IntelliJ IDEA, Windows Command Prompt (`curl`)
- **Server Port:** `8081`

### <u>Project Structure</u>
```text
src/main/java/com/example/ucs067/studentmanagement/
├── config/
│   └── SecurityConfig.java
├── controller/
│   ├── Exp1HelloController.java
│   ├── Exp2StudentController.java
│   ├── Exp3CrudContoller.java
│   ├── Exp4Controller.java
│   ├── Exp5Controller.java
│   ├── Exp6Controller.java
│   └── Exp7Controller.java
├── exception/
│   └── GlobalExceptionHandler.java
├── repository/
│   ├── CourseRepository.java
│   └── StudentRepository.java
├── Course.java
├── Student.java
└── StudentManagementApplication.java
```

<u>Implementation Steps (Experiments 1–9)</u>

<u>Experiment 1:</u>

Hello World REST Controller
Created Exp1HelloController to expose basic HTTP GET endpoints and verify Spring Boot application startup and routing.

<u>Experiment 2:</u>

Student Resource Representation
Created the Student model (id, name, email) and Exp2StudentController to return single student objects and lists of students in JSON format.

<u>Experiment 3: </u>

In-Memory CRUD Operations
Implemented Create, Read, Update, and Delete endpoints in Exp3CrudContoller using an in-memory list to practice @GetMapping, @PostMapping, @PutMapping, @DeleteMapping, @RequestBody, and @PathVariable.

<u>Experiment 4:</u>

MySQL Database & Spring Data JPA Integration
Added spring-boot-starter-data-jpa and mysql-connector-j dependencies in pom.xml.

Configured MySQL datasource properties in src/main/resources/application.properties targeting studentdb.

Annotated Student as a JPA @Entity (@Table(name = "students")) and created StudentRepository extending JpaRepository (Exp4Controller).

<u>Experiment 5:</u>

Derived Queries, Pagination & Sorting
Added custom query methods in StudentRepository (findByName, findByNameContaining, findByEmail).

Implemented paginated (Page / Pageable) and sorted (Sort) endpoints in Exp5Controller.

<u>Experiment 6:</u>

Entity Relationships (OneToMany / ManyToOne)
Created the Course entity and CourseRepository, mapping a bidirectional OneToMany / ManyToOne relationship between Student and Course (Exp6Controller).

Applied @JsonManagedReference and @JsonBackReference to prevent infinite JSON serialization loops.

Enabled adding courses for a specific student via POST /students/{studentId}/courses and configured Maven -parameters compilation for path variables.

<u>Experiment 7:</u>

Bean Validation & Global Exception Handling
Added Jakarta Bean Validation constraints (@NotBlank, @Email) on Student fields and enabled @Valid on POST and PUT request bodies (Exp7Controller).

Created GlobalExceptionHandler using @RestControllerAdvice and @ExceptionHandler(MethodArgumentNotValidException.class) to return structured HTTP 400 Bad Request validation error maps.

<u>Experiment 8:</u>

REST API Testing with curl & Database Schema Alignment
Configured students.id as AUTO_INCREMENT in MySQL (studentdb) while preserving the foreign key relationship from course(student_id) to students(id).

Updated Student.id to Integer with @GeneratedValue(strategy = GenerationType.IDENTITY) and aligned constructors (new Student(name, email)).

Tested full CRUD workflows (GET, POST, PUT, DELETE) and verified HTTP status codes (200, 400, 404, 500) from Windows Command Prompt using curl.

<u>Experiment 9:</u>

Spring Security & HTTP Basic Authentication
Added spring-boot-starter-security to pom.xml.

Configured local credentials (admin / admin123) in application.properties.

Created SecurityConfig (SecurityFilterChain) to disable CSRF for local stateless API testing, allow public access to GET /hello, require authentication on all other endpoints, and enable HTTP Basic authentication.

<u>Instructions for Running the Application</u>
1. Database Setup (MySQL)
Ensure MySQL Server 8.0 is running and create/select the studentdb database:

SQL
CREATE DATABASE IF NOT EXISTS studentdb;
USE studentdb;
Verify that students.id is configured with AUTO_INCREMENT and course.student_id references students(id).

2. Application Configuration
Verify src/main/resources/application.properties contains your MySQL connection details, port 8081, and security credentials:

Properties
server.port=8081
spring.datasource.url=jdbc:mysql://localhost:3306/studentdb
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
spring.jpa.hibernate.ddl-auto=update

spring.security.user.name=admin
spring.security.user.password=admin123
3. Build & Start the Server
Open the project in IntelliJ IDEA.

Reload Maven dependencies if prompted.

Run StudentManagementApplication.java and wait until Tomcat starts on http://localhost:8081.

4. Test Endpoints Using curl (Windows CMD)
Public endpoint (200 OK):

DOS

curl -i http://localhost:8081/hello
Protected endpoint without credentials (401 Unauthorized):

DOS

curl -i http://localhost:8081/students
Protected endpoint with valid credentials (200 OK):

DOS

curl -i -u admin:admin123 http://localhost:8081/students
Protected endpoint with invalid credentials (401 Unauthorized):

DOS

curl -i -u admin:wrong123 http://localhost:8081/students


<u>Key Concepts & Learning Outcomes</u>

REST API Architecture: Designing RESTful endpoints with Spring Web (@RestController, @RequestMapping, @GetMapping, @PostMapping, @PutMapping, @DeleteMapping) and working with standard HTTP status codes (200, 400, 401, 404, 500).

Database Persistence with Spring Data JPA: Mapping Java classes to MySQL tables (@Entity, @Id, @GeneratedValue), performing CRUD operations via JpaRepository, writing derived query methods, and implementing pagination (Pageable) and sorting (Sort).

Entity Relationships & Serialization: Modeling OneToMany and ManyToOne associations with foreign keys and resolving circular JSON references using @JsonManagedReference and @JsonBackReference.

Validation & Centralized Error Handling: Enforcing request data integrity with @Valid, @NotBlank, and @Email, and handling validation exceptions globally with @RestControllerAdvice.

API Testing & Spring Security: Verifying API behavior via curl, understanding authentication vs. authorization, and securing endpoints with SecurityFilterChain and HTTP Basic authentication.