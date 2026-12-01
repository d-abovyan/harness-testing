---
type: Dev Intent
title: HT-8 Implement API pl/v1/department CRUD - Intent
description: What HT-8 asks for - a Department CRUD API in the PL module, cloned from the Position API - and what is still open
tags: [pl, department, crud, intent]
generated: { by: process:dev-context, at: 2026-12-01T08:39:01Z }
updated: { by: process:dev-context, at: 2026-12-01T08:39:01Z }
---

# HT-8: Implement API pl/v1/department CRUD - Intent

**Ticket:** HT-8 (Task, To Do, Medium, assigned to you already, no estimate, no Epic). **Date:** 2026-12-01.
**Sources:** Jira HT-8 (description below; no acceptance criteria, no Confluence links; it `clones` HT-7, the Position CRUD, already Done); the archived [HT-7 intent](../../archive/%5BHT-7%5D%20Implement%20API%20pl-v1-position%20CRUD/impl/0-intent.md) and its report (the pattern this ticket repeats); HLD [PL container](../../../Target%20Architecture%20%28HLD%29/v1/Containers/PL.md); LLD [PL Overview](../../../System%20Architecture%20%28LLD%29/PL/00.%20Overview.md); the `Department` DTO in `utilities/rest-helper`. No approved design exists. The developer gave no words beyond the ticket.

The ticket text: add `DepartmentEntity` (fields through `BaseEntity` included) matching the given `department` table SQL, "using JPA specifications"; `DepartmentEntity` extends the abstract `BaseEntity`; create `DepartmentRepository` (`JpaRepository<DepartmentEntity, Long>`), `DepartmentService` (main CRUD through the repository) and `DepartmentController` (the API); no custom error handling for now. The table has the `position` columns plus `head BIGINT UNSIGNED NOT NULL`, `cost_center VARCHAR(20)`, `revenue_center VARCHAR(20)` and `desired_size SMALLINT UNSIGNED`.

## Problem

PL has one real resource, Position. Departments are the next register the HLD says PL manages, and timesheets are generated per department, but there is no way to create, read, change or delete a department.

## What better looks like

PL stores departments in a `department` table and exposes CRUD for them at `/api/pl/v1/department`, carried as the rest-helper `Department` DTO, built the same way as the Position API.

## Who and what is affected

The PL container (`pl/`) and, through the API, the accounting team. The rest-helper DTO contract is read, not changed. Other modules are not touched.

## Out of scope

Stated: custom error handling. Not stated: employees, contracts, timesheets, any link from a department to employees or positions.

## Constraints

- Everything decided for HT-7 carries over, unless the developer says otherwise: lowercase packages, Lombok, constructor injection with `@Autowired`, JPA annotations only (no Hibernate-specific API), `application.yaml` only, MapStruct with the shared `@MapperConfig`, DTO `uuid` is the hex of the `Long` id.
- Tests run on the `in-memory` profile (`@ActiveProfiles("in-memory")`); the Swagger docs are generated from the controller with no hand-written annotations (HT-15).
- Local `main` is 12 commits behind `origin/main` (HT-14 and HT-15 are not pulled); the developer should `git pull` before the branch is made.

## Decisions from the developer (2026-12-01)

Answered "yes to all" to the eight open questions as written:

1. **Names:** `DepartmentEntity` in the repository layer; the rest-helper `Department` in the service and controller.
2. **`head`:** the caller supplies the Employee uuid (hex), stored as a `Long`; no existence check and no foreign key (PL has no employee table); a create without `head` fails at the database (HTTP 500, no error handling).
3. **Same rules as Position:** path `/api/pl/v1/department` (POST, GET list, GET, PUT, DELETE by uuid); `PlConstants.COMPANY_ID`; `id` and `seqNum` as last row of the company plus 1 (or 1), deleted rows included; soft delete through `record_state`; reads see `CURRENT` rows only; 404 through `ResponseEntity` for a missing or deleted row; `updated_at` and `last_action_by` stay null; `created_at` from the database default.
4. **Update:** changes `name`, `description`, `head`, `costCenter`, `revenueCenter` and `desiredSize`, never `id` or `seqNum`.
5. **Shared code:** read as the recommended option, a copy of the `PositionService` pattern with no change to Position and no shared base class in this ticket (the answer to question 5 was a bare "yes" to an either/or question; flagged at sign-off).
6. **Schema:** new changeset `pl:3` in `schema.sql` with the ticket's SQL as given, MySQL types kept, no `AUTO_INCREMENT`.
7. **Acceptance criteria:** derived by Plan the way HT-7's were: repository tests, one API integration test per endpoint (five), table created by Liquibase, the behaviours above, Swagger docs listing the department endpoints, whole build green.
8. **Ticket hygiene:** not blocking.

## Open questions

None.
