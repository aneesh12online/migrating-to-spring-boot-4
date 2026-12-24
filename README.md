# Migrating to Spring Boot 4: companion code

Code for the book *Migrating to Spring Boot 4: A Practical Upgrade Guide from Spring Boot 3.5*.

Prerequisites: JDK 21 (Java 17 is the minimum for Boot 4). Maven is included through the wrapper (`./mvnw`).

| Folder | Spring Boot | What it is | Chapters |
|---|---|---|---|
| `before/` | 3.5.16 | The Orders service before migration: MVC, JPA, Flyway, Security, Actuator, Jackson, tests (10 tests) | 1-3, all "before" listings |
| `after/` | 4.2.1 | The same service migrated: modular starters, Jackson 3, new test annotations (8 tests) | 4-19, 24-25 |
| `features/` | 4.2.1 | API versioning, HTTP service client, `@Retryable`, virtual threads, `RestTestClient` (5 tests) | 20-23 |

Run the tests of any folder:

```
cd before && ./mvnw test
cd after && ./mvnw test
cd features && ./mvnw test
```

Start the Orders service: `cd after && ./mvnw spring-boot:run`, then
`curl -u alice:alice-pw localhost:8080/orders`.

Compare the two versions with `diff -r before/src after/src`. The `after/` folder also holds extra tests and classes that illustrate Boot 4 behaviour (method security, health indicator, `RestTestClient`, spy bean); they are marked in the chapters.
Kafka, RabbitMQ, MongoDB, Elasticsearch, Batch and Spring Cloud sections of the book are explained with listings that were
**not** run here (they need external services); the book marks each one.

## More modules

| Folder | Spring Boot | What it is | Chapters |
|---|---|---|---|
| `batch/` | 4.2.1 | Spring Batch 6 job with metadata in H2 (1 test) | 12 |
| `messaging/` | 4.2.1 | Kafka producer and listener on an embedded broker, Jackson 3 JSON (1 test) | 13 |
| `reactive/` | 4.2.1 | WebFlux, `WebClient`, `@WebFluxTest` (2 tests) | 27 |

| `resourceserver/` | 4.2.1 | OAuth2 JWT resource server with scope tests (3 tests) | 15 |

Chapter 26 runs the OpenRewrite recipe on a copy of `before/`; the command is in the chapter.
