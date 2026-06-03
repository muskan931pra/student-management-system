#Student Management System
A complete REST API built with SpringBoot for managing students, courses and departments.

## Tech Stack
- Java 21
- Spring Boot 3.x
- MySQL
- Spring Security + JWT
- Spring Data JPA + Hibernate
- Maven

## Features
- JWT Authentication
- Role Based Access (Admin/User)
- Student CRUD with Pagination
- Course Management
- Department Management
- DTO Pattern
- Global Exception Handling
- Input Validation
- Custom Queries
- Unit Tests

## Project Structure
src/
├── controller/    → REST endpoints
├── service/       → Business logic
├── repository/    → Database operations
├── model/         → Entity classes
├── dto/           → Data Transfer Objects
├── security/      → JWT + Spring Security
└── exception/     → Exception handling

#Setup & Installation
1. Clone repository
```bash
git clone https://github.com/muskan931pra/student-management-system.git
```
2. Create MySQL database
```sql
CREATE DATABASE studentdb;
```
3. Copy properties file
```bash
cp src/main/resources/application.properties.example
   src/main/resources/application.properties
```
4. Update credentials in application.properties
5. Run DemoApplication.java!

## API Endpoints

### Auth (Public)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /auth/register | Register user |
| POST | /auth/login | Login + get token |

### Students (Protected)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /students | Get all (paginated) |
| GET | /students/{id} | Get by id |
| GET | /students/search/paginated | Search |
| POST | /students | Add (ADMIN) |
| PUT | /students/{id} | Update (ADMIN) |
| DELETE | /students/{id} | Delete (ADMIN) |

### Courses
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /courses | Get all courses |
| GET | /courses/{id} | Get by id |
| GET | /students/{id}/courses | Student courses |
| POST | /students/{id}/courses | Add course |
| PUT | /courses/{id} | Update (ADMIN) |
| DELETE | /courses/{id} | Delete (ADMIN) |

### Departments
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /departments | Get all |
| GET | /departments/{id} | Get by id |
| GET | /departments/{id}/students | Dept students |
| POST | /departments | Add (ADMIN) |
| PUT | /departments/{id} | Update (ADMIN) |
| DELETE | /departments/{id} | Delete (ADMIN) |

## Security
- JWT Token based authentication
- BCrypt password encryption
- Role based access control
  - ADMIN → full access
  - USER → read only
 
## Testing
- Unit tests with JUnit 5
- Mockito for mocking
