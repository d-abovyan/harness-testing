---
id: b1514d3c
type: Implementation Plan
title: HT-1 Init Spring Boot app for Payroll module - Plan
description: How the empty PL Spring Boot 3 application with one dummy API chain and its Spring test is built
tags: [dev, ht-1, pl, payroll, plan]
generated: { by: process:dev-plan, at: 2026-11-29T15:00:00Z }
updated: { by: process:dev-plan, at: 2026-11-29T15:00:00Z }
---

# HT-1: Init Spring Boot app for Payroll module — Plan

| Field   | Value                                      |
| ------- | ------------------------------------------ |
| Ticket  | HT-1 (sub-task HT-3)                       |
| Intent  | [0-intent.md](0-intent.md)                 |
| Branch  | `feat/HT-1-init-pl-spring-boot-app`        |
| Created | 2026-11-29                                 |

## Solution

Create a standalone Maven project in `pl/` (the PL container, no existing code to reuse): parent `spring-boot-starter-parent` 3.5.16, the latest 3.x release on Maven Central, Java 17, `groupId` `com.accounting`, `artifactId` `pl`. It has Rest API, Hibernate (Spring Data JPA), Liquibase, Lombok and the MySQL driver, plus the EhCache dependency with no cache configuration. One dummy chain `DummyController` → `DummyService` → `DummyRepository` over a `Dummy` entity with a `Long id` is exposed at `POST /api/dummy`. Liquibase creates the `dummy` table from `schema.sql`. One Spring test posts to the API and checks that a row exists, against an in-memory H2 database in MySQL mode, so no MySQL is needed.

```mermaid
flowchart LR
    T["DummyApiTest<br/>Spring test, in-memory H2"]:::changed -->|"POST /api/dummy"| C["api.controller<br/>DummyController"]:::changed
    C --> S["api.service<br/>DummyService"]:::changed
    S --> R["api.repository<br/>DummyRepository"]:::changed
    R --> E["entity.Dummy<br/>id: Long"]:::changed
    L["schema.sql<br/>Liquibase"]:::changed -->|"creates table dummy"| D[("dummy table")]:::existing
    E --> D
    classDef changed fill:#176B54,stroke:#104D3C,color:#fff
    classDef existing fill:#2C3E50,stroke:#1A252F,color:#fff
```

Planning decisions:

- Package root is `com.accounting.pl`. The entity sits in `entity` (project convention), outside `api`, which holds only controller, service and repository as HT-3 asks.
- The controller takes and returns the `Dummy` entity directly: the DTO and `model` conventions need the `rest-helper` module, which is HT-4 and out of scope.
- `schema.sql` is a Liquibase formatted-SQL changelog, set as `spring.liquibase.change-log`, so Liquibase runs it on startup.
- The main `application.yaml` reads the database URL and credentials from environment variables with local defaults and no secrets. Tests use their own `application.yaml` under `src/test/resources` with H2.
- No security, Redis or cache configuration: the `ehcache` dependency is only declared.
- Build and verification run under JDK 17 (`JAVA_HOME=$(/usr/libexec/java_home -v 17)`), because the shell's default Maven runs on Java 25.

## Acceptance Criteria

- [ ] AC-1 — `pl/pom.xml` has `groupId` `com.accounting`, `artifactId` `pl`, Java 17 and the Spring Boot 3 parent; `mvn -f pl/pom.xml clean verify` succeeds under JDK 17.
- [ ] AC-2 — The pom declares web, data-jpa, liquibase, lombok, the MySQL driver and `org.ehcache:ehcache`, and no security or Redis dependency.
- [ ] AC-3 — `DummyController`, `DummyService` and `DummyRepository` exist in `com.accounting.pl.api.controller`, `.service` and `.repository`; `Dummy` with a single `Long id` field exists in `com.accounting.pl.entity`.
- [ ] AC-4 — `pl/src/main/resources/schema.sql` exists and is the Liquibase changelog; the application creates the `dummy` table from it with no other DDL.
- [ ] AC-5 — Configuration is `application.yaml` only; no `application.properties` exists under `pl/`.
- [ ] AC-6 — One Spring test class, run by `mvn test`, calls `POST /api/dummy` and finds the posted record in the `dummy` table, on an in-memory database.
- [ ] AC-7 — There are no unit tests: the only test class under `pl/src/test` is that Spring test.
- [ ] AC-8 — There is no cache annotation or configuration, no Spring Security and no Redis reference in `pl/` code or config.
- [ ] AC-9 — No file outside `pl/` and this story folder changes, and no `rest-helper` module exists.

