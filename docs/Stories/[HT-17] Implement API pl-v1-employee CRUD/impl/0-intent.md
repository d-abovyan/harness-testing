---
type: Dev Intent
title: HT-17 Implement API pl/v1/employee CRUD - Intent
description: What HT-17 asks for - an Employee CRUD API in the PL module, built like the Position, Department and Contract APIs - and what is still open
tags: [pl, employee, crud, intent]
generated: { by: process:dev-context, at: 2026-12-01T11:56:56Z }
updated: { by: process:dev-context, at: 2026-12-01T11:56:56Z }
---

# HT-17: Implement API pl/v1/employee CRUD - Intent

**Ticket:** HT-17 (Task, To Do, Medium, unassigned, no estimate, no Epic, no links). **Date:** 2026-12-01.
**Sources:** Jira HT-17 (summarised below; no acceptance criteria, no Confluence links); the archived intents and reports of [HT-7](../../archive/%5BHT-7%5D%20Implement%20API%20pl-v1-position%20CRUD/impl/0-intent.md), [HT-8](../../archive/%5BHT-8%5D%20Implement%20API%20pl-v1-department%20CRUD/impl/0-intent.md) and [HT-16](../../archive/%5BHT-16%5D%20Implement%20API%20pl-v1-contract%20CRUD/impl/0-intent.md), the pattern this ticket repeats; HLD [PL container](../../../Target%20Architecture%20%28HLD%29/v1/Containers/PL.md) (employees are one of the registers); LLD [PL Overview](../../../System%20Architecture%20%28LLD%29/PL/00.%20Overview.md); the `Employee` DTO and `PaymentMethod` enum in `utilities/rest-helper`; the Conventions guide (dates). No approved design exists. The developer gave no words beyond the ticket.

The ticket text: add `EmployeeEntity` (fields through `BaseEntity` included) matching the given `employee` table SQL, "using JPA specifications", extending the abstract `BaseEntity`; `EmployeeRepository` (`JpaRepository<EmployeeEntity, Long>`); `EmployeeService` (main CRUD through the repository); `EmployeeController` (the API); no custom error handling for now. The table has no `name`/`description`; it has `first_name VARCHAR(50) NOT NULL`, `last_name VARCHAR(50) NOT NULL`, `middle_name VARCHAR(50)`, `phone_number VARCHAR(15)`, `email VARCHAR(50)`, `payment ENUM('CASH','BANK') DEFAULT 'CASH'`, `registration_address` and `current_address BIGINT UNSIGNED` (nullable), `contract BIGINT UNSIGNED NOT NULL`, `start_date DATE NOT NULL`, `end_date DATE`, and the constraint `uq_employee_company_id_seqNum`.

## Problem

PL has the Position, Department and Contract registers, but employees, the register everything else points at (department heads, timesheets, absences, salary), have no API.

## What better looks like

PL stores employees in an `employee` table and exposes CRUD for them at `/api/pl/v1/employee`, carried as the rest-helper `Employee` DTO, built the same way as the other three APIs.

## Who and what is affected

The PL container (`pl/`) and, through the API, the accounting team. The rest-helper DTO is read, not changed. Other modules are not touched.

## Out of scope

Stated: custom error handling. Not stated: addresses (there is no address table or entity in PL), absences, timesheets, salary, any check that the referenced contract or addresses exist.

## Constraints

- Everything decided for HT-7, HT-8 and HT-16 carries over unless the developer says otherwise: lowercase packages, Lombok, constructor injection with `@Autowired`, JPA annotations only, `application.yaml` only, MapStruct with the shared `@MapperConfig`, DTO `uuid` is the hex of the `Long` id, tests on the `in-memory` profile with `@ActiveProfiles`, Swagger docs generated with no hand-written annotations, a copy of the existing service pattern (no shared base class).
- Dates: `start_date` and `end_date` are calendar days, so `LocalDate` (the DTO already uses `LocalDate`); `createdAt` and `updatedAt` stay `ZonedDateTime` from `BaseEntity`. No question there.
- The unique constraint `uq_employee_company_id_seqNum` already contains the table name, so it does not collide on H2 (the lesson from HT-8).

## Decisions from the developer (2026-12-01)

Answered "all is right" to the nine open questions, accepting what the intent proposed:

1. **Names:** `EmployeeEntity` in the repository layer; the rest-helper `Employee` in the service and controller.
2. **`payment`:** the entity uses the rest-helper enum `PaymentMethod` (`@Enumerated(EnumType.STRING)`); the DTO's string is converted by name; an unknown value fails with an exception (HTTP 500).
3. **`payment` default:** `CASH` is applied in the mapper when the DTO value is null, on create and update.
4. **References:** `contract`, `registration_address` and `current_address` are stored as the `Long` of the hex uuid, with no existence check and no foreign key; `contract` is `NOT NULL` (a create without it fails at the database, HTTP 500); the two addresses may be null.
5. **Dates:** `startDate` required, `endDate` optional, ISO dates in JSON (`LocalDate`); no check that the end is after the start.
6. **Text limits:** 50 characters for names and email, 15 for the phone number; longer values fail at the database (HTTP 500), no validation.
7. **Same rules as Position, Department and Contract:** path `/api/pl/v1/employee` (POST, GET list, GET, PUT, DELETE by uuid); `PlConstants.COMPANY_ID`; `id` and `seqNum` as last row of the company plus 1 (or 1), deleted rows included; soft delete; `CURRENT` reads only; 404 through `ResponseEntity`; `updated_at` and `last_action_by` stay null; update changes every DTO field except `uuid` and `seqNum`, never `id` or `seqNum`; PUT is a full replace (nulls are copied, except `payment`, which falls back to `CASH`); a copy of the existing service pattern, no shared base class.
8. **Schema:** changeset `pl:5` with the ticket's SQL as given (MySQL types kept, no `AUTO_INCREMENT`); if H2 rejects anything the plan adapts it with a note.
9. **Acceptance criteria:** derived by Plan as for the earlier three.

## Open questions

None.
