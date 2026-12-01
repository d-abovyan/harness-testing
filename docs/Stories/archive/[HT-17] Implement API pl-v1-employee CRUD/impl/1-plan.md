---
type: Implementation Plan
title: HT-17 Implement API pl/v1/employee CRUD - Plan
description: How the PL module gets an Employee CRUD API at /api/pl/v1/employee, from schema to controller, following the Position, Department and Contract pattern
tags: [pl, employee, crud, plan]
generated: { by: process:dev-plan, at: 2026-12-01T12:14:59Z }
updated: { by: process:dev-plan, at: 2026-12-01T12:14:59Z }
---

# HT-17: Implement API pl/v1/employee CRUD — Plan

| Field   | Value                               |
| ------- | ----------------------------------- |
| Ticket  | HT-17                               |
| Intent  | [0-intent.md](0-intent.md)          |
| Branch  | `feat/HT-17-employee-crud-api`      |
| Created | 2026-12-01                          |

## Solution

Repeat the Contract chain for employees, as a copy with no change to the other three resources: `EmployeeEntity` extends `BaseEntity` and adds `firstName`, `lastName`, `middleName`, `phoneNumber`, `email`, `payment` (the rest-helper enum `PaymentMethod`, `@Enumerated(EnumType.STRING)`), `registrationAddress`, `currentAddress`, `contract` (`Long`, nullable except `contract`), `startDate` and `endDate` (`LocalDate`); a Liquibase changeset `pl:5` creates the `employee` table as in the ticket; `EmployeeRepository` has the same three derived queries; `EmployeeMapper` (MapStruct, shared `MapperConfiguration`) maps to the rest-helper `Employee` DTO, turning `id`, `contract` and the two addresses into hex uuids, `payment` into its name (with `CASH` when null on the way in) and passing the dates through; `EmployeeService` assigns `id` and `seqNum` as last row plus 1 for `PlConstants.COMPANY_ID`, soft-deletes and reads only `CURRENT` rows; `EmployeeController` serves five endpoints at `/api/pl/v1/employee`. The Swagger docs pick the controller up without annotations. PL container only.

```mermaid
flowchart LR
    C(["HTTP client"]):::existing --> K["EmployeeController<br/>/api/pl/v1/employee"]:::changed
    K -- "Employee (rest-helper)" --> S["EmployeeService<br/>COMPANY_ID, id and seqNum"]:::changed
    S --> M["EmployeeMapper<br/>hex references, payment enum, default CASH"]:::changed
    S --> R["EmployeeRepository"]:::changed
    R --> E["EmployeeEntity extends BaseEntity"]:::changed
    R --> DB[("table employee<br/>Liquibase pl:5")]:::changed
    K -. "generated docs" .-> SW["springdoc, in-memory only"]:::existing
    classDef changed fill:#176B54,stroke:#104D3C,color:#fff
    classDef existing fill:#2C3E50,stroke:#1A252F,color:#fff
```

Planning decisions:

- **Standalone tests-first Step 1 is skipped,** as in the earlier three: tests for a layer cannot compile before its classes exist; each step writes its tests with its code. The mapper rules get their own unit test (`EmployeeMapperTest`); the Swagger assertion for the employee paths is added in the controller step.
- **`payment`:** the entity field is `PaymentMethod` (rest-helper) with `@Enumerated(EnumType.STRING)`; the DTO string is converted by name; `null` becomes `CASH` on create and on update; an unknown value throws `IllegalArgumentException` (HTTP 500).
- **References** (`contract`, `registrationAddress`, `currentAddress`): `Long` in the entity, hex `String` in the DTO, `null` passes through; a missing `contract` fails at the database (`NOT NULL`), proved by a repository test, not an API test.
- **Dates:** `LocalDate` in the entity and the DTO; `startDate` is `NOT NULL`; Spring Boot's Jackson writes ISO dates.
- **Update** changes every DTO field except `uuid` and `seqNum`, never `id` or `seqNum`.
- **Responses:** create and update 200; delete 204; missing or deleted 404 through `ResponseEntity`.
- **Tests** use `@ActiveProfiles("in-memory")`; each API test class clears its table before and after each test.
- **No architecture audit:** same layers and boundaries as the audited chains; one module; no new contract.
- **Docs** (PL LLD, README, PL index) are written in the Document stage.
- **Risk:** H2 may reject a construct (`DATE`, `ENUM`, a column named `contract`); if so, Step 1 adapts it with a note and the developer is told.

## Acceptance Criteria

