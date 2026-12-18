# Product Management System (Spring Boot CRUD)

## Requirements
- Java 17+
- Maven 3.8+ (or use your IDE's built-in Maven)

## Run
```bash
mvn spring-boot:run
```
App starts at http://localhost:8080

H2 database console: http://localhost:8080/h2-console
(JDBC URL: `jdbc:h2:mem:productdb`, user: `sa`, password: empty)

## Run tests
```bash
mvn test
```

## Project structure (layered architecture)
```
Controller  ->  Service  ->  Repository  ->  Database
(HTTP)         (business     (JPA, SQL)
                logic)
DTOs carry data in and out; Entity maps to the table.
```

## API endpoints

| Operation  | Method | URL                      | Success |
|------------|--------|--------------------------|---------|
| Create     | POST   | /api/products            | 201     |
| Read all   | GET    | /api/products            | 200     |
| Read one   | GET    | /api/products/{id}       | 200     |
| Update     | PUT    | /api/products/{id}       | 200     |
| Delete     | DELETE | /api/products/{id}       | 204     |

Query params for GET all: `name`, `page`, `size`, `sortBy`, `direction`

## Try it (curl or Postman)

Create:
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Laptop","description":"Gaming laptop","price":55000,"quantity":10,"category":"Electronics"}'
```

Get all (search + sort + page):
```bash
curl "http://localhost:8080/api/products?name=lap&page=0&size=5&sortBy=price&direction=desc"
```

Get one:
```bash
curl http://localhost:8080/api/products/1
```

Update:
```bash
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Laptop Pro","description":"Updated","price":65000,"quantity":8,"category":"Electronics"}'
```

Delete:
```bash
curl -X DELETE http://localhost:8080/api/products/1
```

## Test cases to try in Postman (use your tester mindset!)
- Create with blank name -> 400 with field errors
- Create with price 0 or negative -> 400
- Create the same product name twice -> 409
- GET / PUT / DELETE an id that does not exist -> 404
- GET with `id=abc` -> 400
- Search is case-insensitive: `?name=LAP`
- Pagination: `size=2` and check totalPages

## Next steps to extend
1. Add a Category entity with @ManyToOne relationship
2. Add Spring Security + JWT login
3. Add Swagger UI (springdoc-openapi)
4. Dockerize it and deploy
