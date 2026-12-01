---
type: Implementation Plan
title: HT-8 Implement API pl/v1/department CRUD - Plan
description: How the PL module gets a Department CRUD API at /api/pl/v1/department, from schema to controller, following the Position pattern
tags: [pl, department, crud, plan]
generated: { by: process:dev-plan, at: 2026-12-01T08:46:28Z }
updated: { by: process:dev-plan, at: 2026-12-01T08:46:28Z }
---

# HT-8: Implement API pl/v1/department CRUD — Plan

| Field   | Value                               |
| ------- | ----------------------------------- |
| Ticket  | HT-8                                |
| Intent  | [0-intent.md](0-intent.md)          |
| Branch  | `feat/HT-8-department-crud-api`     |
| Created | 2026-12-01                          |

## Solution

Repeat the Position chain for departments, as a copy with no change to Position: `DepartmentEntity` extends `BaseEntity` and adds `name`, `description`, `head`, `costCenter`, `revenueCenter` and `desiredSize`; a Liquibase changeset `pl:3` creates the `department` table as in the ticket; `DepartmentRepository` has the same three derived queries; `DepartmentMapper` (MapStruct, shared `MapperConfiguration`) maps between the entity and the rest-helper `Department` DTO, turning `id` and `head` into hex uuids; `DepartmentService` assigns `id` and `seqNum` as last row plus 1 for `PlConstants.COMPANY_ID`, soft-deletes and reads only `CURRENT` rows; `DepartmentController` serves five endpoints at `/api/pl/v1/department`. The Swagger docs pick the controller up without annotations. PL container only; the DTO contract is read, not changed.

```mermaid
flowchart LR
    C(["HTTP client"]):::existing --> K["DepartmentController<br/>/api/pl/v1/department"]:::changed
    K -- "Department (rest-helper)" --> S["DepartmentService<br/>COMPANY_ID, id and seqNum"]:::changed
    S --> M["DepartmentMapper<br/>uuid and head as hex"]:::changed
    S --> R["DepartmentRepository"]:::changed
    R --> E["DepartmentEntity extends BaseEntity"]:::changed
    R --> DB[("table department<br/>Liquibase pl:3")]:::changed
    K -. "generated docs" .-> SW["springdoc, in-memory only"]:::existing
    classDef changed fill:#176B54,stroke:#104D3C,color:#fff
    classDef existing fill:#2C3E50,stroke:#1A252F,color:#fff
```

Planning decisions:

