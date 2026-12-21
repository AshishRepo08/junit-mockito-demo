# Testing Demo

A simple Spring Boot application for practicing unit and integration testing. It provides product REST endpoints and includes JUnit and Mockito tests for the controller, service, repository, and discount calculation logic.

## Technologies

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL
- H2
- JUnit 5
- Mockito
- Maven

## Run

Requirements: Java 17 and Maven (or use the included Maven wrapper).

```powershell
.\mvnw.cmd spring-boot:run
```

Configure the MySQL datasource in `src/main/resources/application.properties` before starting the application.

## Test

```powershell
.\mvnw.cmd test
```

## Code Coverage

JaCoCo report: `target/site/jacoco/index.html`

| Metric | Result |
|---|---:|
| Instructions | 95% |
| Branches | 100% |
| Lines | 23 of 25 covered |
| Methods | 11 of 12 covered |
| Classes | 5 of 5 covered |

## API

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/products/{id}` | Get a product by ID |
| POST | `/api/products` | Create a product |

Example request:

```json
{
  "name": "Keyboard",
  "stock": 20
}
```
