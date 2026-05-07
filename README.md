# Hardware Store Backend

Backend service for a hardware store built with Java, Spring Boot, and Maven.

## Tech Stack

- Java 21
- Spring Boot 3
- Maven
- PostgreSQL
- Flyway
- Testcontainers (for DB integration tests)

## Project Structure

Base package: `org.example.hardwarestore`

- `controller` - REST endpoints.
- `service` - business logic.
- `repository` - data access layer.
- `model` - domain model.
- `dto` - API request/response contracts.

## Run Locally

1. Start PostgreSQL in Docker:

   ```bash
   docker compose up -d postgres
   ```

2. Build the project:

   ```bash
   mvn clean package
   ```

3. Run the app with development profile:

   ```bash
   java -jar target/hardware-store-0.0.1-SNAPSHOT.jar --spring.profiles.active=dev
   ```

By default the app starts at `http://localhost:8080`.

Database defaults are configured for local Docker PostgreSQL:

- `DB_URL=jdbc:postgresql://localhost:5432/hardware_store`
- `DB_USERNAME=hardware_store`
- `DB_PASSWORD=hardware_store`

## API Check

Use ping endpoint to verify API is running:

```bash
curl http://localhost:8080/api/v1/system/ping
```

Expected response:

```json
{"status":"ok"}
```

## API Documentation

OpenAPI docs are available after application startup:

- OpenAPI JSON: `http://localhost:8080/v3/api-docs`
- Swagger UI: `http://localhost:8080/swagger-ui/index.html`

## Tests

Run all tests:

```bash
mvn test
```

Notes:
- Migration and repository integration tests use Testcontainers PostgreSQL.
- If Docker is unavailable, these DB integration tests are skipped automatically.
