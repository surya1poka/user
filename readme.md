# Diaspore Application

This is a Spring Boot application providing RESTful APIs for managing users and products. It includes features like data persistence with Spring Data JPA, input validation, global exception handling, and basic security configuration.

## Technologies Used

*   **Spring Boot**: Framework for building stand-alone, production-grade Spring-based applications.
*   **Spring Data JPA**: Simplifies data access layer implementation using JPA.
*   **Spring Security**: Provides authentication and authorization capabilities.
*   **Lombok**: Reduces boilerplate code for Java classes (e.g., getters, setters, constructors).
*   **Jakarta Validation**: Standard API for bean validation.
*   **MySQL**: Relational database for data storage.
*   **Springdoc OpenAPI UI**: For API documentation (Swagger UI).

## Data Models

### User (`com.myspace.diaspore.model.User`)
Represents a user in the system.

| Field    | Type     | Description             |
| :------- | :------- | :---------------------- |
| `id`     | `Long`   | Unique identifier       |
| `name`   | `String` | User's full name        |
| `email`  | `String` | User's email address    |
| `password` | `String` | User's hashed password  |

### Product (`com.myspace.diaspore.model.Product`)
Represents a product in the system.

| Field       | Type     | Description             |
| :---------- | :------- | :---------------------- |
| `id`        | `Long`   | Unique identifier       |
| `productId` | `String` | Unique product identifier |
| `name`      | `String` | Product name            |
| `price`     | `double` | Product price           |

## Data Transfer Objects (DTOs)

### UserDto (`com.myspace.diaspore.dto.UserDto`)
Used for returning user information in API responses.

| Field    | Type     | Description             |
| :------- | :------- | :---------------------- |
| `id`     | `Long`   | Unique identifier       |
| `name`   | `String` | User's full name        |
| `email`  | `String` | User's email address    |

### RegisterUserRequest (`com.myspace.diaspore.dto.RegisterUserRequest`)
Used for receiving user registration data.

| Field    | Type     | Description                               | Validation                                     |
| :------- | :------- | :---------------------------------------- | :--------------------------------------------- |
| `name`   | `String` | User's full name                          | `@NotBlank(message = "Name cannot be blank")` |
| `email`  | `String` | User's email address                      | `@Email(message = "Invalid email format")`, `@NotBlank(message = "Email cannot be blank")` |
| `password` | `String` | User's password                           | `@NotBlank(message = "Password cannot be blank")`, `@Size(min = 6, message = "Password must be at least 6 characters")` |

## API Endpoints

### User Controller (`com.myspace.diaspore.controller.UserController`)
Base URL: `/api/users`

| HTTP Method | Endpoint | Description           | Request Body (DTO)    | Response Body (DTO) | Status Codes |
| :---------- | :------- | :-------------------- | :-------------------- | :------------------ | :----------- |
| `POST`      | `/`      | Create a new user     | `RegisterUserRequest` | `UserDto`           | `201 Created` |
| `GET`       | `/`      | Get all registered users | -                     | `List<UserDto>`     | `200 OK`     |

### Product Controller (`com.myspace.diaspore.controller.ProductController`)
Base URL: `/api/products`

| HTTP Method | Endpoint    | Description           | Request Body (DTO)       | Response Body (DTO) | Status Codes |
| :---------- | :---------- | :-------------------- | :----------------------- | :------------------ | :----------- |
| `GET`       | `/`         | Get all products      | -                        | `List<ProductDto>`  | `200 OK`     |
| `GET`       | `/{id}`     | Get product by ID     | -                        | `ProductDto`        | `200 OK`, `400 Bad Request` (if not found) |
| `POST`      | `/`         | Create a new product  | `RegisterProductRequest` | `ProductDto`        | `201 Created` |
| `PUT`       | `/{id}`     | Update product by ID  | `RegisterProductRequest` | `ProductDto`        | `200 OK`, `400 Bad Request` (if not found) |
| `DELETE`    | `/{id}`     | Delete product by ID  | -                        | -                   | `204 No Content` |

## Services

### UserService (`com.myspace.diaspore.service.UserService`)
Provides business logic for user operations.

*   `save(User user)`: Saves a new user.
*   `findAll()`: Retrieves all users.

## Exception Handling

### GlobalExceptionHandler (`com.myspace.diaspore.exception.GlobalExceptionHandler`)
This class provides centralized exception handling for the application.

*   **`MethodArgumentNotValidException`**: Catches validation errors from `@Valid` annotations. It returns a `400 BAD_REQUEST` status with a detailed map of field errors and a timestamp.

## Security Configuration

### SecurityConfig (`com.myspace.diaspore.config.SecurityConfig`)
Configures Spring Security for the application.

*   **CSRF Protection**: Disabled (`csrf -> csrf.disable()`).
*   **Authorization**:
    *   Permits access to Swagger UI documentation endpoints (`/v3/api-docs/**`, `/swagger-ui/**`, `/swagger-ui.html`).
    *   Permits access to `/login.html`.
    *   Permits access to all API endpoints (`/api/**`).
    *   All other requests require authentication (`anyRequest().authenticated()`).
*   **Form Login**: Disabled (`formLogin -> form.disable()`).

## How to Run

1.  Ensure you have Java 17 and Maven installed.
2.  Configure your `application.properties` or `application.yml` with MySQL database connection details.
3.  Run the application using `mvn spring-boot:run` or by executing the `DiasporeApplication` main class.
4.  Access the API endpoints using a tool like Postman or your browser. API documentation is available via Swagger UI at `/swagger-ui.html`.
```
<!--
[PROMPT_SUGGESTION]Explain how to integrate JWT authentication into this Spring Boot application.[/PROMPT_SUGGESTION]
[PROMPT_SUGGESTION]Provide an example of how to use the /api/users POST endpoint with a curl command.[/PROMPT_SUGGESTION]
