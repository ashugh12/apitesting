# User Service API

A Spring Boot REST API application for managing user information with comprehensive user profile management capabilities.

## Table of Contents

- [Prerequisites](#prerequisites)
- [Database Setup](#database-setup)
- [Configuration](#configuration)
- [How to Run](#how-to-run)
- [API Endpoints](#api-endpoints)
- [Example Requests](#example-requests)

## Prerequisites

Before running this application, ensure you have the following installed:

- **Java 21** or higher
- **Maven 3.6+**
- **MySQL 5.7+** or MySQL 8.0+
- **Git** (optional)

## Database Setup

1. Make sure MySQL is running on your local machine
2. Execute the SQL script to create the database and table:

```bash
mysql -u root -p < script.sql
```

Or manually run the SQL commands from `script.sql`:

```sql
CREATE DATABASE user_service CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE user_service;

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    email VARCHAR(255) NOT NULL UNIQUE,
    primary_mobile VARCHAR(20) NOT NULL UNIQUE,
    secondary_mobile VARCHAR(20),
    aadhaar VARCHAR(20) NOT NULL UNIQUE,
    pan VARCHAR(20) NOT NULL UNIQUE,
    date_of_birth DATE,
    place_of_birth VARCHAR(255),
    current_address TEXT,
    permanent_address TEXT,
    is_deleted BOOLEAN DEFAULT FALSE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
```

## Configuration

Update the database credentials in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/user_service
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

**Note:** The default configuration expects:
- MySQL running on `localhost:3306`
- Database name: `user_service`
- Username: `root`
- Server port: `9090`

## How to Run

### Option 1: Using Maven

```bash
mvn clean install
mvn spring-boot:run
```

The application will start on **http://localhost:9090**

## API Endpoints

All endpoints are prefixed with `/users`

### 1. Check Endpoint

**GET** `/users`

**Description:** Simple health check endpoint to verify that the user service is running.

**Response:**
```
User endpoint is working! Hurrah Ashutosh.
```

**Example:**
```bash
curl http://localhost:9090/users
```

---

### 2. Create User

**POST** `/users/createUser`

**Description:** Creates a new user in the system. Accepts a complete user object with all required fields. The system will automatically set `created_at` and `updated_at` timestamps.

**Request Body:**
```json
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "primaryMobile": "9876543210",
  "secondaryMobile": "9876543211",
  "aadhaar": "123456789012",
  "pan": "ABCDE1234F",
  "dateOfBirth": "1990-01-15",
  "placeOfBirth": "Mumbai",
  "currentAddress": "123 Main Street, Mumbai, Maharashtra",
  "permanentAddress": "123 Main Street, Mumbai, Maharashtra"
}
```

**Response:** Returns the created user object with generated ID and timestamps.

**Example:**
```bash
curl -X POST http://localhost:9090/users/createUser \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john.doe@example.com",
    "primaryMobile": "9876543210",
    "secondaryMobile": "9876543211",
    "aadhaar": "123456789012",
    "pan": "ABCDE1234F",
    "dateOfBirth": "1990-01-15",
    "placeOfBirth": "Mumbai",
    "currentAddress": "123 Main Street, Mumbai",
    "permanentAddress": "123 Main Street, Mumbai"
  }'
```

**Required Fields:**
- `email` (must be unique)
- `primaryMobile` (must be unique)
- `aadhaar` (must be unique)
- `pan` (must be unique)

---

### 3. Get All Users

**GET** `/users/details`

**Description:** Retrieves a list of all users in the system. Returns an array of user objects with all their details.

**Response:** Returns an array of user objects.

**Example:**
```bash
curl http://localhost:9090/users/details
```

**Response Example:**
```json
[
  {
    "id": 1,
    "name": "John Doe",
    "email": "john.doe@example.com",
    "primaryMobile": "9876543210",
    "secondaryMobile": "9876543211",
    "aadhaar": "123456789012",
    "pan": "ABCDE1234F",
    "dateOfBirth": "1990-01-15",
    "placeOfBirth": "Mumbai",
    "currentAddress": "123 Main Street, Mumbai",
    "permanentAddress": "123 Main Street, Mumbai",
    "isDeleted": false,
    "createdAt": "2024-01-15T10:30:00",
    "updatedAt": "2024-01-15T10:30:00"
  }
]
```

---

### 4. Update User

**PUT** `/users/updateUser`

**Description:** Updates specific fields of an existing user. This endpoint allows partial updates by specifying only the fields that need to be changed. You provide the user ID and a list of field-value pairs to update.

**Request Body:**
```json
{
  "id": 1,
  "updates": [
    {
      "field": "name",
      "value": "Jane Doe"
    },
    {
      "field": "current_address",
      "value": "456 New Street, Delhi"
    }
  ]
}
```

**Supported Fields for Update:**
- `name`
- `email`
- `primary_mobile`
- `secondary_mobile`
- `aadhaar`
- `pan`
- `place_of_birth`
- `current_address`
- `permanent_address`

**Response:** Returns the updated user object.

**Example:**
```bash
curl -X PUT http://localhost:9090/users/updateUser \
  -H "Content-Type: application/json" \
  -d '{
    "id": 1,
    "updates": [
      {
        "field": "name",
        "value": "Jane Doe"
      },
      {
        "field": "current_address",
        "value": "456 New Street, Delhi"
      }
    ]
  }'
```

**Note:** If an invalid user ID is provided, the API will return an error.

---

## Example Requests

### Complete Workflow Example

1. **Create a user:**
```bash
curl -X POST http://localhost:9090/users/createUser \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Ashutosh Kumar",
    "email": "ashutosh@example.com",
    "primaryMobile": "9876543210",
    "aadhaar": "123456789012",
    "pan": "ABCDE1234F"
  }'
```

2. **Get all users:**
```bash
curl http://localhost:9090/users/details
```

3. **Update user fields:**
```bash
curl -X PUT http://localhost:9090/users/updateUser \
  -H "Content-Type: application/json" \
  -d '{
    "id": 1,
    "updates": [
      {"field": "name", "value": "Ashutosh Kumar Updated"},
      {"field": "place_of_birth", "value": "Delhi"}
    ]
  }'
```

## Technology Stack

- **Spring Boot 4.0.0**
- **Java 21**
- **MySQL**
- **Spring Data JPA**
- **Spring Web MVC**
- **Lombok**

## Project Structure

```
src/
├── main/
│   ├── java/com/example/demo/
│   │   ├── controller/     # REST API endpoints
│   │   ├── entity/         # User entity model
│   │   ├── repository/     # Data access layer
│   │   ├── services/       # Business logic
│   │   └── dto/            # Data Transfer Objects
│   └── resources/
│       └── application.properties  # Configuration
└── test/
```

## Notes

- The application uses `spring.jpa.hibernate.ddl-auto=update`, which automatically updates the database schema on startup
- All timestamps are automatically managed by the application
- Unique constraints are enforced on `email`, `primary_mobile`, `aadhaar`, and `pan` fields
- The server runs on port `9090` by default

