---
id: 028f0622
type: Convention
title: Code Conventions
description: Java, Spring, data and collaboration rules every module follows
tags: [conventions, java, spring]
generated: { by: artisyn-harness/4.2, at: 2026-11-29T11:00:00Z }
updated: { by: process:dev-document, at: 2026-12-02T16:15:54Z }
---

# Code Conventions

Rules every module (`gl/`, `pl/`, `iv/`, `fa/`, `rp/`) follows. Only `pl/` is scaffolded, so a rule is a documented team decision unless its Status says observed, and none is enforced by tooling yet. Read `Documentation/01 Principles.md` for how docs are written.

## Java and Spring

| Concern             | Rule                                                                                                                                                                                                           | Source                          | Status                |
| ------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------- | --------------------- |
| Configuration files | Use `application.yaml`, never `application.properties`                                                                                                                                                         | Confluence HD: Codding conventions | Documented team decision |
| Bean injection      | Inject service beans through `private final` fields and an `@Autowired` constructor                                                                                                                            | Confluence HD: Codding conventions | Documented team decision |
| DTOs                | Use a Java `record` for a DTO when no custom logic is expected, for example data fetched from the DB (part of an entity or a join result) and passed to a controller. Cross-module DTOs have no inheritance, start with `String uuid`, and refer to another DTO by its uuid `String` under the same field name, never by holding the DTO | Confluence HD: Codding conventions; HT-4 | Observed in HT-4 (`utilities/rest-helper`) |
| Package names       | Java package names are lowercase in every module, for example `enums` (not `enum`, a reserved keyword)                                                                                                         | HT-4 developer decision         | Observed in HT-4      |
| Boilerplate         | Use Lombok `@Getter` and `@Setter` on every object that is not a record                                                                                                                                        | Confluence HD: Codding conventions | Documented team decision |
| Entities and models | Every class in the `entity` package has a counterpart in the `model` package. DTOs live in a separate utilities library imported as a pom dependency                                                | Confluence HD: Codding conventions | Documented team decision |
| Schema init mode    | When `schema.sql` is the Liquibase changelog, set `spring.sql.init.mode: never`; otherwise Spring Boot runs it as its own SQL script                                                                           | HT-1 implementation             | Observed in HT-1      |
| API path            | REST endpoints live under `/api/{module}/v1/{objectType}`, for example `/api/pl/v1/position`                                                                                                                   | HT-7 developer decision         | Observed in HT-7      |
| Persistence code    | Entities and repositories use JPA annotations and Spring Data only, no Hibernate-specific API, so the database or JPA provider can change                                                                      | HT-7 developer decision         | Observed in HT-7      |
| Local run on H2     | Run a module locally without MySQL through the Spring profile `in-memory` (`application-in-memory.yaml` sets the H2 datasource and enables the springdoc docs) plus the opt-in Maven profile of the same name, which adds H2 at runtime scope. The default stays MySQL 8 | HT-14 developer decision | Observed in HT-14 |
| API documentation   | Document the REST API with springdoc-openapi, generated from the controllers, with no hand-written OpenAPI annotations on endpoints; endpoints added later are documented the same way. For now it is switched on only under the `in-memory` Spring profile: `springdoc.api-docs.enabled` and `springdoc.swagger-ui.enabled` are `false` by default | HT-15 developer decision | Observed in HT-15 |
| Mapping             | Use MapStruct. Add `mapstruct-processor` as an annotation processor and `lombok-mapstruct-binding`, listing Lombok before MapStruct in the processor path. Set default policies once in a shared `@MapperConfig`, not on every mapper | Confluence HD: Codding conventions | Documented team decision |

## Data, identity and time

