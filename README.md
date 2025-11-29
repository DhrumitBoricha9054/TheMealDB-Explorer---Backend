# TheMealDB Explorer Backend

RESTful web service built with Quarkus that provides simplified endpoints for TheMealDB API with caching support.

## Prerequisites

- Java 17+
- Maven 3.8+

## Running the Application

**Development mode:**
```bash
mvn quarkus:dev
```

The application will be available at `http://localhost:8080`

**Production mode:**
```bash
mvn clean package
java -jar target/quarkus-app/quarkus-run.jar
```

## API Endpoints

- `GET /health` - Health check
- `GET /api/categories` - Get all categories
- `GET /api/meals/search?q={query}` - Search meals by name
- `GET /api/meals/{id}` - Get meal details by ID
- `GET /api/meals/random` - Get a random meal
- `GET /api/meals/category/{category}` - Get meals by category

## Example Requests

```bash
curl http://localhost:8080/health
curl http://localhost:8080/api/categories
curl "http://localhost:8080/api/meals/search?q=chicken"
curl http://localhost:8080/api/meals/random
```
