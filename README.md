Spring Boot Employee Management REST API

This project is a simple Employee Management REST API built using Spring Boot.
It allows users to manage employee records through RESTful endpoints.

The project was built as part of learning Spring Boot backend development.

Features

Create a new employee

Retrieve all employees

Retrieve employee by ID

Update employee details

Delete employee records

Pagination support

Input validation

PostgreSQL database integration

Technologies Used

Java

Spring Boot

PostgreSQL

Maven

REST APIs

Postman (for testing)

Project Structure

The project follows a layered architecture:

Controller
Service
Repository
Model

Controller handles API requests,
Service contains business logic,
Repository interacts with the database,
Model represents the employee entity.

API Endpoints
Method	Endpoint	Description
POST	/employees	Create employee
GET	/employees	Get all employees
GET	/employees/{id}	Get employee by ID
PUT	/employees/{id}	Update employee
DELETE	/employees/{id}	Delete employee
Pagination Example

Employees can be retrieved using pagination:

GET /employees?page=0&size=5

This returns employee records in smaller pages instead of loading all data at once.

Validation

The API validates employee data using annotations such as:

@NotBlank

@NotNull

@Email

This ensures correct input when creating or updating employee records.
