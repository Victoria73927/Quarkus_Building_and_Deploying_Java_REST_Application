# Quarkus Product REST API Demo

## Topic

Quarkus: Building and Deploying a Java REST Application

## Requirements

Java 21
Maven 3.9+
Postman (or any API testing tool)

## Run

```bash
mvn quarkus:dev or ./mvnw quarkus:dev
```

Application:

http://localhost:8080/products

## Test

```bash
mvn test
```

## Package

```bash
mvn package
```

## Features

- Quarkus REST API
- CRUD Operations
- H2 Database
- Hibernate ORM Panache
- Validation
- Unit Testing

 ## Presentation  on Quarkus: Building and Deploying a Java REST Application
 
Presentation Authors:
Victoria Macpepple
Student ID: 73927

Olukorede odeinde 
Student ID:74363

Victoria Macpepple (73927)
- Researched Quarkus framework
- Prepared presentation materials
- Developed practical examples
- Prepared architecture diagrams
- Prepared testing and deployment demonstrations
- Prepared code walkthrough

Olukorede odeinde (74363)
- Prepared presentation
- Prepared Presentation notes and text to speech
- Assisted with code
- Prepared Full youtube video


Presentation Topic:
Quarkus – Building and Deploying a Java REST Application
1. JSON Processing and API Communication
- What JSON is
- Serialization
- Deserialization
- How Quarkus converts Java objects to JSON
- How JSON requests become Java objects
- Postman request/response examples

2. Error Handling and Exception Management
- HTTP Status Codes
- 200 OK
- 201 Created
- 404 Not Found
- 500 Internal Server Error
- Validation errors
- Package mismatch issue encountered during development
- Debugging workflow

3. Testing and Postman Demonstration
- Testing GET /products
- Testing GET /products/{id}
- Testing POST /products
- Testing PUT /products/{id}
- Testing DELETE /products/{id}
- Understanding request and response bodies
- Verifying database changes

4. Cloud-Native Development and Containerisation
- What cloud-native means
- Why Quarkus is cloud-native
- Docker overview
- Understanding the Dockerfile
- Containers and portability
- Kubernetes overview
- Benefits for enterprise applications

5. Security Concepts in Quarkus
- Authentication
- Authorization
- JWT Tokens
- Securing REST APIs
- Role-based access control
- Future security improvements for the project

6. Complete Project Walkthrough
- pom.xml
- Product.java
- ProductResource.java
- application.properties
- Dockerfile
- Project structure
- Dependency overview

7. Challenges and Problem Solving
- Maven not recognised issue
- Java version compatibility
- PATH configuration
- Package declaration mismatch
- HTTP 500 errors
- Debugging process
- Lessons learned

8. Conclusion and Future Improvements
- Summary of Quarkus features demonstrated
- What was learned during the project
- Possible project enhancements
- Angular frontend integration
- PostgreSQL integration
- Authentication implementation
- Docker deployment
- Cloud deployment
- Final conclusions

 ## References
Quarkus Official Website

https://quarkus.io/
Overview of Quarkus features, performance, Kubernetes integration, and cloud-native development.

Quarkus Official Documentation

https://quarkus.io/guides/
Official guides covering REST APIs, testing, deployment, containers, and native executables.

Getting Started with Quarkus

https://quarkus.io/get-started/
Project creation, CLI setup, development mode, and live coding.

Creating Your First Application

https://quarkus.io/guides/getting-started/
Building a REST API, dependency injection, and testing.

Writing REST Services with Quarkus REST

https://quarkus.io/guides/rest/
Creating endpoints using @Path, @GET, @POST, and REST concepts.

Writing JSON REST Services

https://quarkus.io/guides/rest-json/
JSON serialization and REST service development.

Quarkus CLI Documentation

https://quarkus.io/guides/cli-tooling/
Project generation and development tooling.

 ## Links to materials
 https://quarkus.io/

https://quarkus.io/guides/

https://quarkus.io/get-started/

https://quarkus.io/guides/getting-started/

https://quarkus.io/guides/rest/

https://quarkus.io/guides/rest-json/

https://quarkus.io/guides/cli-tooling/

[1] Quarkus, "Quarkus - Supersonic Subatomic Java",
https://quarkus.io/

[2] Quarkus Documentation,
https://quarkus.io/guides/

[3] Quarkus, "Creating your first application",
https://quarkus.io/guides/getting-started/

[4] Quarkus, "Writing REST services with Quarkus REST",
https://quarkus.io/guides/rest/

[5] Quarkus, "Writing JSON REST services",
https://quarkus.io/guides/rest-json/

[6] Quarkus, "Building Quarkus apps with Quarkus CLI",
https://quarkus.io/guides/cli-tooling/