# Catalogue API

A REST API for an auto-parts catalogue, built with Spring Boot 4 and PostgreSQL.
Products belong to categories and can be searched by name, category, or stock availability.

## Tech stack

- Java 21, Spring Boot 4.2 (Web MVC, Data JPA, Validation)
- PostgreSQL 16, Flyway migrations
- Docker / Docker Compose
- JUnit, Mockito, MockMvc (unit, slice, and context tests)

## Run it

With Docker (app + database, one command):

```bash
docker compose up --build
```

The API is then available at http://localhost:8080/api/products.
Flyway creates the schema and seeds sample data on first startup.

For local development, start only the database and run the app from your IDE:

```bash
docker compose up -d db
./mvnw spring-boot:run
```

## Endpoints

| Method | Path                 | Description                                                 |
| ------ | -------------------- | ----------------------------------------------------------- |
| GET    | `/api/products`      | Search products (`?name=`, `?categoryId=`, `?inStock=true`) |
| GET    | `/api/products/{id}` | Get one product                                             |
| POST   | `/api/products`      | Create a product (validated)                                |
| PUT    | `/api/products/{id}` | Update a product                                            |
| DELETE | `/api/products/{id}` | Delete a product                                            |

## Tests

```bash
./mvnw test
```

## Configuration

The database password comes from the `DB_PASSWORD` environment variable
(defaults to `catalogue` for local development).
