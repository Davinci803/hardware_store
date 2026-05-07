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

## Product API Examples

### Create product

```bash
curl -X POST "http://localhost:8080/api/v1/products" \
  -H "Content-Type: application/json" \
  -d '{
    "type": "DESKTOP",
    "serialNumber": "SN-DESK-001",
    "manufacturer": "Lenovo",
    "price": 1499.99,
    "quantityInStock": 8,
    "formFactor": "MONOBLOCK"
  }'
```

### Update product by id

```bash
curl -X PUT "http://localhost:8080/api/v1/products/1" \
  -H "Content-Type: application/json" \
  -d '{
    "type": "LAPTOP",
    "serialNumber": "SN-LAP-001",
    "manufacturer": "Dell",
    "price": 1899.99,
    "quantityInStock": 5,
    "screenSize": "INCH_15"
  }'
```

### Get all products by type

```bash
curl "http://localhost:8080/api/v1/products?type=DESKTOP"
```

### Get product by id

```bash
curl "http://localhost:8080/api/v1/products/1"
```

### Delete product

```bash
curl -X DELETE "http://localhost:8080/api/v1/products/1"
```

## Task Requirement Checklist

- Product types: desktop, laptop, monitor, hard drive.
- Common fields: serial number, manufacturer, price, quantity in stock.
- Type-specific fields:
  - desktop: form factor (`DESKTOP`, `NETTOP`, `MONOBLOCK`);
  - laptop: screen size (`INCH_13`, `INCH_14`, `INCH_15`, `INCH_17`);
  - monitor: diagonal inches;
  - hard drive: capacity in GB.
- Implemented REST operations:
  - add product (`POST /api/v1/products`);
  - edit product (`PUT /api/v1/products/{id}`);
  - view products by type (`GET /api/v1/products?type=...`);
  - view product by id (`GET /api/v1/products/{id}`).

## Tests

Run all tests:

```bash
mvn test
```

Run full verification with coverage check:

```bash
mvn clean verify
```

JaCoCo report is generated at:

- `target/site/jacoco/index.html`
- `target/site/jacoco/jacoco.csv`

Notes:
- Migration and repository integration tests use Testcontainers PostgreSQL.
- If Docker is unavailable, these DB integration tests are skipped automatically.
