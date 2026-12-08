# PL (Payroll)

PL module (Java 17, Spring Boot 3, Maven), built as a plain library jar and run inside the [app](../app/README.md). It holds the Position CRUD API at `/api/pl/v1/position`, the Department CRUD API at `/api/pl/v1/department`, the Contract CRUD API at `/api/pl/v1/contract` and the Employee CRUD API at `/api/pl/v1/employee` (each: create, list, get, update, soft delete) and the Address CRUD API at `/api/pl/v1/address` (create, list, get, update, hard delete) and keeps the scaffolding chain `POST /api/dummy`, which has no payroll behaviour.

## Build and test

PL is a module of the root Maven reactor, which also builds `rest-helper`; nothing needs a manual install. Build and test PL and what it depends on, from the repository root:

```bash
JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -pl pl -am clean verify
```

This skips the app's tests (module boundaries, Liquibase changelog identity, Swagger). Before you finish, run the full build: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn clean verify`.

Tests boot through the test-only `PlTestApplication` and read `src/test/resources/application.yaml` and `application-in-memory.yaml`. They run on in-memory H2 (MySQL mode) through `@ActiveProfiles("in-memory")`; no MySQL instance is needed. Spring datasource properties set in the environment (for example `SPRING_DATASOURCE_URL`) override the profile's H2 URL, so unset them before testing.

## Run

PL has no main class. Run the app to serve the PL API; see [app/README.md](../app/README.md).

## Schema

PL's Liquibase changelog is `src/main/resources/db/changelog/pl.sql`, included from the app's `app/src/main/resources/db/changelog/master.yaml`. Its first line, `--liquibase formatted sql logicalFilePath:schema.sql`, keeps the recorded identity of changesets `pl:1` to `pl:6`; do not change it. Add new changesets at the end of `pl.sql`.

## Documentation

- HLD: [PL container](../docs/Target%20Architecture%20%28HLD%29/v1/Containers/PL.md)
- LLD: [PL overview](../docs/System%20Architecture%20%28LLD%29/PL/00.%20Overview.md), [app overview](../docs/System%20Architecture%20%28LLD%29/app/00.%20Overview.md)
- Conventions: [Code Conventions](../docs/Engineering%20Guide/01%20Conventions.md)
