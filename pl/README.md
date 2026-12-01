# PL (Payroll)

Spring Boot 3 PL module (Java 17, Maven). It serves the Position CRUD API at `/api/pl/v1/position` (create, list, get, update, soft delete) and keeps the scaffolding chain `POST /api/dummy`, which has no payroll behaviour.

## Build and test

PL depends on `rest-helper`, which is not published anywhere. Install it into the local Maven repository first, from the repository root:

```bash
JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f utilities/rest-helper/pom.xml clean install
```

Then build and test PL:

```bash
JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify
```

Tests run on in-memory H2 (MySQL mode). No MySQL instance is needed.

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
