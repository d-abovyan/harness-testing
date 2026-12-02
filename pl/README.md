# PL (Payroll)

Spring Boot 3 PL module (Java 17, Maven). It serves the Position CRUD API at `/api/pl/v1/position`, the Department CRUD API at `/api/pl/v1/department`, the Contract CRUD API at `/api/pl/v1/contract` and the Employee CRUD API at `/api/pl/v1/employee` (each: create, list, get, update, soft delete) and the Address CRUD API at `/api/pl/v1/address` (create, list, get, update, hard delete) and keeps the scaffolding chain `POST /api/dummy`, which has no payroll behaviour.

## Build and test

PL depends on `rest-helper`, which is not published anywhere. Install it into the local Maven repository first, from the repository root:

```bash
JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f utilities/rest-helper/pom.xml clean install
```

Then build and test PL:

```bash
JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify
```

Tests run on in-memory H2 (MySQL mode) through the `in-memory` Spring profile, activated by `@ActiveProfiles("in-memory")` on the Spring test classes, except the Swagger-disabled test, which uses no profile and sets H2 through test properties so it checks the default `application.yaml`. No MySQL instance is needed. Spring datasource properties set in the environment (for example `SPRING_DATASOURCE_URL`) override the profile's H2 URL, so unset them before testing. An exported `SPRING_PROFILES_ACTIVE` or `SPRINGDOC_*` environment variable likewise overrides the defaults the Swagger tests rely on, so unset it before running the tests.

## Run locally without MySQL

Run the app on in-memory H2 with this verified command:

```bash
SPRING_PROFILES_ACTIVE=in-memory JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml spring-boot:run -Pin-memory
```

The environment variable `SPRING_PROFILES_ACTIVE=in-memory` selects the Spring profile `in-memory` (the H2 datasource). `-Pin-memory` is the Maven profile that adds the H2 jar to the run, so both are needed. The option `-Dspring-boot.run.profiles=in-memory` is an equivalent way to select the Spring profile (also verified).

Liquibase creates the tables at startup and the API listens on port 8080. Data is lost at restart. There is no H2 console and no seed data. Without the two profiles the app uses MySQL (see Configuration).

### API documentation (Swagger)

With the app running this way, Swagger UI is at http://localhost:8080/swagger-ui.html (it redirects to `/swagger-ui/index.html`) and the OpenAPI JSON is at http://localhost:8080/v3/api-docs. The docs are generated from the controllers and are available only under the `in-memory` Spring profile; they are off in the default MySQL startup.

## Configuration

The app reads these environment variables at startup (`src/main/resources/application.yaml`):

| Variable         | Default                          |
| ---------------- | -------------------------------- |
| `PL_DB_URL`      | `jdbc:mysql://localhost:3306/pl` |
| `PL_DB_USERNAME` | `root`                           |
| `PL_DB_PASSWORD` | empty                            |

Liquibase applies `src/main/resources/schema.sql` on startup, so the database named in `PL_DB_URL` must exist and be reachable.

## Documentation

- HLD: [PL container](../docs/Target%20Architecture%20%28HLD%29/v1/Containers/PL.md)
- LLD: [PL overview](../docs/System%20Architecture%20%28LLD%29/PL/00.%20Overview.md)
- Conventions: [Code Conventions](../docs/Engineering%20Guide/01%20Conventions.md)
