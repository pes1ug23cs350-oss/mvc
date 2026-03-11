# Student Management System

A web-based Student Management System built with **Spring Boot**, **Hibernate (JPA)**, and **H2 Database** using the **MVC Architecture**.

## Features

✅ **CRUD Operations**
- Create new student records
- Read/View all students
- Retrieve students by ID or course
- Update student information
- Delete student records

✅ **Data Validation**
- Prevents duplicate email registration
- Validates all required fields
- Ensures data integrity

✅ **Responsive UI**
- Clean and modern web interface
- Student registration form
- Real-time student list display
- Mobile-friendly design

✅ **MVC Architecture**
- **Model**: Student entity with JPA annotations
- **View**: Thymeleaf HTML templates
- **Controller**: RESTful endpoints and MVC endpoints

✅ **REST API**
- `POST /api/students` - Create student
- `GET /api/students` - Get all students
- `GET /api/students/{id}` - Get student by ID
- `GET /api/students/course/{course}` - Get students by course
- `PUT /api/students/{id}` - Update student
- `DELETE /api/students/{id}` - Delete student

## Project Structure

```
student-management-system/
│
├── src/main/java/com/studentmgmt/
│   ├── StudentManagementSystemApplication.java   (Main entry point)
│   ├── controller/
│   │   └── StudentController.java                (Handles HTTP requests)
│   ├── model/
│   │   └── Student.java                          (Entity class)
│   ├── repository/
│   │   └── StudentRepository.java                (Data access layer)
│   └── service/
│       └── StudentService.java                   (Business logic)
│
├── src/main/resources/
│   ├── application.properties                    (Configuration)
│   └── templates/
│       └── index.html                            (Web UI)
│
├── pom.xml                                       (Maven configuration)
└── README.md                                     (This file)
```

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- Any modern web browser

## Installation & Setup

### 1. Clone or Download the Project

```bash
cd path/to/project
```

### 2. Build the Project

Using Maven:

```bash
mvn clean install
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

Or, run the JAR file:

```bash
java -jar target/student-management-system-1.0.0.jar
```

### 4. Access the Application

Open your web browser and navigate to:

```
http://localhost:8080/
```

## Database Configuration

### Default (H2 In-Memory Database)

The application uses **H2 in-memory database** by default. Data persists during the application session.

To view the database console:
```
http://localhost:8080/h2-console
```

**H2 Console Credentials:**
- **JDBC URL**: `jdbc:h2:mem:studentdb`
- **User**: `sa`
- **Password**: (leave empty)

### Switch to MySQL

If you want to use **MySQL** instead:

1. Install MySQL and create database:
   ```sql
   CREATE DATABASE student_management_system;
   ```

2. Update `src/main/resources/application.properties`:
   ```properties
   # Uncomment MySQL configuration
   spring.datasource.url=jdbc:mysql://localhost:3306/student_management_system
   spring.datasource.driverClassName=com.mysql.cj.jdbc.Driver
   spring.datasource.username=root
   spring.datasource.password=your_password
   spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
   ```

3. Comment out or remove H2 configuration

4. Run the application

## Usage

### 1. Register a Student

1. Fill in the **Registration Form** with:
   - **Student Name** (required)
   - **Email** (required, must be unique)
   - **Course** (required, select from dropdown)

2. Click **Register Student** button

3. The form will clear and the new student will appear in the table below

### 2. View All Students

- All registered students are displayed in the **Student List Table**
- Table shows: ID, Name, Email, and Course
- List updates automatically after each registration

### 3. Submit Error Handling

- ❌ If email already exists: "Email already registered!" error message
- ❌ If required fields are empty: Form validation prevents submission
- ✅ Successful registration: Automatic form clear and page refresh

## API Examples

### Create Student (POST)

```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "course": "Computer Science"
  }'
