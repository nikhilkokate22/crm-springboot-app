# Mini CRM Backend Application

A production-ready REST API for Customer Relationship Management (CRM) built with Spring Boot 3.4.10, featuring JWT authentication, MySQL persistence, comprehensive error handling, and API documentation.

## Features

✅ **User Authentication & Authorization**
- JWT token-based authentication (HS512, 1-hour expiration)
- User registration and login endpoints
- BCrypt password hashing
- Role-based access control (ROLE_USER, ROLE_ADMIN)

✅ **Customer Management**
- Full CRUD operations for customers
- Search and filter capabilities
- Audit fields (createdAt, updatedAt)

✅ **Lead Management**
- Full CRUD operations for leads
- Lead-to-Customer conversion feature
- Track lead status (New, Contacted, Converted)

✅ **Enterprise Features**
- Spring Security with stateless JWT authentication
- Global exception handling with meaningful error messages
- Input validation with detailed error feedback
- Database migrations with Flyway
- API documentation with Swagger/OpenAPI
- Comprehensive unit and integration tests

---

## Technology Stack

| Technology | Version | Purpose |
|-----------|---------|---------|
| Java | 17 | Programming language |
| Spring Boot | 3.4.10 | Web framework |
| Spring Security | Latest | Authentication/Authorization |
| Spring Data JPA | Latest | Data persistence |
| MySQL | 8.0+ | Database |
| Flyway | 10.20.1 | Database migrations |
| JWT (JJWT) | 0.11.5 | Token generation/validation |
| ModelMapper | 3.1.1 | DTO mapping |
| Springdoc OpenAPI | 2.2.0 | Swagger UI documentation |
| Lombok | 1.18.40 | Boilerplate reduction |
| JUnit 5 & Mockito | Latest | Testing |

---

## Prerequisites

