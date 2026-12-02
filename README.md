# Flight Reservation System
A backend application for a flight reservation system built with Java, Spring Boot, and PostgreSQL.

## Project Overview
The application is designed to support the main operations of a flight reservation process, including searching for flights, selecting seats, and managing bookings.

The project uses a REST API for communication between clients and the backend, while a relational database stores information about users, passengers, airports, flights, seats, and bookings.

## Technology Stack
- **Programming Language:** Java 21
- **Framework:** Spring Boot
- **ORM:** Hibernate
- **Data Access:** Spring Data JPA
- **Database:** PostgreSQL
- **Validation:** Jakarta Bean Validation
- **Security:** Spring Security
- **Build Tool:** Maven

## Architecture
The application follows a layered architecture, separating responsibilities into distinct components to improve code organization and maintainability.

### Core Layers
- **Controller Layer:** Handles incoming HTTP requests, processes request data, and returns HTTP responses.
- **Service Layer:** Contains business logic and application operations.
- **Repository Layer:** Handles database access using Spring Data JPA.
- **Entity Layer:** Represents database tables and their relationships using JPA entities.

### Additional Components
- **DTOs:** Define the structure of data received from clients and returned by the API. They specify which information is included in requests and responses without exposing database entities directly.
- **Exception Handling:** Uses custom exception classes and Spring's `@RestControllerAdvice` to implement global exception handling and return appropriate HTTP error responses.
- **Security Configuration:** Configures password hashing with BCrypt and provides JWT token creation and signature checking.

## Database Design
- **DBML Source:** [docs/database.dbml](docs/database.dbml)
- **Entity Relationship Diagram:** [docs/images/erd.png](docs/images/erd.png)
- **SQL schema:** [database/schema.sql](database/schema.sql)

## Implemented Features

### Database Design
- Designed a PostgreSQL database with six related tables.
- Defined primary keys, foreign keys, unique constraints, and check constraints to maintain data consistency.
- Added a partial unique index to prevent multiple non-cancelled bookings for the same flight seat while keeping cancelled bookings as records.

### Entity Mapping
- Mapped database tables to Java classes using JPA entities.
- Defined relationships between entities using `@ManyToOne` and `@JoinColumn`.
- Used `FetchType.LAZY` to load related entities only when accessed.
- Used BigDecimal for monetary values and OffsetDateTime for date and time values.

### Repository Layer
- Created repository interfaces extending JpaRepository to use built-in database operations.
- Added query methods to find records, check their existence, and retrieve bookings belonging to specific passengers.
- Wrote a custom JPQL query to search for flights by departure airport, arrival airport, and departure time range.

### Service Layer
- Implemented flight search using the Europe/Istanbul time zone.
- Added flight creation and update operations with checks for airport existence, different departure and arrival airports, and valid flight times.
- Implemented airport retrieval by IATA code and listing all airports.
- Implemented passenger profile creation, retrieval, and update operations, including a check for existing profiles.
- Developed booking operations with checks for passenger ownership, seat availability, and flight departure time.
- Added booking retrieval and cancellation rules to ensure users can access only their own bookings and cancel only confirmed bookings before departure.
- Stored the flight price at the time of booking to preserve the original booking price.
- Implemented user registration with duplicate email checks and BCrypt password hashing, and login with password verification.
- Generated JWTs containing user ID, role, issue time, and expiration time.
- Used `@Transactional` for data-changing operations and `@Transactional(readOnly = true)` for read-only operations.

### Controller Layer
- Developed REST endpoints to search for flights by departure airport, arrival airport, and departure date, and retrieve flight details by ID.
- Added REST endpoints to list all airports and retrieve airport details by IATA code.
- Implemented user registration and login endpoints, returning HTTP `201 Created` after successful registration and a JWT access token after successful login.
- Used `@RequestParam`, `@PathVariable`, and `@RequestBody` to receive data from HTTP requests.
- Applied `@Valid` to validate registration and login request data.
- Used constructor injection to connect controllers with their service classes.

### DTOs
- Created request DTOs with Jakarta Bean Validation constraints to check required fields, email formats, string lengths, IATA codes, and numeric values.
- Created response DTOs (FlightResponse, AirportResponse, and LoginResponse) to return structured API data without exposing database entities directly.

### Exception Handling
- Created custom exception classes (ResourceNotFoundException, BusinessException, and ConflictException) to handle different application errors.
- Implemented global exception handling using Spring's `@RestControllerAdvice` and `@ExceptionHandler`, returning ProblemDetail responses with appropriate HTTP status codes for different exceptions.

## Available API Endpoints
The following REST endpoints are currently available:

| HTTP Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/flights` | Search for flights by departure airport, arrival airport, and departure date. |
| `GET` | `/api/flights/{flightId}` | Retrieve flight details by flight ID. |
| `GET` | `/api/airports` | Retrieve a list of all airports. |
| `GET` | `/api/airports/{iataCode}` | Retrieve airport details by IATA code. |
| `POST` | `/api/auth/register` | Register a new user account. |
| `POST` | `/api/auth/login` | Authenticate a user and return a JWT access token. |


## Project Status
The project is currently under development.

The database design, JPA entity mappings, repositories, and service-layer operations have been implemented. Initial REST controllers are available for flight search, flight details, airport lookup, and user registration and login. Request and response DTOs have been created, validation is applied to registration and login requests, and global exception handling is implemented.

Further development will focus on:
- Integrating JWT validation into the request security flow and adding role-based authorization with Spring Security.
- Adding REST endpoints for passenger and booking operations, allowing authenticated users to manage only their own profiles and bookings.
- Adding admin-only REST endpoints for creating and updating flights.
- Adding unit tests for service logic, integration tests for database operations, and API tests for REST endpoints.

## Setup and Running the Application

### Prerequisites
Make sure the following tools are installed:
- Java 21
- PostgreSQL
- Maven

### Database Setup
1. Create a PostgreSQL database named `flight_reservation_db`.
2. Run the `database/schema.sql` file to create the database tables.

### Environment Variables
Set the following environment variables before running the application:

| Variable | Description |
|---|---|
| `DB_USERNAME` | PostgreSQL username (defaults to `postgres` if not set). |
| `DB_PASSWORD` | PostgreSQL password. |
| `JWT_SECRET` | Base64-encoded secret key used for JWT operations. |

To run the application, open a terminal in the project root directory (pom.xml)  and run:
```bash
mvn spring-boot:run
```