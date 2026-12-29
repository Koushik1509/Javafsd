# FakeStore + Product CRUD API (Spring Boot)

A Spring Boot REST API that consumes the public FakeStore API and provides local Product CRUD with Spring Data JPA pagination, Bean Validation, and centralized exception handling.

## Requirements
- Java 25+
- Maven 3.9+
- Internet access for `/api/fakestore/**`

## Run
```bash
mvn clean test
mvn spring-boot:run
```
Application: `http://localhost:8080`  
H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:productdb`, username `sa`, blank password).

## Local Product endpoints

| Method | Endpoint | Success |
|---|---|---|
| POST | `/api/products` | 201 Created |
| GET | `/api/products?page=0&size=10&sortBy=id&direction=asc` | 200 OK |
| GET | `/api/products/{id}` | 200 OK |
| PUT | `/api/products/{id}` | 200 OK |
| DELETE | `/api/products/{id}` | 204 No Content |

Pagination parameters: `page` (zero-based), `size` (1–100), `sortBy` (e.g. `id`, `title`, `price`), `direction` (`asc` or `desc`).

Example request body:
```json
{
  "title": "Wireless Headphones",
  "price": 79.99,
  "description": "Bluetooth over-ear headphones",
  "category": "electronics",
  "image": "https://example.com/headphones.jpg"
}
```

## FakeStore API proxy endpoints
- `GET /api/fakestore/products`
- `GET /api/fakestore/products/{id}`

These read from `https://fakestoreapi.com`. The external API is read-only in this implementation; local CRUD operations are stored in the H2 database.

## Validation and errors
- `title`, `description`, and `category` are required.
- `price` must be greater than zero and have at most two decimal places.
- `image`, when supplied, must begin with `http://` or `https://`.
- `GlobalExceptionHandler` returns structured JSON for validation errors (400), missing products (404), external API failures (502), and unexpected errors (500).

## Postman
Import `postman/FakeStore-Product-CRUD.postman_collection.json` into Postman. Start the app first. The collection includes create, list, get-by-id, update, delete, FakeStore reads, and a validation-error request.

## Push to GitHub
Create an empty GitHub repository, then run these commands from this project folder:
```bash
git init
git add .
git commit -m "Build FakeStore and Product CRUD Spring Boot API"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/fakestore-springboot.git
git push -u origin main
```
Replace `YOUR_USERNAME` with your GitHub username. The GitHub URL is not created until you create the repository and push this source.
