---
type: Dev Intent
title: HT-7 Implement API pl/v1/position CRUD - Intent
description: What HT-7 asks for - a Position CRUD API in the PL module - and what is still open
tags: [pl, position, crud, intent]
generated: { by: process:dev-context, at: 2026-11-30T18:46:32Z }
updated: { by: process:dev-context, at: 2026-11-30T18:46:32Z }
---

# HT-7: Implement API pl/v1/position CRUD - Intent

**Ticket:** HT-7 (Task, To Do, Medium, no assignee, no estimate). **Date:** 2026-11-30.
**Sources:** Jira HT-7 (description only: no ACs, no linked tickets, no Confluence links); HLD [PL container](../../../../Target%20Architecture%20%28HLD%29/v1/Containers/PL.md); LLD [PL Overview](../../../../System%20Architecture%20%28LLD%29/PL/00.%20Overview.md); LLD [Utilities Overview](../../../../System%20Architecture%20%28LLD%29/utilities/00.%20Overview.md); the existing `Position` DTO in `utilities/rest-helper` (HT-4). No approved design exists for HT-7. The developer gave no extra words beyond the ticket.

## Problem

PL has only a dummy API (`POST /api/dummy`). Positions are one of the registers the HLD says PL manages, but there is no way to create, read, change or delete one. The ticket asks for the first real PL resource.

## What better looks like

PL stores positions in a `position` table and exposes CRUD for them at `pl/v1/position`, carried as the rest-helper `Position` DTO. The ticket lays out the pieces it expects:

- a `PositionEntity` over the SQL given in the ticket, extending an abstract `BaseEntity` mapped superclass (id, seqNum, recordState, companyId, createdAt, updatedAt, lastActionBy), "using JPA specifications";
- the table added as a Liquibase change in `schema.sql`;
- `PositionRepository`, `PositionService`, `PositionController`;
- MapStruct mapping in both directions, with the policies the ticket lists (processor paths, one shared `@MapperConfig`, Spring component model, UUID from/to Long as a hex string);
- no custom error handling for now.

## Who and what is affected

The PL container (`pl/`) and, as its consumer, the accounting team through the API. The rest-helper DTO contract is read, not changed. Other modules are not touched.

## Out of scope

Stated: custom error handling. Nothing else is stated; the other registers (departments, contracts, employees) are not mentioned.

## Constraints

- Stack and conventions: Java 17, Spring Boot 3.5.16, Hibernate, Liquibase, Lombok; constructor injection with `@Autowired` on `private final` fields; packages all lowercase.
- The tenant id comes from the JWT; nothing tenant-specific is hardcoded. The ticket gives no JWT handling.
- Build and test with `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`.

## Decisions from the developer (2026-11-30)

1. **Names:** the repository layer uses `PositionEntity`; the service and controller use `Position` from rest-helper.
2. **UUID:** the DTO `uuid` is the hex form of `id` (`Long.toHexString`, `Long.parseLong(uuid, 16)`).
3. **Dependency:** HT-7 adds rest-helper to `pl/pom.xml`.
4. **Tenant:** until security exists the company id is a constant `COMPANY_ID = 10000` (five digits); later it comes from the JWT.
5. **`id` and `seqNum`:** both are assigned in the service layer by the same rule: take the last created row of the company (ordered by `id` descending, first row), add 1, or use 1 when there is none. So `id` is not a database auto-increment and the changeset keeps `id` without `AUTO_INCREMENT`. The `id` rule will change later to include server number, company id and a random part. This approach will be the same for most entities.
6. **Audit fields:** the time zone is set at database level; `created_at` takes its default from the database. `updated_at` and `last_action_by` stay null for now.
7. **"JPA specifications":** JPA annotations only. No Hibernate-only features, so the database can change without a big refactor. This rule applies to all database-level code.

8. **Race:** two parallel creates reading the same last row is ignored for now; it will be handled later.
9. **Delete:** soft delete, setting `record_state` to DELETED. I take it that reads then hide deleted rows (see the open question).
10. **Path:** `/api/{module}/v1/{objectType}`, here `/api/pl/v1/position`.
11. **Database types:** `record_state` is mapped with `@Enumerated(EnumType.STRING)`; the `UNSIGNED` columns stay in the script; the script may be changed where needed.
12. **Acceptance criteria:** repository-level tests, plus API integration tests with one test per endpoint.

## Open questions

- **Deleted rows on read.** I take it that get-by-id and list skip rows with `record_state` DELETED, and that deleting an already deleted row is not special-cased. Say if you want otherwise.
- **H2 and `UNSIGNED`.** Tests run on H2. If H2 rejects `UNSIGNED` or `ENUM`, the plan will adapt the script or the test setup (you allowed script changes) without a stop. Nothing is asked here.
