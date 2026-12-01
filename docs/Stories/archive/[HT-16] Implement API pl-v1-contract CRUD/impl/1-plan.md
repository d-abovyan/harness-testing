---
type: Implementation Plan
title: HT-16 Implement API pl/v1/contract CRUD - Plan
description: How the PL module gets a Contract CRUD API at /api/pl/v1/contract, from schema to controller, following the Position and Department pattern
tags: [pl, contract, crud, plan]
generated: { by: process:dev-plan, at: 2026-12-01T10:40:15Z }
updated: { by: process:dev-plan, at: 2026-12-01T10:40:15Z }
---

# HT-16: Implement API pl/v1/contract CRUD — Plan

| Field   | Value                               |
| ------- | ----------------------------------- |
| Ticket  | HT-16                               |
| Intent  | [0-intent.md](0-intent.md)          |
| Branch  | `feat/HT-16-contract-crud-api`      |
| Created | 2026-12-01                          |

## Solution

Repeat the Department chain for contracts, as a copy with no change to Position or Department: `ContractEntity` extends `BaseEntity` and adds `name`, `description`, `salary` (`Long`), `weeklyHours`, `vacationPerYear`, `department` and `position` (`Long`, nullable); a Liquibase changeset `pl:4` creates the `contract` table (the ticket's SQL, without the stray "C", with `salary BIGINT UNSIGNED` as decided); `ContractRepository` has the same three derived queries; `ContractMapper` (MapStruct, shared `MapperConfiguration`) maps to the rest-helper `Contract` DTO, turning `id` and `department` into hex uuids, `position` into a set of one hex uuid (empty for null) and back, applying 40 and 20 when `weeklyHours` or `vacationPerYear` are null; `ContractService` assigns `id` and `seqNum` as last row plus 1 for `PlConstants.COMPANY_ID`, soft-deletes and reads only `CURRENT` rows; `ContractController` serves five endpoints at `/api/pl/v1/contract`. The Swagger docs pick the controller up without annotations. PL container only.

```mermaid
flowchart LR
    C(["HTTP client"]):::existing --> K["ContractController<br/>/api/pl/v1/contract"]:::changed
    K -- "Contract (rest-helper)" --> S["ContractService<br/>COMPANY_ID, id and seqNum"]:::changed
    S --> M["ContractMapper<br/>uuid, department hex, positions set, defaults 40 and 20"]:::changed
    S --> R["ContractRepository"]:::changed
    R --> E["ContractEntity extends BaseEntity"]:::changed
    R --> DB[("table contract<br/>Liquibase pl:4")]:::changed
    K -. "generated docs" .-> SW["springdoc, in-memory only"]:::existing
    classDef changed fill:#176B54,stroke:#104D3C,color:#fff
    classDef existing fill:#2C3E50,stroke:#1A252F,color:#fff
```

Planning decisions:

- **Standalone tests-first Step 1 is skipped,** as in HT-7 and HT-8: tests for a layer cannot compile before its classes exist; each step writes its tests with its code. The mapper rules get their own unit test (`ContractMapperTest`, plain JUnit on the generated implementation), since they are the new behaviour; the Swagger assertion for the contract paths is added in the controller step.
- **Position set rules** (decision 3): null or empty set gives `null`; one value is parsed as hex; two or more values throw `IllegalArgumentException` (HTTP 500, no error handling). `position` `null` gives an empty set.
- **Defaults 40 and 20** are applied by the mapper whenever the DTO value is null, on create and on update (PUT is a full replace, so a null would otherwise fail the `NOT NULL` column).
- **`salary`** is a `Long`; the column is `BIGINT UNSIGNED NOT NULL` (decision 2, a deliberate difference from the ticket's `SMALLINT UNSIGNED`, recorded in the report).
- **Constraint name** stays `uq_contract_company_id_seqNum`, as in the ticket (it contains the table name, so it should not collide on H2).
- **Update** changes `name`, `description`, `salary`, `weeklyHours`, `vacationPerYear`, `department` and the position, never `id` or `seqNum`.
- **Responses:** create and update 200; delete 204; missing or deleted 404 through `ResponseEntity`.
- **Tests** use `@ActiveProfiles("in-memory")`; each API test class clears its table before and after each test.
- **No architecture audit:** same layers and boundaries as the audited Position and Department chains; one module; no new contract.
- **Docs** (PL LLD, README, Conventions) are written in the Document stage.
- **Risk:** H2 may reject the column named `position` or `TINYINT UNSIGNED`; if so, Step 1 adapts it with a note and the developer is told.

## Acceptance Criteria

- [ ] `AC-1` — `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify` ends BUILD SUCCESS: the 31 existing tests and all new tests pass, none skipped.
- [ ] `AC-2` — `schema.sql` has changeset `pl:4` creating `contract` with the ticket's columns (without the trailing "C"; `salary BIGINT UNSIGNED NOT NULL`), defaults 40 and 20, the unique constraint `uq_contract_company_id_seqNum` on `(company_id, seq_num)` and a rollback; Liquibase applies it on the test database.
- [ ] `AC-3` — `ContractEntity` extends `BaseEntity` and maps its columns with `jakarta.persistence` only; `grep -rn "org.hibernate" pl/src` finds nothing.
- [ ] `AC-4` — Repository tests exist and pass for: save and read back all fields, the unique `(company_id, seq_num)` rule, `findFirstByCompanyIdOrderByIdDesc`, the `record_state` filters, the database default for `created_at`, and a missing `salary` being rejected by the database.
- [ ] `AC-5` — The mapper test shows: `position` `null` gives an empty set and one id gives a set of its hex; an empty or null set gives `null`; a one-element set is parsed from hex; a set of two or more throws; `weeklyHours` and `vacationPerYear` default to 40 and 20 when null, on create and update; `department` round-trips as hex.
- [ ] `AC-6` — `POST /api/pl/v1/contract` answers 200 with `seqNum` 1, a `uuid` equal to the hex of the new id, and the `department`, `positions`, `salary`, `weeklyHours` and `vacationPerYear` echoed (40 and 20 when omitted); the row has `company_id` 10000, `record_state` CURRENT, `updated_at` and `last_action_by` null; a second POST gets `seqNum` 2 and an id one higher.
- [ ] `AC-7` — `GET /api/pl/v1/contract/{uuid}` returns all fields of that contract (positions as a set of one hex uuid, or empty); an unknown or deleted uuid answers 404.
- [ ] `AC-8` — `GET /api/pl/v1/contract` returns only `CURRENT` contracts of company 10000.
- [ ] `AC-9` — `PUT /api/pl/v1/contract/{uuid}` changes `name`, `description`, `salary`, `weeklyHours`, `vacationPerYear`, `department` and the position, and keeps `uuid` and `seqNum` (a body `seqNum` is ignored); an unknown uuid answers 404.
- [ ] `AC-10` — `DELETE /api/pl/v1/contract/{uuid}` answers 204, the row stays with `record_state` DELETED, and a following GET answers 404.
- [ ] `AC-11` — The contract API tests hold exactly one test per endpoint (five) and pass.
- [ ] `AC-12` — Under the `in-memory` profile `/v3/api-docs` lists `/api/pl/v1/contract` and `/api/pl/v1/contract/{uuid}` (asserted in `SwaggerEnabledApiTest`); no controller carries an OpenAPI annotation; `grep -rn "ControllerAdvice\|ExceptionHandler" pl/src` finds nothing; `10000` appears in `pl/src/main` only in `PlConstants`.
- [ ] `AC-13` — The Position and Department APIs are unchanged: `git diff main --` their controller, service, mapper, repository and entity files is empty.

## Steps

### Step 1 — Data: Liquibase changeset and entity

**Changes:**

- `pl/src/main/resources/schema.sql` — append changeset `pl:4` creating `contract` as in the ticket (MySQL types kept, `id` without `AUTO_INCREMENT`, trailing "C" dropped, `salary BIGINT UNSIGNED NOT NULL`) with `--rollback DROP TABLE contract;`.
- `pl/src/main/java/com/accounting/pl/entity/ContractEntity.java` — `@Entity @Table(name = "contract")`, Lombok `@Getter @Setter`, extends `BaseEntity`; fields `name`, `description`, `salary` (`Long`), `weeklyHours`, `vacationPerYear` (`Integer`), `department`, `position` (`Long`) with explicit `@Column` names.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS, 31 tests; the log shows Liquibase running `pl::4`; `grep -rn "org.hibernate" pl/src` prints nothing

### Step 2 — Data: repository and its tests

**Depends on:** Step 1.

**Changes:**

- `pl/src/main/java/com/accounting/pl/api/repository/ContractRepository.java` — `JpaRepository<ContractEntity, Long>` with the three derived queries.
- `pl/src/test/java/com/accounting/pl/api/repository/ContractRepositoryTest.java` — `@DataJpaTest`, `@AutoConfigureTestDatabase(replace = NONE)`, `@ActiveProfiles("in-memory")`; the cases of AC-4, in the style of `DepartmentRepositoryTest`.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS; `ContractRepositoryTest` passes all cases, including the unique-constraint violation and the missing-`salary` violation

### Step 3 — Mapping: ContractMapper and its unit test

**Depends on:** Step 1.

**Changes:**

- `pl/src/main/java/com/accounting/pl/api/mapper/ContractMapper.java` — `@Mapper(componentModel = "spring", config = MapperConfiguration.class)`: `toDto`, `toEntity`, `updateEntity` with the hex, set and default rules of the Solution, using `@Named` helpers with a `contract` prefix; the five server-set fields ignored.
- `pl/src/test/java/com/accounting/pl/api/mapper/ContractMapperTest.java` — plain JUnit on `ContractMapperImpl`; the cases of AC-5.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS with no MapStruct errors; `ContractMapperTest` passes; `ContractMapperImpl.java` exists in `pl/target/generated-sources/annotations/com/accounting/pl/api/mapper/` with `@Component`

### Step 4 — Backend: service

**Depends on:** Steps 2–3.

**Changes:**

- `pl/src/main/java/com/accounting/pl/api/service/ContractService.java` — `save`, `findAll`, `findByUuid`, `update`, `delete` with the Department semantics (`COMPANY_ID`, last row + 1 including deleted rows, soft delete, `CURRENT` reads, `@Transactional` on the writes, constructor injection with `@Autowired`).

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS; `grep -rn "10000" pl/src/main` matches only `PlConstants.java`

### Step 5 — API: controller and tests

**Depends on:** Step 4.

**Changes:**

- `pl/src/main/java/com/accounting/pl/api/controller/ContractController.java` — `@RestController` on `/api/pl/v1/contract` with the five endpoints; 404 through `ResponseEntity`; no exception handler, no OpenAPI annotation.
- `pl/src/test/java/com/accounting/pl/api/ContractApiTest.java` — `@SpringBootTest`, `@AutoConfigureMockMvc`, `@ActiveProfiles("in-memory")`; table cleared before and after each test; exactly five tests, one per endpoint, covering AC-6 to AC-10.
- `pl/src/test/java/com/accounting/pl/api/SwaggerEnabledApiTest.java` — extend `apiDocsDescribePlApi` with the two contract paths (AC-12).

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS; Surefire shows `ContractApiTest` with 5 tests, `ContractMapperTest`, `ContractRepositoryTest`, the 31 existing tests, no failures or skips
>
> Run: `grep -rn "ControllerAdvice\|ExceptionHandler" pl/src; git diff main --stat -- ` the Position and Department controller, service, mapper, repository and entity files
> Expected: no output
