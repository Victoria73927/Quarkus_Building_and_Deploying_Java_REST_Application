# Quarkus Product REST API Demo

## Topic

**Quarkus: Building and Deploying a Java REST Application**

Team Project – IT, Vistula University, December 2026

## Authors

| Name | Student ID |
|---|---|
| Victoria Macpepple | 73927 |
| Olukorede Odeinde | 74363 |

## Links

- **Presentation video (YouTube):** https://youtu.be/V21_IxbSudU
- **Presentation (pptx):** [Quarkus_Product_REST_API_73927_74363.pptx](Quarkus_Product_REST_API_73927_74363.pptx)
- **Repository (Victoria Macpepple, 73927):** https://github.com/Victoria73927/Quarkus_Building_and_Deploying_Java_REST_Application
- **Repository fork (Olukorede Odeinde, 74363):** https://github.com/vistula-team-project-74363/Quarkus_Building_and_Deploying_Java_REST_Application

## Contributions

**Victoria Macpepple (73927)**
- Researched the Quarkus framework
- Developed the Product REST API project and practical examples
- Prepared presentation materials and the narration script
- Prepared architecture diagrams
- Prepared testing and deployment demonstrations (Postman screenshots)
- Prepared the code walkthrough

**Olukorede Odeinde (74363)**
- Prepared the final presentation slides
- Prepared the presentation notes and the text-to-speech narration
- Assisted with the code
- Produced and published the full YouTube video

## Contents of the presentation (video timestamps)

| Time | Section |
|---|---|
| 0:00:00 | Introduction and the Product REST API project |
| 0:03:37 | Quarkus architecture: request lifecycle, build-time optimisation, CDI, Panache, transactions, RESTEasy Reactive, Dev Mode |
| 0:14:00 | Jakarta REST and HTTP methods: REST, HTTP, GET, POST, PUT, DELETE, status codes, media types |
| 0:23:52 | Panache ORM and database persistence: ORM, Hibernate, entities, PanacheEntity, dirty checking, persistence context |
| 0:32:39 | CDI and dependency injection: inversion of control, beans, scopes, service layer, loose coupling, testing |
| 0:42:23 | Dev Mode and development experience: live reload, continuous testing, Maven and pom.xml, native compilation |
| 0:53:13 | JSON processing and API communication: serialization, deserialization, JSON arrays, media types |
| 1:02:48 | Error handling: 200, 201, 400, 404 and 500 status codes, the package mismatch error, stack traces, debugging workflow |
| 1:13:35 | Testing and Postman demonstration: Tests 1–8 (GET, POST, GET by ID, PUT, DELETE and verification), invalid input |
| 1:23:13 | Cloud-native development, Docker and deployment: containers, the Dockerfile, port mapping, Kubernetes, cloud providers |
| 1:34:28 | Project walkthrough: Product.java, ProductResource.java, application.properties, pom.xml, Dockerfile, target, README |
| 1:45:06 | Challenges and problem solving: Maven PATH, Java version, package declaration mismatch, HTTP errors |
| 1:55:57 | Conclusion and future improvements: Angular frontend, validation, security (JWT, roles), PostgreSQL, Docker and cloud deployment |

## Requirements

- Java 21
- Maven 3.9+
- Postman (or any API testing tool)

## Run

```bash
mvn quarkus:dev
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
- CRUD operations
- H2 database
- Hibernate ORM Panache
- Validation
- Unit testing

## References

[1] Quarkus, "Quarkus – Supersonic Subatomic Java", https://quarkus.io/ – overview of Quarkus features, performance, Kubernetes integration and cloud-native development.

[2] Quarkus Documentation, https://quarkus.io/guides/ – official guides covering REST APIs, testing, deployment, containers and native executables.

[3] Quarkus, "Get started", https://quarkus.io/get-started/ – project creation, CLI setup, development mode and live coding.

[4] Quarkus, "Creating your first application", https://quarkus.io/guides/getting-started/ – building a REST API, dependency injection and testing.

[5] Quarkus, "Writing REST services with Quarkus REST", https://quarkus.io/guides/rest/ – creating endpoints using @Path, @GET, @POST and REST concepts.

[6] Quarkus, "Writing JSON REST services", https://quarkus.io/guides/rest-json/ – JSON serialization and REST service development.

[7] Quarkus, "Building Quarkus apps with Quarkus CLI", https://quarkus.io/guides/cli-tooling/ – project generation and development tooling.
