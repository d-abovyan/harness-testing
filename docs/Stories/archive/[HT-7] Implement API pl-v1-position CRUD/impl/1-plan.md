---
type: Implementation Plan
title: HT-7 Implement API pl/v1/position CRUD - Plan
description: How the PL module gets a Position CRUD API at /api/pl/v1/position, from schema to controller
tags: [pl, position, crud, plan]
generated: { by: process:dev-plan, at: 2026-12-01T05:09:08Z }
updated: { by: process:dev-plan, at: 2026-12-01T05:09:08Z }
---

# HT-7: Implement API pl/v1/position CRUD — Plan

| Field   | Value                           |
| ------- | ------------------------------- |
| Ticket  | HT-7                            |
| Intent  | [0-intent.md](0-intent.md)      |
| Branch  | `feat/HT-7-position-crud-api`   |
| Created | 2026-12-01                      |

## Solution

PL gets its first real resource, built in the layers the Dummy chain already uses (controller, service, repository, entity) plus a MapStruct mapper. The controller and service speak the rest-helper `Position` DTO (which counts as the entity's `model` counterpart); only the repository layer sees `PositionEntity`. The mapper turns the DTO `uuid` into the entity `id` with `Long.toHexString` and `Long.parseLong(uuid, 16)`. The service assigns `id` and `seqNum` itself: last row of company `10000` by `id` descending, plus 1, or 1 when none. Delete sets `record_state` to `DELETED`; reads see only `CURRENT` rows. The table comes in as a Liquibase changeset in `schema.sql`. All persistence code uses JPA annotations only. The change touches the PL container only; the DTO contract in `utilities/rest-helper` is consumed, not changed.

```mermaid
flowchart LR
    C(["HTTP client"]):::existing --> K["PositionController<br/>/api/pl/v1/position"]:::changed
    K -- "Position (rest-helper)" --> S["PositionService<br/>COMPANY_ID 10000, id and seqNum"]:::changed
    S -- "Position" --> M["PositionMapper<br/>MapStruct, uuid = hex of id"]:::changed
    M -- "PositionEntity" --> R["PositionRepository"]:::changed
    S --> R
    R --> E["PositionEntity extends BaseEntity"]:::changed
    R --> DB[("table position<br/>Liquibase schema.sql")]:::changed
    classDef changed fill:#176B54,stroke:#104D3C,color:#fff
    classDef existing fill:#2C3E50,stroke:#1A252F,color:#fff
```

Planning decisions:

- **Step 1 of the template (standalone tests-first) is skipped.** Tests for a layer cannot compile until that layer's classes exist, so red-first tests would stop every later step from running any check. Each step writes its own tests together with its code, and the step verification runs them. The developer can overrule this in the sign-off.
- **Endpoints:** `POST /api/pl/v1/position`, `GET /api/pl/v1/position`, `GET /api/pl/v1/position/{uuid}`, `PUT /api/pl/v1/position/{uuid}`, `DELETE /api/pl/v1/position/{uuid}`. Five endpoints, five integration tests.
- **Create** ignores `uuid` and `seqNum` in the body; the service assigns both. **Update** changes `name` and `description` only, never `seqNum`, and leaves `updated_at` and `last_action_by` null, as decided.
- **Missing or deleted row:** the controller answers 404 through `ResponseEntity` when the service returns an empty `Optional`. That is plain status mapping, not an exception handler; no `@ControllerAdvice` is added.
- **Responses:** create and update answer 200 with the `Position`; delete answers 204.
- **Last-row rule includes deleted rows**, otherwise a new `id` or `seqNum` could collide with a soft-deleted row.
- **`BaseEntity.lastActionBy` is a `Long`**, not the ticket's primitive `long`, because the column is nullable and stays null for now.
- **`created_at`** is mapped `insertable = false, updatable = false` so the database default applies; the field is a `ZonedDateTime`. The DTO does not carry it.
- **Last-row query** is a Spring Data derived query (`findFirstByCompanyIdOrderByIdDesc`), portable across databases.
- **Constants:** `COMPANY_ID = 10000` lives in one class, `com.accounting.pl.constant.PlConstants`, and is replaced by the JWT value when security exists.
- **H2 risk:** H2 may reject `UNSIGNED` or the table name `position`. If so, Step 2 adds a separate `dbms:h2` changeset next to the `dbms:mysql` one (Liquibase feature, no code change), kept identical apart from type syntax, and notes it in the report.
- **Interim state:** the endpoints are unauthenticated and the company id is a constant, because PL has no JWT handling yet (the HLD input contract asks for JWT read and write masks). The id rule (last id + 1) also differs from the Conventions "Entity IDs" row (server, tenant, epochDay, random); the developer called it temporary. Both are recorded as tech debt in the report during Implement.
- **Entities and models:** the rest-helper `Position` serves as the `model` counterpart of `PositionEntity`; `BaseEntity` and `RecordState` get none, as they are not entities of their own.
- **Local build order:** `rest-helper` is not in the local Maven repository, so Step 1 installs it with `mvn install` (local only). A CI or registry story is still undecided.

## Acceptance Criteria

- [ ] `AC-1` — `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify` ends with BUILD SUCCESS, no failing or skipped test.
- [ ] `AC-2` — `pl/pom.xml` depends on `com.accounting:rest-helper`, and the processor path lists Lombok, `lombok-mapstruct-binding`, then `mapstruct-processor`, in that order.
- [ ] `AC-3` — `schema.sql` has a changeset creating table `position` with the ticket's columns and the unique constraint `(company_id, seq_num)`, and a rollback; Liquibase applies it on the test database without error.
- [ ] `AC-4` — `PositionEntity` extends abstract `BaseEntity` (`@MappedSuperclass`); `grep -rn "org.hibernate" pl/src/main` finds nothing.
- [ ] `AC-5` — Repository tests exist and pass for: save and read back, the unique `(company_id, seq_num)` rule, `findFirstByCompanyIdOrderByIdDesc`, filtering by `record_state`, and the database default for `created_at`.
- [ ] `AC-6` — `POST /api/pl/v1/position` with `{"name":"Accountant","description":"..."}` on an empty table answers 200 with `seqNum` 1 and `uuid` equal to the hex of the new row's id; the row has `company_id` 10000, `record_state` CURRENT, `updated_at` and `last_action_by` null.
- [ ] `AC-7` — A second POST gets `seqNum` 2 and an id one higher than the first.
- [ ] `AC-8` — `GET /api/pl/v1/position/{uuid}` returns that position; an unknown or deleted uuid answers 404.
- [ ] `AC-9` — `GET /api/pl/v1/position` returns only `CURRENT` positions of company 10000.
- [ ] `AC-10` — `PUT /api/pl/v1/position/{uuid}` changes `name` and `description` and keeps `uuid` and `seqNum`.
- [ ] `AC-11` — `DELETE /api/pl/v1/position/{uuid}` answers 204, the row stays with `record_state` DELETED, and a following GET of it answers 404.
- [ ] `AC-12` — The API integration tests hold exactly one test per endpoint (five) and pass.
- [ ] `AC-13` — `grep -rn "ControllerAdvice\|ExceptionHandler" pl/src` finds nothing, and the number `10000` appears in `pl/src/main` only in `PlConstants`.

## Steps

### Step 1 — Build: rest-helper and MapStruct wiring

**Changes:**

- `pl/pom.xml` — add `com.accounting:rest-helper:0.0.1-SNAPSHOT`; add MapStruct (`org.mapstruct:mapstruct`) with a version property; configure `maven-compiler-plugin` `annotationProcessorPaths` with Lombok, `lombok-mapstruct-binding`, `mapstruct-processor`, in that order. The Spring Boot plugin keeps Lombok excluded.
- Tests: none at this step; a build-config change is proven by the build (see the planning decision).

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f utilities/rest-helper/pom.xml clean install`
> Expected: BUILD SUCCESS, `rest-helper-0.0.1-SNAPSHOT.jar` in `~/.m2/repository/com/accounting/rest-helper`
>
> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS, the existing `DummyApiTest` still passes

### Step 2 — Data: Liquibase changeset and entities

**Depends on:** Step 1.

**Changes:**

- `pl/src/main/resources/schema.sql` — changeset `pl:2` creates `position` as in the ticket (`UNSIGNED` types, `ENUM`, unique `uq_company_id_seqNum`), `--rollback DROP TABLE position;`. `id` has no `AUTO_INCREMENT`.
- `pl/src/main/java/com/accounting/pl/entity/RecordState.java` — enum `CURRENT`, `DELETED`.
- `pl/src/main/java/com/accounting/pl/entity/BaseEntity.java` — abstract `@MappedSuperclass` with `id`, `seqNum`, `recordState` (`@Enumerated(EnumType.STRING)`, default CURRENT), `companyId`, `createdAt`, `updatedAt`, `lastActionBy`; Lombok `@Getter`/`@Setter`; JPA annotations only.
- `pl/src/main/java/com/accounting/pl/entity/PositionEntity.java` — `@Entity` on table `position`, adds `name`, `description`.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS; test log shows Liquibase running changeset `pl::2`; `grep -rn "org.hibernate" pl/src/main` prints nothing
>
> If H2 rejects the script: apply the `dbms:h2` fallback from the planning decisions and rerun.

### Step 3 — Data: repository and its tests

**Depends on:** Step 2.

**Changes:**

- `pl/src/main/java/com/accounting/pl/api/repository/PositionRepository.java` — `JpaRepository<PositionEntity, Long>` with `findFirstByCompanyIdOrderByIdDesc`, `findByIdAndCompanyIdAndRecordState`, `findAllByCompanyIdAndRecordState`.
- `pl/src/test/java/com/accounting/pl/api/repository/PositionRepositoryTest.java` — `@DataJpaTest` with `@AutoConfigureTestDatabase(replace = NONE)` so it uses the test `application.yaml` datasource and Liquibase; cases for AC-5.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS; `PositionRepositoryTest` shows the AC-5 cases passing, including the unique-constraint violation case

### Step 4 — Mapping: shared config and PositionMapper

**Depends on:** Steps 1–2.

**Changes:**

- `pl/src/main/java/com/accounting/pl/api/mapper/MapperConfiguration.java` — one `@MapperConfig` holding the shared policies (`unmappedTargetPolicy = ERROR`, `injectionStrategy = CONSTRUCTOR`).
- `pl/src/main/java/com/accounting/pl/api/mapper/PositionMapper.java` — `@Mapper(componentModel = "spring", config = MapperConfiguration.class)`: `PositionEntity` to `Position` (uuid from id via `Long.toHexString`), `Position` to `PositionEntity` (id via `Long.parseLong(uuid, 16)`); target fields the DTO lacks are ignored explicitly.
- Tests: behaviour is covered end to end by the API tests in Step 6.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS with no MapStruct warnings or errors; `pl/target/generated-sources/annotations/com/accounting/pl/api/mapper/PositionMapperImpl.java` exists and contains `@Component`

### Step 5 — Backend: service and constant

**Depends on:** Steps 3–4.

**Changes:**

- `pl/src/main/java/com/accounting/pl/constant/PlConstants.java` — `COMPANY_ID = 10000`, with a one-line comment that it is temporary and replaced by the JWT value.
- `pl/src/main/java/com/accounting/pl/api/service/PositionService.java` — `save` (assigns id and seqNum from `findFirstByCompanyIdOrderByIdDesc`, company id from the constant), `findAll`, `findByUuid`, `update`, `delete` (sets `DELETED`); `@Transactional` from `jakarta.transaction` or Spring, no Hibernate-only features; constructor injection with `@Autowired`.
- Tests: covered end to end by the API tests in Step 6.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS; `grep -rn "10000" pl/src/main` matches only `PlConstants.java`

### Step 6 — API: controller and integration tests

**Depends on:** Step 5.

**Changes:**

- `pl/src/main/java/com/accounting/pl/api/controller/PositionController.java` — `@RestController` on `/api/pl/v1/position` with the five endpoints; constructor injection with `@Autowired` on a `private final` service field; 404 via `ResponseEntity`; no exception handler.
- `pl/src/test/java/com/accounting/pl/api/PositionApiTest.java` — `@SpringBootTest` + `@AutoConfigureMockMvc`, same style as `DummyApiTest`; one test per endpoint (five), checking the database through `JdbcTemplate` for create, update and delete (AC-6 to AC-12). Test data is cleaned between tests.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS; Surefire shows `PositionApiTest` with 5 tests, `PositionRepositoryTest`, `DummyApiTest`, no failures or skips
>
> Run: `grep -rn "ControllerAdvice\|ExceptionHandler" pl/src`
> Expected: no output
