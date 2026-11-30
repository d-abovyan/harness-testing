---
type: Dev Intent
title: HT-4 Create rest-helper utility module - Intent
description: What HT-4 asks for, for whom, its edges and the open questions, captured before planning
tags: [dev, ht-4, rest-helper, utilities, intent]
generated: { by: process:dev-context, at: 2026-11-30T12:10:00Z }
updated: { by: process:dev-context, at: 2026-11-30T12:40:00Z }
---

# HT-4: Create rest-helper utility module

**Ticket:** HT-4 (Story, To Do, assigned to Davit Abovyan, labels implementation, rest-helper, spring-boot) · **Date:** 2026-11-30

**Sources:** Jira HT-4 via `@scrum-master` (no acceptance criteria, no linked tickets, no Confluence links); [Code Conventions](../../../Engineering%20Guide/01%20Conventions.md) (DTOs live in a `rest-helper` module imported as a pom dependency); [System Overview](../../../Target%20Architecture%20%28HLD%29/v1/System%20Overview.md); the archived [HT-1 intent](../../archive/%5BHT-1%5D%20Init%20Spring%20Boot%20app%20for%20Payroll%20module/impl/0-intent.md), which deferred `rest-helper` to this ticket. No approved design exists. The developer's answers of 2026-11-30 (below) override the ticket where they differ.

## Problem

Modules (PL, GL, IV, FA, RP) are separate codebases and deployment units, and they will call each other's REST APIs. There is no shared place for the DTOs those calls exchange, so each module would have to redefine them. The ticket's own framing: "Create rest-helper utility module to hold DTO's to be used in cross module apis".

## What better looks like

A `utilities/` folder in this repo, holding three standalone Maven modules, each with its own pom and version, importable as a pom dependency by PL, GL and the others: `rest-helper`, `exceptions`, `utils`.

- `exceptions` and `utils` are empty skeletons: a pom, no classes.
- `rest-helper` has `{application}/v1/` for all five applications (payroll, generalLedger, inventory, fixedAssets, report), each with packages `base`, `enum`, `dto`, `rest`. Only payroll gets content now.
- `base` and `rest` keep the package structure only. The implementation comes after the payroll controller exists.
- Enums: `State` (CREATED, APPROVED), `VacationType` (REGULAR, DAY_OFF), `SickLeaveType` (ILLNESS, MATERNITY_LEAVE), `PaymentMethod` (CASH, BANK).
- Payroll DTOs are Java **records**, not classes. `BaseDto` is dropped entirely, and nothing extends anything. Instead:
  - every DTO has a `String uuid` field;
  - every DTO the ticket says extends `NamedDto` (Department, Position, Contract, Absence, Vacation, SickLeave, UnpaidLeave) carries `seqNum`, `name`, `description` as its own fields. Records cannot extend, so Vacation, SickLeave and UnpaidLeave also repeat the Absence fields (`startAt`, `endAt`, `workingDays`);
  - the other fields are as the ticket lists them: Department, Position, Contract, City, Address, Payment, Employee, Absence, Vacation, SickLeave, UnpaidLeave, Period, Timesheet, Payslip;
  - `Department` and `Employee` keep referencing each other.
- Money fields use `Long`. The last two digits are cents, applied at calculation and in the UI.
- The ticket's typos are fixed: Position, positions, `SickLeave continueFor`, revenue center.

## Who and what is affected

Developers of every module that will consume these DTOs; first PL (`pl/`, `@pl`), later GL, IV, FA, RP. The HLD shows no shared-library container, so this is a build-time library, not a deployable one. Nothing in `pl/` changes.

## Out of scope

- Any `base` or `rest` implementation (HTTP client, endpoint calls): added after the payroll controller exists.
- Tests: added later.
- Wiring PL or any module to the new dependency (assumed, not stated).
- DTO content for applications other than payroll.

## Constraints

- Java 17, Maven, Spring Boot 3, Lombok where useful (not needed for records); group id `com.accounting`.
- Dates are `ZonedDateTime` at UTC+4; ids are `Long`.
- Records follow the Conventions rule for DTOs with no custom logic.
- Three standalone poms: no parent or aggregator.
- Build and test commands exist only for `pl/`; none exists for `utilities/` yet.
- General rule from the developer: a suspected typo is asked about first, in every module. Here the developer already said to fix the listed ones.
- Kanban project: no sprint, estimates ignored.

## Open questions

None open. Settled by the developer on 2026-11-30 ("go, use your defaults"):

1. The package `enum` is named `enums` in every application, because `enum` is a reserved Java keyword.
2. `uuid` is on every record.
3. Package root `com.accounting.resthelper`; artifactIds `rest-helper`, `exceptions`, `utils`; group `com.accounting`; version `0.0.1-SNAPSHOT`.
4. Timesheet `day1`..`day31` stay `Integer` (hours per day).
