# Product Service

This is a Spring Boot RESTful web service for managing products, built as part of the **SE4010 Current Trends in Software Engineering - Lab 03**.

## Technologies Used
*   **Java** (Configured for Java 25)
*   **Spring Boot** (4.0.2)
*   **Spring Web:** For building robust RESTful APIs.
*   **Spring Data JPA:** For ORM and database interactions using Hibernate.
*   **H2 Database:** An in-memory relational database for development and testing.
*   **Springdoc OpenAPI:** Provides automated API documentation with Swagger UI.

## Getting Started

### Prerequisites
*   Java Development Kit (JDK) compatible with the project configured version.
*   Maven (or you can use the included `mvnw` wrapper).

### Running the Application

1.  Open a terminal and navigate to the root directory `product-service` (where `pom.xml` resides).
2.  Start the application using the Maven wrapper:

    **On Windows:**
    ```bash
    .\mvnw.cmd spring-boot:run
    ```

    **On macOS / Linux:**
    ```bash
    ./mvnw spring-boot:run
    ```

3.  The application will start and run on `http://localhost:8080`.

## API Endpoints

The service exposes the following REST operations under the `/products` path:

| HTTP Method | Endpoint | Description | Example Request Body |
| :--- | :--- | :--- | :--- |
| **POST** | `/products` | Create a new product | `{"name": "Gaming Mouse", "price": 49.99}` |
| **GET** | `/products` | Retrieve a list of all products | None |
| **GET** | `/products/{id}` | Retrieve a specific product by its ID | None |
| **DELETE** | `/products/{id}` | Delete a product by its ID | None |

### Example usage (cURL)
```bash
# Create a product
curl -X POST http://localhost:8080/products \
     -H "Content-Type: application/json" \
     -d '{"name": "Laptop", "price": 1200.50}'

# Get all products
curl http://localhost:8080/products
```

## Useful Links

Once the application is running, you can access the following built-in tools:

### H2 Database Console
View and manage the in-memory database tables.
*   **URL:** [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
*   **JDBC URL:** `jdbc:h2:mem:testdb`
*   **Username:** `sa`
*   **Password:** *(leave blank)*

### Swagger UI API Documentation
Interactive interface to explore and test the API endpoints without writing out queries manually.
*   **URL:** [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)
*   **OpenAPI JSON Spec:** [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)