- **Java 17 or higher** → [Download](https://www.oracle.com/java/technologies/downloads/)
- **MySQL 8.0 or higher** → [Download](https://dev.mysql.com/downloads/mysql/)
- **Maven 3.8+** (included: Maven Wrapper)
- **Git** → [Download](https://git-scm.com/)
- **Postman** (optional, for API testing) → [Download](https://www.postman.com/)

---

## Quick Start

### 1. Clone & Navigate
```bash
cd c:\Users\Nikhil\Desktop\crm_backend_app
```

### 2. Create MySQL Database
```sql
-- Open MySQL CLI or MySQL Workbench
CREATE DATABASE IF NOT EXISTS crmspringbootapp;
```

### 3. Configure Database Credentials
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

### 4. Build the Project
```bash
# Windows
mvnw.cmd clean package -DskipTests

# Mac/Linux
./mvnw clean package -DskipTests
```

### 5. Run the Application
```bash
# Windows
mvnw.cmd spring-boot:run

# Mac/Linux
./mvnw spring-boot:run
```

**Application starts on:** `http://localhost:8080`

---

## Docker Setup (Optional)

Run the entire application with MySQL in Docker:

```bash
docker-compose up -d
```

**Application will be available at:** `http://localhost:8080`

Containers:
- `crm-backend`: Spring Boot app (port 8080)
- `crm-mysql`: MySQL database (port 3306)

Stop containers:
```bash
docker-compose down
```

---

## API Documentation

This project does not include an embedded Swagger UI by default. Use the example requests below or import the provided Postman collection (`postman_collection.json`) to explore the API.

---

## API Endpoints Overview

### Authentication Endpoints
| Method | Endpoint | Auth | Description |
|--------|----------|------|-------------|
| POST | `/api/auth/register` | ❌ | Register new user |
| POST | `/api/auth/login` | ❌ | Login & get JWT token |

### Customer Endpoints
| Method | Endpoint | Auth | Description |
|--------|----------|------|-------------|
| GET | `/api/customers` | ✅ | Get all customers |
| GET | `/api/customers/{id}` | ✅ | Get customer by ID |
| POST | `/api/customers` | ✅ | Create new customer |
| PUT | `/api/customers/{id}` | ✅ | Update customer |
| DELETE | `/api/customers/{id}` | ✅ | Delete customer |

### Lead Endpoints
| Method | Endpoint | Auth | Description |
|--------|----------|------|-------------|
| GET | `/api/leads` | ✅ | Get all leads |
| GET | `/api/leads/{id}` | ✅ | Get lead by ID |
| POST | `/api/leads` | ✅ | Create new lead |
| PUT | `/api/leads/{id}` | ✅ | Update lead |
| DELETE | `/api/leads/{id}` | ✅ | Delete lead |
| POST | `/api/leads/{id}/convert` | ✅ | Convert lead to customer |

---

## Testing

### Run All Tests
```bash
# Windows
mvnw.cmd test

# Mac/Linux
./mvnw test
```

### Run Specific Test Class
```bash
# Windows
mvnw.cmd test -Dtest=CustomerServiceTest

# Mac/Linux
./mvnw test -Dtest=CustomerServiceTest
```

### Test Coverage
```bash
# Windows
mvnw.cmd clean test jacoco:report

# Mac/Linux
./mvnw clean test jacoco:report
```

Test coverage report: `target/site/jacoco/index.html`

---

## Example API Requests

### 1. Register User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","password":"Test@123"}'
```

**Response:**
```json
{
  "id": 1,
  "username": "testuser"
}
```

---

### 2. Login (Get JWT Token)
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","password":"Test@123"}'
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "username": "testuser",
  "userId": 1
}
```

---

### 3. Create Customer
```bash
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "phone": "9876543210",
    "company": "Acme Corp",
    "status": "Active"
  }'
```

---

### 4. Get All Customers
```bash
curl -X GET http://localhost:8080/api/customers \
  -H "Authorization: Bearer YOUR_TOKEN"
```

---

### 5. Create Lead
```bash
curl -X POST http://localhost:8080/api/leads \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -d '{
    "name": "Jane Smith",
    "email": "jane@example.com",
    "status": "New",
    "customerId": null
  }'
```

---

### 6. Convert Lead to Customer
```bash
curl -X POST http://localhost:8080/api/leads/1/convert \
  -H "Authorization: Bearer YOUR_TOKEN"
```

---

## Authentication Flow

1. **Register** → `POST /api/auth/register`
   - Returns: User ID and username

2. **Login** → `POST /api/auth/login`
   - Returns: JWT token (valid for 1 hour)

3. **Use Token** → Add to request header:
   ```
   Authorization: Bearer <YOUR_TOKEN>
   ```

4. **Token Expiry** → After 1 hour, login again to get new token

---

## Error Handling

### Common Error Responses

**400 Bad Request** (Validation Error)
```json
{
  "timestamp": "2025-11-21T10:30:00.000+05:30",
  "status": 400,
  "message": "Validation failed",
  "errors": {
    "email": "must be a well-formed email address",
    "name": "must not be blank"
  }
}
```

**401 Unauthorized** (Invalid/Missing Token)
```json
{
  "error": "Unauthorized - Invalid or missing token"
}
```

**404 Not Found** (Resource doesn't exist)
```json
{
  "timestamp": "2025-11-21T10:30:00.000+05:30",
  "status": 404,
  "message": "Customer not found",
  "path": "/api/customers/999"
}
```

**409 Conflict** (Duplicate username)
```json
{
  "message": "username already exists"
}
```

---

## Project Structure

```
crm_backend_app/
├── src/main/java/com/mini_crm/
│   ├── CrmBackendAppApplication.java
│   ├── config/
│   │   ├── AppConfig.java              # ModelMapper & PasswordEncoder beans
│   ├── controller/
│   │   ├── AuthController.java         # Auth endpoints
│   │   ├── CustomerController.java     # Customer CRUD endpoints
│   │   ├── LeadController.java         # Lead CRUD endpoints
│   ├── service/
│   │   ├── CustomerService.java        # Customer business logic
│   │   ├── LeadService.java            # Lead business logic
│   │   └── impl/
│   │       ├── CustomerServiceImpl.java
│   │       └── LeadServiceImpl.java
│   ├── repository/
│   │   ├── UserRepo.java
│   │   ├── CustomerRepo.java
│   │   └── LeadRepo.java
│   ├── entity/
│   │   ├── User.java
│   │   ├── Customer.java
│   │   └── Lead.java
│   ├── dto/
│   │   ├── CustomerDTO.java
│   │   ├── LeadDTO.java
│   │   └── LoginRequest.java
│   ├── security/
│   │   ├── SecurityConfig.java
│   │   ├── JwtUtils.java
│   │   ├── JwtAuthenticationFilter.java
│   │   └── CustomUserDetailsService.java
│   └── exception/
│       └── GlobalExceptionHandler.java
├── src/main/resources/
│   ├── application.properties           # Configuration
│   └── db/migration/
│       └── V1__init.sql                 # Database schema
├── src/test/java/com/mini_crm/
│   ├── CustomerServiceTest.java
│   ├── CustomerControllerTest.java
│   └── ...
├── pom.xml                              # Maven configuration
├── docker-compose.yml                   # Docker setup
├── README.md                            # This file
└── postman_collection.json              # Postman collection
```

---

## Database Schema

---

## Run & Test with Postman (Quick)

 - Build the project and run the app (from project root):

   - Build (Windows):
     ```powershell
     .\mvnw.cmd clean package -DskipTests
     ```

   - Run (either):
     ```powershell
     # Run with Maven (foreground)
     .\mvnw.cmd spring-boot:run

     # Or run the packed JAR (background job in PowerShell)
     Start-Job -ScriptBlock { cd C:\Users\Nikhil\Desktop\crm_backend_app; java -jar .\target\crm_backend_app-0.0.1-SNAPSHOT.jar > app_run.log 2>&1 }
     ```

 - Default base URL: `http://localhost:8080`

 - Seeded demo users (from migrations) — use these to log in:
   - **username:** `demo_user`  **password:** `password`
   - **username:** `sales_manager`  **password:** `password`
   - **username:** `customer_support`  **password:** `password`

 - Example Postman / curl flow:

   1) Login to get a JWT token

      POST http://localhost:8080/api/auth/login
      Headers: `Content-Type: application/json`
      Body (raw JSON):
      ```json
      { "username": "demo_user", "password": "password" }
      ```

      Response contains `token` field. Copy this value for Authorization.

   2) Use the token in Postman: set header `Authorization: Bearer <token>` for protected endpoints.

   3) Fetch customers

      GET http://localhost:8080/api/customers
      Headers: `Authorization: Bearer <token>`

   4) Fetch leads

      GET http://localhost:8080/api/leads
      Headers: `Authorization: Bearer <token>`

   5) Create a customer (example)

      POST http://localhost:8080/api/customers
      Headers: `Content-Type: application/json`, `Authorization: Bearer <token>`
      Body:
      ```json
      {
        "name": "Acme Test",
        "email": "test@acme.com",
        "phone": "1234567890",
        "company": "Acme",
        "status": "Active"
      }
      ```

