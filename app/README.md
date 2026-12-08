# app

The one runnable Spring Boot application (Java 17, Spring Boot 3, Maven). It boots the business modules together: PL today, GL, IV and FA as they arrive. It owns the entry point `com.accounting.AccountingApplication`, the configuration, the Liquibase master changelog and the OpenAPI bean. RP and security are separate services and are not part of it.

## Build and test

From the repository root, build and test the whole reactor (utilities, `pl`, `app`):

```bash
JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn clean verify
```

The app's tests check the module boundaries (ArchUnit), the PL changeset identity in `DATABASECHANGELOG` and the Swagger switches. An exported `SPRING_PROFILES_ACTIVE`, `SPRING_DATASOURCE_*` or `SPRINGDOC_*` environment variable overrides the settings these tests rely on, so unset it first.

## Run locally without MySQL

Build the jar with H2 inside, then start it with the `in-memory` Spring profile:

```bash
JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -Pin-memory -DskipTests clean package
java -jar app/target/app-0.0.1-SNAPSHOT.jar --spring.profiles.active=in-memory
```

`-Pin-memory` is the Maven profile that puts H2 into the jar; `--spring.profiles.active=in-memory` selects the H2 datasource. Both are needed. Keep `clean`: without it an earlier jar built without the profile can stay in place and has no H2.

Liquibase creates the tables at startup and the API listens on port 8080, for example `GET http://localhost:8080/api/pl/v1/position`. Data is lost at restart. There is no H2 console and no seed data.

### API documentation (Swagger)

Under the `in-memory` profile only, Swagger UI is at http://localhost:8080/swagger-ui.html (it redirects to `/swagger-ui/index.html`) and the OpenAPI JSON is at http://localhost:8080/v3/api-docs, titled `PL API`. Both are off in the default MySQL startup.

## Configuration

Without the `in-memory` profile the app uses MySQL 8 and reads these environment variables (`src/main/resources/application.yaml`):

| Variable         | Default                          |
| ---------------- | -------------------------------- |
| `PL_DB_URL`      | `jdbc:mysql://localhost:3306/pl` |
| `PL_DB_USERNAME` | `root`                           |
| `PL_DB_PASSWORD` | empty                            |

Liquibase applies `src/main/resources/db/changelog/master.yaml` at startup, so the database named in `PL_DB_URL` must exist and be reachable. The `PL_DB_*` names, `spring.application.name: pl` and the `PL API` title are app-wide settings that still carry PL names; they are renamed when the second business module lands (tech debt TD-1, HT-20).

No Dockerfile or Docker Compose file exists yet.

## Documentation

- HLD: [System Overview](../docs/Target%20Architecture%20%28HLD%29/v1/System%20Overview.md)
- LLD: [App overview](../docs/System%20Architecture%20%28LLD%29/app/00.%20Overview.md), [PL overview](../docs/System%20Architecture%20%28LLD%29/PL/00.%20Overview.md)
- Conventions: [Code Conventions](../docs/Engineering%20Guide/01%20Conventions.md)
