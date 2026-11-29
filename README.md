Todo REST API

A RESTful Todo application developed using Java, Spring Boot, Spring Data JPA, and Oracle Database.

This project demonstrates backend development concepts, REST API design, database integration, and layered architecture using Spring Boot.

🚀 Technologies Used

* Java 22
* Spring Boot 4.1.3
* Spring Data JPA
* Hibernate
* Oracle Database 23ai
* Maven
* Postman
* Git & GitHub

✨ Features

* Create a Todo
* Retrieve all Todos
* Retrieve a Todo by ID
* Update an existing Todo
* Delete a Todo by ID
* Persist data in Oracle Database
* Handle HTTP responses using ResponseEntity

🏗️ Project Architecture

The application follows a layered architecture:

Postman
|
v
TodoController
|
v
TodoService
|
v
TodoRepository
|
v
Oracle Database

Package Structure

src/main/java/dev/vladi/
│
├── entity/
│     └── Todo.java
│
├── TodoApplication.java
├── TodoController.java
├── TodoService.java
└── TodoRepository.java

🔗 REST API Endpoints

Base URL:

http://localhost:8080/todo

HTTP Method	Endpoint	Description
POST	/create	Create a new Todo
GET	/	Retrieve all Todos
GET	/{id}	Retrieve a Todo by ID
PUT	/	Update an existing Todo
DELETE	/{id}	Delete a Todo by ID

1. Create Todo

POST /todo/create

Request Body:

{
"title": "Learn Spring Boot",
"description": "Study REST API development",
"isCompleted": false
}

2. Get All Todos

GET /todo

Retrieves all Todo records from the database.

3. Get Todo By ID

GET /todo/{id}

Example:

GET /todo/102

4. Update Todo

PUT /todo

Request Body:

{
"id": 102,
"title": "Learn Spring Boot",
"description": "Complete REST API development",
"isCompleted": true
}

5. Delete Todo

DELETE /todo/{id}

Example:

DELETE /todo/102

⚙️ Database Configuration

This project uses Oracle Database.

Configure your database connection in:

src/main/resources/application.properties

Example configuration:

spring.datasource.url=jdbc:oracle:thin:@localhost:1521/FREEPDB1
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=oracle.jdbc.OracleDriver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

Set DB_USERNAME and DB_PASSWORD as environment variables before running the application.

▶️ How to Run

1. Clone the repository:

git clone https://github.com/vladimirjames/Todo-REST-API.git

2. Navigate to the project directory:

cd Todo-REST-API

3. Configure your Oracle database credentials.
4. Run the application from IntelliJ IDEA or using Maven:

mvn spring-boot:run

5. Test the REST APIs using Postman.

The application runs at:

http://localhost:8080

📚 Concepts Learned

* RESTful API development
* Spring MVC annotations
* Dependency Injection
* Inversion of Control (IoC)
* Layered architecture
* Spring Data JPA
* Hibernate ORM
* Entity mapping
* CRUD operations
* HTTP methods and status codes
* Oracle database integration

👨‍💻 Author

Vladimir James

Java Backend Developer | BE Computer Science and Engineering

GitHub: https://github.com/vladimirjames

⸻

This project is part of my journey in learning Java backend development and building practical applications using Spring Boot.