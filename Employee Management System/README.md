# Employee Management System

A production-ready web application built with Spring Boot, Thymeleaf, and PostgreSQL (Supabase).

## Tech Stack

- Java 17
- Spring Boot 3.2.5
- Spring Data JPA (Hibernate)
- Thymeleaf + Bootstrap 5
- PostgreSQL (Supabase)
- Maven

## Project Structure

```
src/main/java/com/ems/
├── EmployeeManagementApplication.java
├── controller/
│   ├── HomeController.java
│   └── EmployeeController.java
├── service/
│   ├── EmployeeService.java
│   └── EmployeeServiceImpl.java
├── repository/
│   └── EmployeeRepository.java
├── model/
│   └── Employee.java
├── dto/
│   └── EmployeeDTO.java
└── exception/
    ├── EmployeeNotFoundException.java
    ├── DuplicateEmailException.java
    └── GlobalExceptionHandler.java

src/main/resources/
├── application.properties
└── templates/
    ├── fragments/navbar.html
    ├── index.html
    ├── employee-list.html
    ├── add-employee.html
    ├── update-employee.html
    ├── employee-detail.html
    └── error.html
```

## Running Locally

### 1. Set environment variables

```bash
export SPRING_DATASOURCE_URL=jdbc:postgresql://<host>:<port>/<database>
export SPRING_DATASOURCE_USERNAME=your_db_user
export SPRING_DATASOURCE_PASSWORD=your_db_password
```

For Supabase, the URL format is:
```
jdbc:postgresql://db.<project-ref>.supabase.co:5432/postgres
```

### 2. Build the project

```bash
mvn clean install
```

### 3. Run the application

```bash
java -jar target/employee-management-system-1.0.0.jar
```

Visit: http://localhost:8080

## Deploying on Render

1. Push this project to a GitHub repository.
2. Go to [render.com](https://render.com) and create a new **Web Service**.
3. Connect your GitHub repo.
4. Render will auto-detect the `render.yaml` config.
5. Set the following environment variables in the Render dashboard:
   - `SPRING_DATASOURCE_URL`
   - `SPRING_DATASOURCE_USERNAME`
   - `SPRING_DATASOURCE_PASSWORD`
6. Deploy. Render will run `mvn clean install -DskipTests` and start the jar.

## Features

- View all employees in a searchable table
- Add new employees via form
- Edit existing employee details
- Delete employees with confirmation
- Search by name, ID, or department
- Duplicate email validation
- Global error handling with friendly error pages


Contributor - sai the dev