- [ ] `AC-1` — `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify` ends BUILD SUCCESS: the 56 existing tests and all new tests pass, none skipped.
- [ ] `AC-2` — `schema.sql` has changeset `pl:5` creating `employee` with the ticket's columns, the unique constraint `uq_employee_company_id_seqNum` on `(company_id, seq_num)` and a rollback; Liquibase applies it on the test database.
- [ ] `AC-3` — `EmployeeEntity` extends `BaseEntity` and maps its columns with `jakarta.persistence` only (`payment` as `@Enumerated(EnumType.STRING)`); `grep -rn "org.hibernate" pl/src` finds nothing.
- [ ] `AC-4` — Repository tests exist and pass for: save and read back all fields (dates and enum included), the unique `(company_id, seq_num)` rule, `findFirstByCompanyIdOrderByIdDesc`, the `record_state` filters, the database default for `created_at`, a missing `contract` being rejected by the database, and null addresses and null `endDate` saving.
- [ ] `AC-5` — The mapper test shows: `payment` null becomes `CASH` on create and update, `"BANK"` becomes `PaymentMethod.BANK` and back, an unknown value throws; `contract` and both addresses round-trip as hex with null passing through; the dates pass through; `updateEntity` changes every field except `id` and `seqNum`.
- [ ] `AC-6` — `POST /api/pl/v1/employee` with all fields answers 200 with `seqNum` 1, a `uuid` equal to the hex of the new id, and every field echoed (hex references, ISO dates, `payment`); the row has `company_id` 10000, `record_state` CURRENT, `updated_at` and `last_action_by` null; a second POST with only the required fields (`firstName`, `lastName`, `contract`, `startDate`) gets `seqNum` 2, an id one higher, `payment` CASH and null optional fields.
- [ ] `AC-7` — `GET /api/pl/v1/employee/{uuid}` returns all fields of that employee; an unknown or deleted uuid answers 404.
- [ ] `AC-8` — `GET /api/pl/v1/employee` returns only `CURRENT` employees of company 10000.
- [ ] `AC-9` — `PUT /api/pl/v1/employee/{uuid}` changes every field except `uuid` and `seqNum` (a body `seqNum` is ignored); an unknown uuid answers 404.
- [ ] `AC-10` — `DELETE /api/pl/v1/employee/{uuid}` answers 204, the row stays with `record_state` DELETED, and a following GET answers 404.
- [ ] `AC-11` — The employee API tests hold exactly one test per endpoint (five) and pass.
- [ ] `AC-12` — Under the `in-memory` profile `/v3/api-docs` lists `/api/pl/v1/employee` and `/api/pl/v1/employee/{uuid}` (asserted in `SwaggerEnabledApiTest`); no controller carries an OpenAPI annotation; `grep -rn "ControllerAdvice\|ExceptionHandler" pl/src` finds nothing; `10000` appears in `pl/src/main` only in `PlConstants`.
- [ ] `AC-13` — The Position, Department and Contract APIs are unchanged: `git diff main --` their controller, service, mapper, repository and entity files is empty.

## Steps

### Step 1 — Data: Liquibase changeset and entity

**Changes:**

- `pl/src/main/resources/schema.sql` — append changeset `pl:5` creating `employee` exactly as in the ticket (MySQL types kept, `id` without `AUTO_INCREMENT`) with `--rollback DROP TABLE employee;`.
- `pl/src/main/java/com/accounting/pl/entity/EmployeeEntity.java` — `@Entity @Table(name = "employee")`, Lombok `@Getter @Setter`, extends `BaseEntity`; the fields of the Solution with explicit `@Column` names; `payment` is `com.accounting.resthelper.payroll.v1.enums.PaymentMethod` with `@Enumerated(EnumType.STRING)`.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS, 56 tests; the log shows Liquibase running `pl::5`; `grep -rn "org.hibernate" pl/src` prints nothing

### Step 2 — Data: repository and its tests

**Depends on:** Step 1.

**Changes:**

- `pl/src/main/java/com/accounting/pl/api/repository/EmployeeRepository.java` — `JpaRepository<EmployeeEntity, Long>` with the three derived queries.
- `pl/src/test/java/com/accounting/pl/api/repository/EmployeeRepositoryTest.java` — `@DataJpaTest`, `@AutoConfigureTestDatabase(replace = NONE)`, `@ActiveProfiles("in-memory")`; the cases of AC-4, in the style of `ContractRepositoryTest`.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS; `EmployeeRepositoryTest` passes all cases, including the unique-constraint violation and the missing-`contract` violation

### Step 3 — Mapping: EmployeeMapper and its unit test

**Depends on:** Step 1.

**Changes:**

- `pl/src/main/java/com/accounting/pl/api/mapper/EmployeeMapper.java` — `@Mapper(componentModel = "spring", config = MapperConfiguration.class)`: `toDto`, `toEntity`, `updateEntity` with the hex, enum and default rules of the Solution, using `@Named` helpers with an `employee` prefix; the five server-set fields ignored.
- `pl/src/test/java/com/accounting/pl/api/mapper/EmployeeMapperTest.java` — plain JUnit on `EmployeeMapperImpl`; the cases of AC-5.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS with no MapStruct errors; `EmployeeMapperTest` passes; `EmployeeMapperImpl.java` exists in `pl/target/generated-sources/annotations/com/accounting/pl/api/mapper/` with `@Component`

### Step 4 — Backend: service

**Depends on:** Steps 2–3.

**Changes:**

- `pl/src/main/java/com/accounting/pl/api/service/EmployeeService.java` — `save`, `findAll`, `findByUuid`, `update`, `delete` with the Contract semantics (`COMPANY_ID`, last row + 1 including deleted rows, soft delete, `CURRENT` reads, `@Transactional` on the writes, constructor injection with `@Autowired`).

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS; `grep -rn "10000" pl/src/main` matches only `PlConstants.java`

### Step 5 — API: controller and tests

**Depends on:** Step 4.

**Changes:**

- `pl/src/main/java/com/accounting/pl/api/controller/EmployeeController.java` — `@RestController` on `/api/pl/v1/employee` with the five endpoints; 404 through `ResponseEntity`; no exception handler, no OpenAPI annotation.
- `pl/src/test/java/com/accounting/pl/api/EmployeeApiTest.java` — `@SpringBootTest`, `@AutoConfigureMockMvc`, `@ActiveProfiles("in-memory")`; table cleared before and after each test; exactly five tests, one per endpoint, covering AC-6 to AC-10.
- `pl/src/test/java/com/accounting/pl/api/SwaggerEnabledApiTest.java` — extend `apiDocsDescribePlApi` with the two employee paths (AC-12).

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS; Surefire shows `EmployeeApiTest` with 5 tests, `EmployeeMapperTest`, `EmployeeRepositoryTest`, the 56 existing tests, no failures or skips
>
> Run: `grep -rn "ControllerAdvice\|ExceptionHandler" pl/src; git diff main --stat --` the Position, Department and Contract controller, service, mapper, repository and entity files
> Expected: no output
