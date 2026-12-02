---
type: Implementation Plan
title: HT-18 Implement API pl/v1/address CRUD - Plan
description: How the PL module gets an Address CRUD API at /api/pl/v1/address, with auto-increment ids and hard delete, after the city endpoint was dropped from the ticket
tags: [pl, address, crud, plan]
generated: { by: process:dev-plan, at: 2026-12-02T14:55:00Z }
updated: { by: process:dev-plan, at: 2026-12-02T14:55:00Z }
---

# HT-18: Implement API pl/v1/address CRUD — Plan

| Field   | Value                               |
| ------- | ----------------------------------- |
| Ticket  | HT-18                               |
| Intent  | [0-intent.md](0-intent.md)          |
| Branch  | `feat/HT-18-address-crud-api`       |
| Created | 2026-12-02                          |

## Solution

Repeat the Department chain for addresses, with the three differences the developer chose. `AddressEntity` does not extend `BaseEntity`: it has `id` (database `AUTO_INCREMENT`, `GenerationType.IDENTITY`), `name`, `countryCode`, `postalCode`, `addressDetails` and `companyId`. A Liquibase changeset `pl:6` creates the `address` table (the ticket's SQL with `city` replaced by `name VARCHAR(100) NOT NULL` and `country_code CHAR(3) NOT NULL`, plus `company_id MEDIUMINT UNSIGNED NOT NULL`). The rest-helper `Address` DTO becomes `Address(uuid, name, countryCode, postalCode, addressDetails)` and the `City` DTO is deleted. `AddressMapper` (MapStruct, shared `MapperConfiguration`) converts `id` to a hex uuid; `AddressService` scopes every read and write to `PlConstants.COMPANY_ID`, lets the database assign the id, and removes a row on delete; `AddressController` serves five endpoints at `/api/pl/v1/address`. The list returns every address of the company, unpaged ([HT-19](https://davitabovyan.atlassian.net/browse/HT-19) adds paging to all registers). Swagger docs pick the controller up without annotations. PL container, plus a contract change in `utilities/rest-helper`.

```mermaid
flowchart LR
    C(["HTTP client"]):::existing --> K["AddressController<br/>/api/pl/v1/address"]:::changed
    K -- "Address (rest-helper, changed)" --> S["AddressService<br/>COMPANY_ID, hard delete"]:::changed
    S --> M["AddressMapper<br/>uuid as hex"]:::changed
    S --> R["AddressRepository"]:::changed
    R --> E["AddressEntity (no BaseEntity)<br/>id IDENTITY"]:::changed
    R --> DB[("table address<br/>Liquibase pl:6")]:::changed
    K -. "generated docs" .-> SW["springdoc, in-memory only"]:::existing
    classDef changed fill:#176B54,stroke:#104D3C,color:#fff
    classDef existing fill:#2C3E50,stroke:#1A252F,color:#fff
```

Planning decisions:

- **Standalone tests-first Step 1 is skipped,** as in HT-7 to HT-17: tests for a layer cannot compile before its classes exist. Each step writes its tests with its code and its verification runs them.
- **`city` column is dropped** (intent decision 1): `address.name` is the city name and `country_code` the country. `AddressEntity` and the DTO have no city field.
- **Id on create:** the body's `uuid` is ignored; the database assigns the id and the response carries its hex. The entity id is a `Long` so JPA can tell a new row from a stored one.
- **Update** changes `name`, `countryCode`, `postalCode` and `addressDetails`, never `id` or `companyId`.
- **Delete** is a hard delete: row removed, 204; an unknown id, or one of another company, answers 404.
- **Responses:** create and update 200 with the `Address`; missing row 404 through `ResponseEntity`.
- **Tests** use `@ActiveProfiles("in-memory")`; each API test class clears its table before and after each test. A mapper unit test is skipped: the mapper has only plain fields and the hex conversion, which the API test already proves.
- **No architecture audit:** same layers and boundaries as the audited Position chain; one module; the DTO change is a record in a shared library nothing else uses (checked by grep; the Employee DTO carries addresses as id strings).
- **Docs** (PL LLD, utilities LLD DTO table, README, Conventions) are written in the Document stage.
- **Risk:** H2 in MySQL mode must accept `AUTO_INCREMENT` and `CHAR(3)`; if it rejects one, Step 2 adapts it with a note.

## Acceptance Criteria

- [ ] `AC-1` — `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify` ends BUILD SUCCESS: the 83 existing tests and all new tests pass, none skipped.
- [ ] `AC-2` — `schema.sql` has changeset `pl:6` creating table `address` with `id BIGINT UNSIGNED NOT NULL PRIMARY KEY AUTO_INCREMENT`, `name`, `country_code`, `postal_code`, `address_details` and `company_id`, no `city` column, and a rollback; Liquibase applies it on the test database without error.
- [ ] `AC-3` — `AddressEntity` does not extend `BaseEntity`, maps the six columns with `jakarta.persistence` only, and `grep -rn "org.hibernate" pl/src` finds nothing; no `CityEntity`, `CityRepository`, `CityService`, `CityController` or `city` table exists in `pl/`.
- [ ] `AC-4` — The rest-helper `Address` record is `Address(uuid, name, countryCode, postalCode, addressDetails)`, `City.java` is gone from `utilities/rest-helper`, and `mvn -f utilities/rest-helper/pom.xml clean install` succeeds.
- [ ] `AC-5` — Repository tests exist and pass for: save and read back all fields with a database-assigned id, the two company-scoped finders, a missing `name`, `country_code` or `address_details` being rejected by the database, and a missing `postal_code` being accepted.
- [ ] `AC-6` — `POST /api/pl/v1/address` with name, countryCode, postalCode and addressDetails answers 200 with a `uuid` equal to the hex of the new row's id and the same fields; the row has `company_id` 10000; a second POST gets a higher id; a `uuid` in the body is ignored.
- [ ] `AC-7` — `GET /api/pl/v1/address/{uuid}` returns all fields of that address; an unknown uuid, or an address of another company, answers 404.
- [ ] `AC-8` — `GET /api/pl/v1/address` returns every address of company 10000 in one unpaged list and none of another company.
- [ ] `AC-9` — `PUT /api/pl/v1/address/{uuid}` changes `name`, `countryCode`, `postalCode` and `addressDetails` and keeps `uuid`; an unknown uuid answers 404.
- [ ] `AC-10` — `DELETE /api/pl/v1/address/{uuid}` answers 204, the row is gone from the table, and a following GET answers 404; deleting an unknown uuid answers 404.
- [ ] `AC-11` — The address API tests hold exactly one test per endpoint (five) and pass.
- [ ] `AC-12` — Under the `in-memory` profile `/v3/api-docs` lists `/api/pl/v1/address` and `/api/pl/v1/address/{uuid}` and no city path (asserted in `SwaggerEnabledApiTest`); no controller carries an OpenAPI annotation; `grep -rn "ControllerAdvice\|ExceptionHandler" pl/src` finds nothing; `10000` appears in `pl/src/main` only in `PlConstants`.
- [ ] `AC-13` — The other four APIs are unchanged: `git diff main --stat` shows no change to the Position, Department, Contract or Employee controllers, services, mappers, repositories or entities.

## Dependencies

- The rest-helper change (Step 1) must be built and installed locally (`mvn install`) before `pl/` compiles against it.

## Steps

### Step 1 — DTO: rest-helper Address, drop City

**Changes:**

- `utilities/rest-helper/src/main/java/com/accounting/resthelper/payroll/v1/dto/Address.java` — `record Address(String uuid, String name, String countryCode, String postalCode, String addressDetails)`; the `city` component goes.
- `utilities/rest-helper/src/main/java/com/accounting/resthelper/payroll/v1/dto/City.java` — deleted.

**Verification:**

> Run: `grep -rnE "\bCity\b" utilities/rest-helper/src pl/src` — Expected: no output
> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f utilities/rest-helper/pom.xml clean install`
> Expected: BUILD SUCCESS; the installed jar no longer holds `City.class` (`unzip -l` on the jar in `~/.m2`)

### Step 2 — Data: Liquibase changeset and entity

**Depends on:** Step 1.

**Changes:**

- `pl/src/main/resources/schema.sql` — append changeset `pl:6` creating `address` (`id BIGINT UNSIGNED NOT NULL PRIMARY KEY AUTO_INCREMENT`, `name VARCHAR(100) NOT NULL`, `country_code CHAR(3) NOT NULL`, `postal_code VARCHAR(6)`, `address_details VARCHAR(255) NOT NULL`, `company_id MEDIUMINT UNSIGNED NOT NULL`, InnoDB, `UTF8MB4`) with `--rollback DROP TABLE address;`. No named constraint, so no H2 name collision.
- `pl/src/main/java/com/accounting/pl/entity/AddressEntity.java` — `@Entity @Table(name = "address")`, Lombok `@Getter @Setter`, no superclass; `@Id @GeneratedValue(strategy = GenerationType.IDENTITY) Long id`, and `name`, `countryCode`, `postalCode`, `addressDetails`, `companyId` (`int`) with explicit `@Column` names.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS, 83 tests; the log shows Liquibase running `pl::6`; `grep -rn "org.hibernate" pl/src` prints nothing

### Step 3 — Data: repository and its tests

**Depends on:** Step 2.

**Changes:**

- `pl/src/main/java/com/accounting/pl/api/repository/AddressRepository.java` — `JpaRepository<AddressEntity, Long>` with `findByIdAndCompanyId(long id, int companyId)` and `findAllByCompanyId(int companyId)`.
- `pl/src/test/java/com/accounting/pl/api/repository/AddressRepositoryTest.java` — `@DataJpaTest`, `@AutoConfigureTestDatabase(replace = NONE)`, `@ActiveProfiles("in-memory")`; the cases of AC-5, in the style of `DepartmentRepositoryTest`.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS; `AddressRepositoryTest` passes all cases, including the three `NOT NULL` violations

### Step 4 — Mapping: AddressMapper

**Depends on:** Steps 1–2.

**Changes:**

- `pl/src/main/java/com/accounting/pl/api/mapper/AddressMapper.java` — `@Mapper(componentModel = "spring", config = MapperConfiguration.class)`: `toDto` (uuid as hex), `toEntity` (`id` and `companyId` ignored, so the database and the service set them) and `updateEntity` (only the four editable fields; `id` and `companyId` ignored).

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS with no MapStruct errors; `pl/target/generated-sources/annotations/com/accounting/pl/api/mapper/AddressMapperImpl.java` exists and has `@Component`

### Step 5 — Backend: service

**Depends on:** Steps 3–4.

**Changes:**

- `pl/src/main/java/com/accounting/pl/api/service/AddressService.java` — `save` (sets `companyId` to `COMPANY_ID`, lets the database assign the id), `findAll`, `findByUuid`, `update`, `delete` (removes the row, returns whether it existed); every lookup goes through `findByIdAndCompanyId`; `@Transactional` on the writes; constructor injection with `@Autowired`.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS; `grep -rn "10000" pl/src/main` matches only `PlConstants.java`

### Step 6 — API: controller and tests

**Depends on:** Step 5.

**Changes:**

- `pl/src/main/java/com/accounting/pl/api/controller/AddressController.java` — `@RestController` on `/api/pl/v1/address` with the five endpoints; 404 through `ResponseEntity`; no exception handler, no OpenAPI annotation.
- `pl/src/test/java/com/accounting/pl/api/AddressApiTest.java` — `@SpringBootTest`, `@AutoConfigureMockMvc`, `@ActiveProfiles("in-memory")`; table cleared before and after each test; exactly five tests, one per endpoint, covering AC-6 to AC-10.
- `pl/src/test/java/com/accounting/pl/api/SwaggerEnabledApiTest.java` — extend `apiDocsDescribePlApi` with the two address paths and assert that no `city` path exists (AC-12).

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS; Surefire shows `AddressApiTest` with 5 tests, `AddressRepositoryTest`, the 83 existing tests, no failures or skips
>
> Run: `grep -rn "ControllerAdvice\|ExceptionHandler" pl/src; git diff main --stat -- pl/src/main/java/com/accounting/pl/api pl/src/main/java/com/accounting/pl/entity | grep -E "Position|Department|Contract|Employee"`
> Expected: no output
