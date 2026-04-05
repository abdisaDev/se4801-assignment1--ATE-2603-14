# ShopWave - SE4801 Assignment 1

**Name:** ABDISA ALEMU WAKO  
**Student ID:** ATE/2603/14  
**Section:** 1  
**Course:** SE4801 - Enterprise Application Development

## Project Overview
ShopWave is a Spring Boot REST API for basic e-commerce workflows in this assignment. The current implementation includes:

- Product management endpoints
- Search and stock update operations
- Category and order domain models
- Validation and centralized API error handling
- Unit and integration tests

## Tech Stack
- Java 17
- Spring Boot 3.x
- Spring Web
- Spring Data JPA
- H2 in-memory database
- Maven Wrapper
- JUnit 5 + Spring Boot Test

## Project Structure
Key packages under `src/main/java/com/shopwave`:

- `controller` - REST endpoints
- `service` - business logic
- `repository` - data access interfaces
- `model` - JPA entities and enums
- `dto` - request/response payloads
- `mapper` - entity <-> DTO conversion
- `exception` - API error models and global exception handling

## Prerequisites
- JDK 17+
- Git (if cloning)
- IDE/editor (VS Code, IntelliJ IDEA, Eclipse)

## Build
Windows:
```powershell
.\mvnw.cmd clean package
```

Linux/macOS:
```bash
sh mvnw clean package
```

The generated artifact will be inside `target/`.

## Run the Application
Windows:
```powershell
.\mvnw.cmd spring-boot:run
```

Linux/macOS:
```bash
sh mvnw spring-boot:run
```

Default base URL:
- `http://localhost:8080`

## Main API Endpoints
- `GET /api/products` - paginated list of products
- `GET /api/products/{id}` - fetch product by id
- `POST /api/products` - create product
- `GET /api/products/search?keyword=&maxPrice=` - search products
- `PATCH /api/products/{id}/stock` - increase/decrease stock
- `DELETE /api/products/{id}` - delete product

## H2 Database Console
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:shopwavedb`
- Username: `sa`
- Password: *(leave blank)*

## Run Tests
Windows:
```powershell
.\mvnw.cmd test
```

Linux/macOS:
```bash
sh mvnw test
```

## Notes
- Database is in-memory, so data resets when the app stops.
- Validation errors and runtime exceptions are returned in a consistent JSON error format.

## Acknowledgements
Developed with assistance from AI tooling for scaffolding and workflow acceleration.