## Dependencies

- JDK 17 installed (17.0.16 present), Maven 3.9.x, and network access to Maven Central.

## Steps

### Step 1 — Build: Maven project skeleton

Tests first is skipped for this step: there is no test setup yet, and the skeleton is a build-only change. Step 2 creates the test setup and runs red before any feature code.

**Changes:**

- `pl/pom.xml` — parent Spring Boot 3.5.16, coordinates `com.accounting:pl`, Java 17, dependencies for AC-2 (test scope: `spring-boot-starter-test`, `h2`).
- `pl/src/main/java/com/accounting/pl/PlApplication.java` — `@SpringBootApplication` entry point.
- `pl/src/main/resources/application.yaml` — datasource from environment variables with local defaults, JPA `ddl-auto: none`, Liquibase change log `classpath:schema.sql`.
- `pl/src/main/resources/schema.sql` — Liquibase formatted-SQL header only, no changesets yet.
- `pl/.gitignore` — `target/`.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml -q -DskipTests package`
> Expected: build succeeds and `pl/target/pl-*.jar` exists
>
> Run: `grep -E "security|redis" pl/pom.xml`
> Expected: no output

### Step 2 — Tests: Spring test for the dummy API

**Changes:**

- `pl/src/test/resources/application.yaml` — in-memory H2 in MySQL mode (`jdbc:h2:mem:pl;MODE=MySQL;DB_CLOSE_DELAY=-1`) and Liquibase on `classpath:schema.sql`.
- `pl/src/test/java/com/accounting/pl/api/DummyApiTest.java` — `@SpringBootTest` with `MockMvc`: `POST /api/dummy` with `{"id":1}` expects success, then reads the `dummy` table with `JdbcTemplate` and expects one row with id 1. Type: integration, framework: JUnit 5 with Spring Boot Test, as set up in Step 1.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml test`
> Expected: the application context loads; `DummyApiTest` fails because `POST /api/dummy` returns 404 and the `dummy` table does not exist; nothing else breaks. Recorded as a passed self-sourced acceptance check.

### Step 3 — Data: table, entity and repository

Depends on Step 2.

**Changes:**

- `pl/src/main/resources/schema.sql` — Liquibase changeset creating `dummy` (`id BIGINT NOT NULL PRIMARY KEY`).
- `pl/src/main/java/com/accounting/pl/entity/Dummy.java` — JPA entity with one `Long id` field and Lombok `@Getter` and `@Setter`.
- `pl/src/main/java/com/accounting/pl/api/repository/DummyRepository.java` — Spring Data `JpaRepository<Dummy, Long>`.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml test`
> Expected: context loads, Liquibase applies the changeset, and the only failure left in `DummyApiTest` is the 404 from the missing endpoint (the table check is no longer the cause)

### Step 4 — API: service and controller

Depends on Step 3.

**Changes:**

- `pl/src/main/java/com/accounting/pl/api/service/DummyService.java` — `@Service` that saves a `Dummy` through the repository, with constructor injection of a `private final` field.
- `pl/src/main/java/com/accounting/pl/api/controller/DummyController.java` — `@RestController` for `POST /api/dummy` that calls the service.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: build succeeds and `DummyApiTest` passes (the posted row is in the `dummy` table)
>
> Run: `find pl -name 'application.properties' ; grep -rEn "EnableCaching|@Cacheable|redis|springframework.security" pl/src pl/pom.xml`
> Expected: no output
>
> Run: `git status --short`
> Expected: changes only under `pl/` and this story folder