- **Standalone tests-first Step 1 is skipped,** as in HT-7: tests for a layer cannot compile before its classes exist. Each step writes its tests with its code and its verification runs them. The Swagger assertion for the department paths is added in the controller step.
- **`head`** is a `Long` in the entity and the DTO's hex `String`; the mapper converts both ways and passes `null` through. A missing `head` fails at the database (`NOT NULL`), which a repository test proves; no API test for the resulting 500, as there is no error handling by decision.
- **Update** changes `name`, `description`, `head`, `costCenter`, `revenueCenter` and `desiredSize`, never `id` or `seqNum`.
- **Responses:** create and update 200 with the `Department`; delete 204; missing or deleted row 404 through `ResponseEntity`.
- **Tests** use `@ActiveProfiles("in-memory")`; each API test class clears its table before and after each test (the H2 database is shared inside one JVM).
- **No architecture audit:** same layers and boundaries as the audited Position chain; one module; no new contract.
- **Docs** (PL LLD, README, Conventions) are written in the Document stage.
- **Risk:** H2 may reject the column name `head` or another construct; if so, Step 1 adapts it with a note (Position's MySQL types already pass).

## Acceptance Criteria

- [ ] `AC-1` — `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify` ends BUILD SUCCESS: the 18 existing tests and all new tests pass, none skipped.
- [ ] `AC-2` — `schema.sql` has changeset `pl:3` creating table `department` with the ticket's columns, the unique constraint `(company_id, seq_num)` and a rollback; Liquibase applies it on the test database without error.
- [ ] `AC-3` — `DepartmentEntity` extends `BaseEntity` and maps `name`, `description`, `head`, `cost_center`, `revenue_center`, `desired_size` with `jakarta.persistence` only; `grep -rn "org.hibernate" pl/src` finds nothing.
- [ ] `AC-4` — Repository tests exist and pass for: save and read back all fields, the unique `(company_id, seq_num)` rule, `findFirstByCompanyIdOrderByIdDesc`, the `record_state` filters, the database default for `created_at`, and a missing `head` being rejected by the database.
- [ ] `AC-5` — `POST /api/pl/v1/department` with name, description, head (hex), costCenter, revenueCenter and desiredSize on an empty table answers 200 with `seqNum` 1, a `uuid` equal to the hex of the new id and the same `head`; the row has `company_id` 10000, `record_state` CURRENT, `updated_at` and `last_action_by` null; a second POST gets `seqNum` 2 and an id one higher.
- [ ] `AC-6` — `GET /api/pl/v1/department/{uuid}` returns all fields of that department; an unknown or deleted uuid answers 404.
- [ ] `AC-7` — `GET /api/pl/v1/department` returns only `CURRENT` departments of company 10000.
- [ ] `AC-8` — `PUT /api/pl/v1/department/{uuid}` changes `name`, `description`, `head`, `costCenter`, `revenueCenter` and `desiredSize` and keeps `uuid` and `seqNum` (a body `seqNum` is ignored); an unknown uuid answers 404.
- [ ] `AC-9` — `DELETE /api/pl/v1/department/{uuid}` answers 204, the row stays with `record_state` DELETED, and a following GET answers 404.
- [ ] `AC-10` — The department API tests hold exactly one test per endpoint (five) and pass.
- [ ] `AC-11` — Under the `in-memory` profile `/v3/api-docs` lists `/api/pl/v1/department` and `/api/pl/v1/department/{uuid}` (asserted in `SwaggerEnabledApiTest`); no controller carries an OpenAPI annotation; `grep -rn "ControllerAdvice\|ExceptionHandler" pl/src` finds nothing; `10000` appears in `pl/src/main` only in `PlConstants`.
- [ ] `AC-12` — The Position API is unchanged: `git diff main -- ` the Position controller, service, mapper, repository and entity files is empty.

## Steps

### Step 1 — Data: Liquibase changeset and entity

**Changes:**

- `pl/src/main/resources/schema.sql` — append changeset `pl:3` creating `department` exactly as in the ticket (MySQL types kept, `id` without `AUTO_INCREMENT`) with `--rollback DROP TABLE department;`.
- `pl/src/main/java/com/accounting/pl/entity/DepartmentEntity.java` — `@Entity @Table(name = "department")`, Lombok `@Getter @Setter`, extends `BaseEntity`; fields `name`, `description`, `head` (`Long`), `costCenter`, `revenueCenter`, `desiredSize` (`Integer`) with explicit `@Column` names.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS, 18 tests; the log shows Liquibase running `pl::3`; `grep -rn "org.hibernate" pl/src` prints nothing

### Step 2 — Data: repository and its tests

**Depends on:** Step 1.

**Changes:**

- `pl/src/main/java/com/accounting/pl/api/repository/DepartmentRepository.java` — `JpaRepository<DepartmentEntity, Long>` with `findFirstByCompanyIdOrderByIdDesc`, `findByIdAndCompanyIdAndRecordState`, `findAllByCompanyIdAndRecordState`.
- `pl/src/test/java/com/accounting/pl/api/repository/DepartmentRepositoryTest.java` — `@DataJpaTest`, `@AutoConfigureTestDatabase(replace = NONE)`, `@ActiveProfiles("in-memory")`; the cases of AC-4, in the style of `PositionRepositoryTest`.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS; `DepartmentRepositoryTest` passes all cases, including the unique-constraint violation and the missing-`head` violation

### Step 3 — Mapping: DepartmentMapper

**Depends on:** Step 1.

**Changes:**

- `pl/src/main/java/com/accounting/pl/api/mapper/DepartmentMapper.java` — `@Mapper(componentModel = "spring", config = MapperConfiguration.class)`: `toDto` (uuid and head as hex), `toEntity` (id from uuid, head from hex, `seqNum` default 0, the five server-set fields ignored) and `updateEntity` (only `name`, `description`, `head`, `costCenter`, `revenueCenter`, `desiredSize`); `null` head passes through.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS with no MapStruct errors; `pl/target/generated-sources/annotations/com/accounting/pl/api/mapper/DepartmentMapperImpl.java` exists and has `@Component`

### Step 4 — Backend: service

**Depends on:** Steps 2–3.

**Changes:**

- `pl/src/main/java/com/accounting/pl/api/service/DepartmentService.java` — `save`, `findAll`, `findByUuid`, `update`, `delete` with the Position semantics (`COMPANY_ID`, last row + 1 including deleted rows, soft delete, `CURRENT` reads, `@Transactional` on the writes, constructor injection with `@Autowired`).

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS; `grep -rn "10000" pl/src/main` matches only `PlConstants.java`

### Step 5 — API: controller and tests

**Depends on:** Step 4.

**Changes:**

- `pl/src/main/java/com/accounting/pl/api/controller/DepartmentController.java` — `@RestController` on `/api/pl/v1/department` with the five endpoints; 404 through `ResponseEntity`; no exception handler, no OpenAPI annotation.
- `pl/src/test/java/com/accounting/pl/api/DepartmentApiTest.java` — `@SpringBootTest`, `@AutoConfigureMockMvc`, `@ActiveProfiles("in-memory")`; table cleared before and after each test; exactly five tests, one per endpoint, covering AC-5 to AC-9.
- `pl/src/test/java/com/accounting/pl/api/SwaggerEnabledApiTest.java` — extend `apiDocsDescribePlApi` with the two department paths (AC-11).

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS; Surefire shows `DepartmentApiTest` with 5 tests, `DepartmentRepositoryTest`, the 18 existing tests, no failures or skips
>
> Run: `grep -rn "ControllerAdvice\|ExceptionHandler" pl/src; git diff main --stat -- pl/src/main/java/com/accounting/pl/api/controller/PositionController.java pl/src/main/java/com/accounting/pl/api/service/PositionService.java`
> Expected: no output