Notes:
 - If you use Docker (`docker-compose up -d`), make sure MySQL container is healthy before starting the app.
 - The `app_run.log` file (when running as background job) contains application logs.

### Users Table
```sql
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50),
    enabled BOOLEAN DEFAULT true
);
```

### Customers Table
```sql
CREATE TABLE customers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    phone VARCHAR(20),
    company VARCHAR(100),
    status VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

### Leads Table
```sql
CREATE TABLE leads (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    status VARCHAR(50),
    customer_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (customer_id) REFERENCES customers(id)
);
```

---

## Configuration

### application.properties

```properties
# Database
spring.datasource.url=jdbc:mysql://localhost:3306/crmspringbootapp
spring.datasource.username=root
spring.datasource.password=your_password

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

# JWT
jwt.secret=your_secure_secret_key_at_least_64_characters_long
jwt.expiration=3600000

# Server
server.port=8080

# Logging
logging.level.root=INFO
logging.level.com.mini_crm=DEBUG
```

---

## Deployment

### Option 1: JAR File
```bash
# Build
mvnw.cmd clean package

# Run
java -jar target/crm_backend_app-0.0.1-SNAPSHOT.jar
```

### Option 2: Docker
```bash
# Build image
docker build -t crm-backend:1.0 .

# Run container
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://host:3306/crmspringbootapp \
  -e SPRING_DATASOURCE_USERNAME=root \
  -e SPRING_DATASOURCE_PASSWORD=password \
  crm-backend:1.0
```

### Option 3: Docker Compose (Recommended)
```bash
docker-compose up -d
```

---

## Troubleshooting

### Issue: Database Connection Failed
**Solution:**
1. Verify MySQL is running: `mysql -u root -p`
2. Check database exists: `SHOW DATABASES;`
3. Update credentials in `application.properties`

### Issue: JWT Token Invalid
**Solution:**
1. Token may be expired (1-hour expiration)
2. Login again to get a new token
3. Ensure token is in correct format: `Bearer <TOKEN>`

### Issue: Port 8080 Already in Use
**Solution:**
1. Kill process: `netstat -ano | findstr :8080` (Windows)
2. Or change port in `application.properties`: `server.port=8081`

### Issue: Validation Error on Request
**Solution:**
1. Check request body matches DTO requirements
2. Email must be valid format: `user@domain.com`
3. Required fields: name, email, status

---

## Contributing

1. Fork the repository
2. Create feature branch: `git checkout -b feature/new-feature`
3. Commit changes: `git commit -am 'Add new feature'`
4. Push to branch: `git push origin feature/new-feature`
5. Submit pull request

---

## License

MIT License - See LICENSE file for details

---

## Support

For issues, questions, or suggestions:
- Open an issue on GitHub
- Email: support@minicrm.com
- Documentation: See `/docs` folder

---

## Changelog

### v1.0.0 (2025-11-21)
- Initial release
- User authentication with JWT
- Customer CRUD operations
- Lead CRUD operations with conversion
- Swagger API documentation
- Docker support
- Comprehensive error handling
- Unit and integration tests

---

**Last Updated:** November 21, 2025  
**Status:** Production Ready ✅