```

### Get All Students (GET)

```bash
curl http://localhost:8080/api/students
```

### Get Students by Course (GET)

```bash
curl http://localhost:8080/api/students/course/Computer%20Science
```

### Update Student (PUT)

```bash
curl -X PUT http://localhost:8080/api/students/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Jane Doe",
    "email": "jane@example.com",
    "course": "Information Technology"
  }'
```

### Delete Student (DELETE)

```bash
curl -X DELETE http://localhost:8080/api/students/1
```

## Technologies Used

| Technology | Version | Purpose |
|---|---|---|
| Spring Boot | 3.0.0 | Web framework |
| Spring Data JPA | 3.0.0 | ORM framework |
| Hibernate | (Latest) | JPA implementation |
| H2 Database | (Latest) | In-memory database |
| MySQL Connector | 8.0.33 | MySQL driver |
| Thymeleaf | (Latest) | Template engine |
| Lombok | (Latest) | Code generation |
| Maven | 3.6+ | Build tool |

## Testing

### Test Data

When you first run the application, you can add test students:

1. **Student 1**
   - Name: Alice Johnson
   - Email: alice@example.com
   - Course: Computer Science

2. **Student 2**
   - Name: Bob Smith
   - Email: bob@example.com
   - Course: Information Technology

3. **Student 3**
   - Name: Carol White
   - Email: carol@example.com
   - Course: Electronics

## Troubleshooting

### Port Already in Use

If port 8080 is already in use, change it in `application.properties`:

```properties
server.port=8081
```

Then access: `http://localhost:8081/`

### Database Connection Error

- Ensure MySQL is running (if using MySQL)
- Verify database credentials in `application.properties`
- Check firewall settings

### Dependencies Not Found

Run Maven clean:

```bash
mvn clean
mvn install
```

## MVC Architecture Compliance

✅ **Model Layer**
- `Student.java` - Entity with JPA annotations
- Represents student records with attributes: id, name, email, course

✅ **View Layer**
- `index.html` - Thymeleaf template
- Registration form and student list display
- Responsive and user-friendly UI

✅ **Controller Layer**
- `StudentController.java` - Handles all HTTP requests
- Validates input data
- Interacts with service layer

✅ **Service Layer**
- `StudentService.java` - Contains business logic
- Validates duplicate emails
- Coordinates with repository

✅ **Repository Layer**
- `StudentRepository.java` - Data access interface
- JPA repository for CRUD operations
- Custom query methods

## Features Summary

| Requirement | Status | Details |
|---|---|---|
| Home Page (Main Screen) | ✅ | Registration form + Student list |
| Registration Form | ✅ | Name, Email, Course fields with validation |
| Submit Button | ✅ | Stores data and refreshes page |
| Student List Table | ✅ | Auto-updated after each insert |
| Model (Student) | ✅ | Entity with auto-generated ID |
| CRUD Operations | ✅ | Create, Read, Update, Delete |
| View (UI) | ✅ | Professional HTML form and table |
| Controller | ✅ | RESTful endpoints + MVC endpoints |
| Service Layer | ✅ | Business logic + duplicate prevention |
| Data Persistence | ✅ | H2/MySQL database integration |
| MVC Structure | ✅ | Follows standard Spring Boot architecture |

## Future Enhancements

- [ ] Add authentication/authorization
- [ ] Add student search/filter functionality
- [ ] Add edit student feature
- [ ] Add pagination for large datasets
- [ ] Add export to CSV/PDF
- [ ] Add input validation feedback
- [ ] Add student image upload
- [ ] Add email verification

## License

This is an educational project for OOAD Lab.

## Support

For issues or questions, refer to the Spring Boot documentation:
- [Spring Boot Official Docs](https://spring.io/projects/spring-boot)
- [Spring Data JPA Docs](https://spring.io/projects/spring-data-jpa)
- [Hibernate Documentation](https://hibernate.org/)

---

**Created on**: March 11, 2026
**Project**: Student Management System
**Course**: Object-Oriented Analysis and Design (OOAD) Lab 6
