---
type: Dev Intent
title: HT-16 Implement API pl/v1/contract CRUD - Intent
description: What HT-16 asks for - a Contract CRUD API in the PL module, built like the Position and Department APIs - and what is still open
tags: [pl, contract, crud, intent]
generated: { by: process:dev-context, at: 2026-12-01T10:28:19Z }
updated: { by: process:dev-context, at: 2026-12-01T10:28:19Z }
---

# HT-16: Implement API pl/v1/contract CRUD - Intent

**Ticket:** HT-16 (Task, To Do, Medium, unassigned, no estimate, no Epic, no links). **Date:** 2026-12-01.
**Sources:** Jira HT-16 (description summarised below; no acceptance criteria, no Confluence links); the archived intents and reports of [HT-7](../../archive/%5BHT-7%5D%20Implement%20API%20pl-v1-position%20CRUD/impl/0-intent.md) (Position) and [HT-8](../../archive/%5BHT-8%5D%20Implement%20API%20pl-v1-department%20CRUD/impl/0-intent.md) (Department), the pattern this ticket repeats; HLD [PL container](../../../Target%20Architecture%20%28HLD%29/v1/Containers/PL.md) (contracts are one of the registers); LLD [PL Overview](../../../System%20Architecture%20%28LLD%29/PL/00.%20Overview.md); the `Contract` DTO in `utilities/rest-helper`; the Conventions guide (money, "At" fields). No approved design exists. The developer gave no words beyond the ticket.

The ticket text: add `ContractEntity` (fields through `BaseEntity` included) matching the given `contract` table SQL, "using JPA specifications", extending the abstract `BaseEntity`; `ContractRepository` (`JpaRepository<ContractEntity, Long>`); `ContractService` (main CRUD through the repository) where "only one position per contract will be for now, so the position value will be mapped to Set with one value"; `ContractController` (the API); no custom error handling for now. The table has the `department` columns minus `head`, plus `salary SMALLINT UNSIGNED NOT NULL`, `weekly_hours TINYINT UNSIGNED NOT NULL DEFAULT 40`, `vacation_per_year TINYINT UNSIGNED NOT NULL DEFAULT 20`, `department BIGINT UNSIGNED` and `position BIGINT UNSIGNED` (both nullable), and the constraint `uq_contract_company_id_seqNum`.

## Problem

PL has Position and Department registers, but contracts, the third register (and the one that carries salary, weekly hours and vacation per year, which the timesheet and salary calculation need), have no API.

## What better looks like

PL stores contracts in a `contract` table and exposes CRUD for them at `/api/pl/v1/contract`, carried as the rest-helper `Contract` DTO (`salary`, `weeklyHours`, `vacationPerYear`, `department` uuid, `positions` as a set of uuids), built the same way as the Position and Department APIs.

## Who and what is affected

The PL container (`pl/`) and, through the API, the accounting team. The rest-helper DTO is read, not changed. Other modules are not touched.

## Out of scope

Stated: custom error handling; more than one position per contract (for now). Not stated: employees, timesheets, salary calculation, any link check between a contract and its department or position.

## Constraints

- Everything decided for HT-7 and HT-8 carries over unless the developer says otherwise: lowercase packages, Lombok, constructor injection with `@Autowired`, JPA annotations only, `application.yaml` only, MapStruct with the shared `@MapperConfig`, DTO `uuid` is the hex of the `Long` id, tests on the `in-memory` profile with `@ActiveProfiles`, Swagger docs generated with no hand-written annotations.
- `createdAt` and `updatedAt` are `ZonedDateTime` from `BaseEntity` (the "At" fields); nothing new to decide there.
- H2 keeps constraint names schema-wide; this ticket's constraint name `uq_contract_company_id_seqNum` already contains the table name, so it should not collide.
- Conventions: money is stored as `Long` with the last two digits as cents; hours, days and counts are `Integer`.

## Decisions from the developer (2026-12-01)

Answered "all is right" to the nine open questions, which reads as accepting what the intent proposed:

1. **Stray "C":** dropped; the changeset ends like `position` and `department` do.
2. **Salary size:** the column is widened to `BIGINT UNSIGNED` (the intent's recommendation; the answer was a general "all is right" to an either/or question, flagged at sign-off). This is a deliberate difference from the ticket SQL, `salary SMALLINT UNSIGNED`, so the `Long` salary in cents of the DTO and the money convention fit.
3. **Position as a set:** reading gives a set of one hex uuid, or an empty set when `position` is null; saving takes the set's one value, or null for an empty or missing set; a set with two or more values fails with an exception (HTTP 500).
4. **Defaults:** `weekly_hours` 40 and `vacation_per_year` 20 are applied in the mapper when the DTO value is null.
5. **References:** `department` and `position` are stored as the `Long` of the hex uuid, nullable, with no existence check and no foreign key.
6. **Same rules as Position and Department:** path `/api/pl/v1/contract` (POST, GET list, GET, PUT, DELETE by uuid); `PlConstants.COMPANY_ID`; `id` and `seqNum` as last row plus 1 (or 1), deleted rows included; soft delete; `CURRENT` reads only; 404 through `ResponseEntity`; `updated_at` and `last_action_by` stay null; update changes `name`, `description`, `salary`, `weeklyHours`, `vacationPerYear`, `department` and the position, never `id` or `seqNum`; a copy of the `DepartmentService` pattern, no shared base class.
7. **Schema:** changeset `pl:4` with the ticket's SQL as adjusted above (MySQL types kept, no `AUTO_INCREMENT`, constraint name `uq_contract_company_id_seqNum` as given). If H2 rejects the column `position` or `TINYINT UNSIGNED`, the plan adapts it with a note.
8. **Acceptance criteria:** derived by Plan as for HT-7 and HT-8.
9. **Ticket hygiene:** not blocking.

## Open questions

None.