| Concern    | Rule                                                                                                                                                                                                                                             | Source                                  | Status                   |
| ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | --------------------------------------- | ------------------------ |
| Schema     | All schemas, with primary and foreign keys and indexes, go into `schema.sql` under the module's main resources folder, versioned through Liquibase                                                                                               | Confluence HD: Architecture decisions   | Documented team decision |
| Entity IDs | IDs are pre-generated, not database-generated: 1 digit server number (1–9; currently 1), 5 digits tenant id from the JWT `SecurityContext` (currently 10000), 5 digits epochDay, 7 digits `random.nextInt(10^8)`-based, so the value fits `BIGINT` / `Long` | Confluence HD: Architecture decisions   | Documented team decision |
| Delete     | Delete is a soft delete: the row stays and its `record_state` changes from `CURRENT` to `DELETED`; reads return `CURRENT` rows only. See the record lifecycle in the [PL overview](../System%20Architecture%20%28LLD%29/PL/00.%20Overview.md). Interim exception: Address is a hard delete, the row is removed (HT-18) | HT-7 developer decision; HT-18 developer decision | Observed in HT-7; Address exception observed in HT-18 |
| Interim company id and ids | Until security and the id generator exist, a module takes the company id from a constant (`PlConstants.COMPANY_ID` in `pl/`), and sets `id` and `seqNum` to the company's last row plus 1. The target is the Entity IDs row above and the JWT tenant id. Interim Address-only deviation: Address ids are assigned by the database (`GenerationType.IDENTITY`), are not tenant-prefixed and have no `seqNum` (HT-18, RF-001) | HT-7 developer decision; HT-18 developer decision | Observed in HT-7; Address exception observed in HT-18 |
| Constraint names | Name each unique or other constraint with the table name, `uq_<table>_<columns>` (for example `uq_department_company_id_seq_num`), because H2, the test database, keeps constraint names schema-wide while MySQL keeps them per table. The `position` table keeps its older name `uq_company_id_seqNum` | HT-8 developer decision | Observed in HT-8 |
| DTO uuid   | A DTO's `uuid` is the hex string of the entity's `Long` id (a pseudo UUID); it is not a random UUID                                                                                                                                              | HT-4 developer decision                 | Observed in HT-4         |
| Dates      | Use `ZonedDateTime` at UTC+4 for fields that record when a record was added or updated (created at, updated at, approved at), in code and in DB tables. Use `LocalDate` for fields that say which calendar day an object belongs to (vacation start or end date, invoice date). A field whose name ends in "At" is usually a `ZonedDateTime`; when a ticket or spec gives such a field as `LocalDate` or `LocalDateTime`, ask the developer to confirm before implementing | Confluence HD: Architecture decisions; HT-4 | Documented team decision, extended by HT-4 developer decision |
| Money      | Store money as `Long`; the last two digits are cents, applied at calculation and in the UI. Hours, days and counts are `Integer`                                                                                                                 | HT-4 developer decision                 | Observed in HT-4         |
| Security   | JWT with a 1-day TTL carries authorization per object as `Long` read and write masks, one bit of 64 per object type of a module                                                                                                                  | Confluence HD: Architecture decisions   | Documented team decision |

## Verification

JUnit 5 with Spring Boot Test is in use in `pl/`, on in-memory H2 through the `in-memory` Spring profile, activated with `@ActiveProfiles("in-memory")` on the Spring test classes (the Swagger-disabled-by-default test is the exception: it uses no profile and sets H2 through test properties): repository tests with `@DataJpaTest` and API tests with MockMvc, one test per endpoint. `pl/` needs `rest-helper` installed first (see [pl/README.md](../../pl/README.md)). Build and test the module from the repository root with `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`. Each utilities project (`rest-helper`, `exceptions`, `utils`) builds with `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f utilities/<project>/pom.xml clean verify`; they have no tests yet. Other modules have no command yet. No lint or typecheck command is configured; do not assume one. Mockito comes with `spring-boot-starter-test` and is planned for unit tests (Confluence HD: Technical stack); no test uses it yet.

## Collaboration

- Commits use Conventional Commits `<type>(<scope>): <what>`, with the module name as scope.
- Branches are named `<type>/<ticket>-<slug>`; the ticket prefix is `HT`.
- The assistant never runs `git push`, deployments or Liquibase updates against a non-local database; it presents them as instructions. These restrictions come from `CLAUDE.md`.
