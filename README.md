# Storebook API

A lightweight Spring Boot RESTful API for managing Authors and their Books.

## Key Endpoints

### Authors

- `POST /authors` - Create a new author.

### Books (Author-Scoped)

- `GET /authors/{authorId}/books?page=0&size=10&sort=title,asc` - Get a paginated list of books for an author.
- `GET /authors/{authorId}/books/{id}` - Get a book by ID.
- `POST /authors/{authorId}/books` - Create a new book for the author.
- `PUT /authors/{authorId}/books/{id}` - Update a book details.
- `DELETE /authors/{authorId}/books/{id}` - Delete a book.


**Build and Run**:
   ```bash
   mvn clean spring-boot:run
   ```
   

## Technologies Used

- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- Lombok