# Spring Boot Book REST API

A complete REST API for managing books built with Spring Boot, JPA, and MySQL.

## Features

✅ Full CRUD operations (Create, Read, Update, Delete)
✅ Input validation
✅ Proper error handling
✅ Search by book name or author
✅ Auto-generated IDs
✅ RESTful endpoints
✅ MySQL database integration

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- Docker (if using MySQL container)

## Database Setup

### Option 1: Using Docker
```bash
docker run -d \
  --name mysqldb-container \
  -e MYSQL_ROOT_PASSWORD=root \
  -e MYSQL_DATABASE=test \
  -p 3306:3306 \
  mysql:latest
```

### Option 2: Local MySQL
Create a database named `test`:
```sql
CREATE DATABASE test;
```

## Running the Application

1. **Build the project:**
   ```bash
   mvn clean install
   ```

2. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080`

## API Endpoints

### 1. Create a Book
**POST** `/api/books`

Request Body:
```json
{
  "bookName": "Clean Code",
  "author": "Robert C. Martin"
}
```

Response (201 Created):
```json
{
  "bookId": 1,
  "bookName": "Clean Code",
  "author": "Robert C. Martin"
}
```

### 2. Get All Books
**GET** `/api/books`

Response (200 OK):
```json
[
  {
    "bookId": 1,
    "bookName": "Clean Code",
    "author": "Robert C. Martin"
  },
  {
    "bookId": 2,
    "bookName": "Effective Java",
    "author": "Joshua Bloch"
  }
]
```

### 3. Get Book by ID
**GET** `/api/books/{id}`

Example: `/api/books/1`

Response (200 OK):
```json
{
  "bookId": 1,
  "bookName": "Clean Code",
  "author": "Robert C. Martin"
}
```

### 4. Update a Book
**PUT** `/api/books/{id}`

Request Body:
```json
{
  "bookName": "Clean Code - Updated",
  "author": "Robert C. Martin"
}
```

Response (200 OK):
```json
{
  "bookId": 1,
  "bookName": "Clean Code - Updated",
  "author": "Robert C. Martin"
}
```

### 5. Delete a Book
**DELETE** `/api/books/{id}`

Response (200 OK):
```
Book deleted successfully
```

### 6. Search Books by Name
**GET** `/api/books/search/name?bookName={name}`

Example: `/api/books/search/name?bookName=Clean Code`

### 7. Search Books by Author
**GET** `/api/books/search/author?author={author}`

Example: `/api/books/search/author?author=Robert C. Martin`

## Testing with cURL

### Create a book:
```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{"bookName":"Clean Code","author":"Robert C. Martin"}'
```

### Get all books:
```bash
curl http://localhost:8080/api/books
```

### Get book by ID:
```bash
curl http://localhost:8080/api/books/1
```

### Update a book:
```bash
curl -X PUT http://localhost:8080/api/books/1 \
  -H "Content-Type: application/json" \
  -d '{"bookName":"Clean Code - Updated","author":"Robert C. Martin"}'
```

### Delete a book:
```bash
curl -X DELETE http://localhost:8080/api/books/1
```

## Testing with Postman

1. Import the endpoints into Postman
2. Set the base URL to `http://localhost:8080`
3. Use the endpoints listed above

## Project Structure

```
src/
├── main/
│   ├── java/com/example/demo/
│   │   ├── SbBookRestAppApplication.java      # Main application class
│   │   ├── controller/
│   │   │   └── BookController.java            # REST endpoints
│   │   ├── entity/
│   │   │   └── Book.java                      # JPA Entity
│   │   ├── repository/
│   │   │   └── BookRepository.java            # Data access layer
│   │   └── service/
│   │       └── BookService.java               # Business logic
│   └── resources/
│       └── application.properties              # Configuration
└── test/
    └── java/com/example/demo/
        └── SbBookRestAppApplicationTests.java  # Tests
```

## Key Improvements Made

1. **Auto-generated IDs**: Using `@GeneratedValue(strategy = GenerationType.IDENTITY)`
2. **Input Validation**: Added `@Valid` and validation annotations
3. **Complete CRUD**: All operations (Create, Read, Update, Delete)
4. **Better Error Handling**: Proper exception handling with meaningful messages
5. **RESTful URLs**: Changed to `/api/books` pattern
6. **Search Functionality**: Search by book name or author
7. **Proper HTTP Status Codes**: 200, 201, 204, 400, 404
8. **Repository Annotation**: Added `@Repository` for better component scanning

## Troubleshooting

### Database Connection Issues
- Ensure MySQL is running
- Check credentials in `application.properties`
- Verify the database `test` exists

### Port Already in Use
Change the port in `application.properties`:
```properties
server.port=8081
```

### Validation Errors
Ensure book name and author are not empty when creating/updating books.

## License

This project is open source and available under the MIT License.
