---
type: Implementation Report
title: HT-18 Implement API pl/v1/address and city CRUD - Report
description: Living report for HT-18, the Address and City CRUD APIs in the PL module
tags: [pl, address, city, crud, report]
generated: { by: process:dev-context, at: 2026-12-02T14:18:09Z }
updated: { by: process:dev-context, at: 2026-12-02T14:18:09Z }
---

# HT-18: Implement API pl/v1/address and city CRUD — Report

| Field  | Value                                                                                                          |
| ------ | -------------------------------------------------------------------------------------------------------------- |
| Ticket | HT-18 |
| Branch | `feat/HT-18-address-crud-api` |
| PR     | —                                                                                                              |
| Author | davitabovyan |
| Status | 🔄 In Progress |
| Phase  | 🎯 Context ✅ · 🚀 Ceremony ✅ · 📋 Plan ✅ · 🔨 Implement ✅ · 🧪 Test ✅ · 📝 Document 🔄 · 🏁 Completion ⏳ |

## Progress

| #   | Step         | Status     | Notes | Test | Docs |
| --- | ------------ | ---------- | ----- | ---- | ---- |
| 1 | DTO: rest-helper Address, drop City | ✅ Done | As planned. `Address` is now `(uuid, name, countryCode, postalCode, addressDetails)`, `City.java` deleted; no `City` reference left in rest-helper or pl; `mvn clean install` of rest-helper succeeded and the installed jar holds `Address.class` and no `City.class`. | ✅ |  |
| 2 | Data: Liquibase changeset and entity | ✅ Done | As planned. Changeset `pl:6` creates `address` exactly as in the plan (no `city` column, no named constraint); `AddressEntity` has no superclass, `Long id` with `IDENTITY`. Build passed, 83 tests, no `org.hibernate`. The log line for `pl::6` was not read; Step 3 proves the table through its tests. | ✅ |  |
| 3 | Data: repository and its tests | ✅ Done | Repository with `findByIdAndCompanyId` and `findAllByCompanyId`; `AddressRepositoryTest` has 8 cases (AC-5 plus growing ids). First run: 3 errors, because with `IDENTITY` ids `save` inserts at once, so the `NOT NULL` violation is thrown by `save`, not by `flush` as in the other repository tests; the database behaved correctly, the tests were rewritten to expect it from `save`. Rerun passed: 91 tests, 0 failures. This also proves Liquibase created `address` (`pl:6`). | ✅ |  |
| 4 | Mapping: AddressMapper | ✅ Done | As planned. `AddressMapper` generated `AddressMapperImpl` with `@Component`; `toEntity` and `updateEntity` ignore `id` and `companyId`; `toDto` turns the id into a hex uuid. Built together with the Step 5 service in one run (91 tests, 0 failures). The `ERROR` lines in the build log are database violations the existing tests provoke on purpose. | ✅ |  |
| 5 | Backend: service | ✅ Done | As planned. `AddressService` scopes every lookup to `COMPANY_ID` through `findByIdAndCompanyId`, lets the database assign the id, removes the row on delete; `grep -rn 10000 pl/src/main` matches only `PlConstants`. Build passed, 91 tests. | ✅ |  |
| 6 | API: controller and tests | ✅ Done | As planned. `AddressController` at `/api/pl/v1/address` (five endpoints, no exception handler, no OpenAPI annotation); `AddressApiTest` has 5 tests, one per endpoint; `SwaggerEnabledApiTest` also asserts the two address paths and that `/api/pl/v1/address/city` does not exist. Build passed: 96 tests (83 existing + 8 repository + 5 API), 0 failures. Greps clean: no `ControllerAdvice`/`ExceptionHandler`, no `org.hibernate`, `10000` only in `PlConstants`, no Position/Department/Contract/Employee file changed. | ✅ |  |

<!--
Status values : ⏳ Pending · 🔄 Active · ✅ Done · ⚠️ Blocked · ⏭️ Skipped
Test / Docs   : ✅ done · — not applicable · (empty) = not yet run
-->

## Stage Metrics

<!-- dev-metrics-stage:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the stage's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the stage. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem stages without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 6m 20s · Wait: 1h 48m 10s · Unclassified: 9s

| Stage | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| context | 2026-12-02T14:18:11.074Z | 2026-12-02T15:42:52.978Z | 1h 24m 42s | 22s | 1h 24m 20s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| ceremony | 2026-12-02T15:42:53.035Z | 2026-12-02T15:44:37.477Z | 1m 44s | 38s | 1m 7s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| plan | 2026-12-02T15:44:37.532Z | 2026-12-02T15:46:07.786Z | 1m 30s | 46s | 44s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| implement | 2026-12-02T15:46:15.859Z | 2026-12-02T16:10:56.236Z | 24m 40s | 2m 57s | 21m 42s | unavailable | unavailable | from_tracking_start | 1 | 1 | ⚠️ failed check |
| test | 2026-12-02T16:10:56.303Z | unavailable | unavailable | 1m 37s | 17s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| document | unavailable | unavailable | unavailable | 0s | 0s | unavailable | unavailable | from_tracking_start | 0 | 0 | — |
| completion | unavailable | unavailable | unavailable | 0s | 0s | unavailable | unavailable | from_tracking_start | 0 | 0 | — |

Quality (recorded inventory): findings 5 · open 1 · PR findings 0 · critical 0 · debt 0 · tests written 13 · latest failed cases 0 · failed test runs 1. Counts describe recorded coverage, not a quality score; kind/severity/resolution breakdowns are in [stat.json](stat.json).
<!-- dev-metrics-stage:end -->

## Step Metrics

<!-- dev-metrics-step:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the step's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the step. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem steps without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 6m 20s · Wait: 1h 48m 10s · Unclassified: 9s

| Step | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| step-01: DTO: rest-helper Address, drop City | 2026-12-02T15:46:16.274Z | 2026-12-02T15:46:35.139Z | 19s | 19s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-02: Data: Liquibase changeset and entity | 2026-12-02T15:46:35.207Z | 2026-12-02T15:47:05.749Z | 31s | 31s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-03: Data: repository and its tests | 2026-12-02T15:47:05.793Z | 2026-12-02T15:47:54.539Z | 49s | 49s | 0s | unavailable | unavailable | from_tracking_start | 1 | 1 | ⚠️ failed check |
| step-04: Mapping: AddressMapper | 2026-12-02T15:47:54.657Z | 2026-12-02T15:48:21.511Z | 27s | 27s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-05: Backend: service | 2026-12-02T15:48:21.631Z | 2026-12-02T15:48:32.290Z | 11s | 11s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-06: API: controller and tests | 2026-12-02T15:48:32.404Z | 2026-12-02T15:49:13.294Z | 41s | 41s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
<!-- dev-metrics-step:end -->

## Review Findings

| ID  | Stage | Origin | Kind | Deviation type | Severity | Classification | Finding | Evidence | Resolution | TD  | Decision |
| --- | ----- | ------ | ---- | -------------- | -------- | -------------- | ------- | -------- | ---------- | --- | -------- |
| RF-001 | test | implementation-review | deviation | extension | medium | introduced | Address ids come from the database (`IDENTITY`, `AUTO_INCREMENT`), not the custom id generator the Conventions describe, and `AddressEntity` does not extend `BaseEntity`; nothing in the docs marks this as temporary. | `@pl` review of `AddressEntity.java:19`, `schema.sql` `pl:6`; developer decision in intent (2026-12-02, "keep as it is for now") | open | — | Chosen by the developer; Document stage records it as an Address-only interim exception beside the Conventions "interim ids" row and the PL LLD, and notes that ids are not tenant-prefixed. Closes as `doc-updated` there. |
| RF-002 | test | implementation-review | design | — | low | advisory | A non-hex uuid throws `NumberFormatException` in `AddressService.find` and answers 500, as in every other register. | `AddressService.java:67` | accepted | — | No error handling by ticket decision (HT-12 covers it). Attributed to the ticket text and the developer's earlier decision. |
| RF-003 | test | implementation-review | design | — | low | advisory | `AddressMapper.updateEntity` copies nulls: a PUT missing `name`, `countryCode` or `addressDetails` hits the `NOT NULL` column (500), and a missing `postalCode` clears the stored value. | `AddressMapper.java:22` | accepted | — | Same full-replace behaviour as the other registers (known interim item). Document stage states it for Address. |
| RF-004 | test | implementation-review | improve | — | low | introduced | Cross-company access was tested only for GET; PUT and DELETE of another company's id were not. | `AddressApiTest.java` PUT and DELETE tests | fixed | — | Added a 404 assertion and an unchanged-row assertion for the other company's id to the existing PUT and DELETE tests (still 5 test methods). `mvn clean verify` BUILD SUCCESS, 96 tests, 0 failures (check `test-build-pl-02`). |
| RF-005 | test | implementation-review | improve | — | low | introduced | The "no city path" assertion covered only `/api/pl/v1/address/city`. | `SwaggerEnabledApiTest.java:46` | fixed | — | Also asserts `/api/pl/v1/city` does not exist; build and 96 tests pass (check `test-build-pl-02`). |

<!-- One row per underlying issue; see patterns/review-gate.md. Empty means no recorded findings, not proof of review. -->

Review coverage: `@pl` read every new Address file, the changeset, the DTO and the tests against the Department chain, the plan and the Conventions (JPA-only annotations, tenancy scoping, hex conversion, structure, AC coverage). Two info notes were not recorded as rows: no `readOnly` transactions on reads and a fully qualified `PlConstants` reference in `AddressRepositoryTest`, both copied from the Department chain. No architecture audit: one module, no new boundary. Verdict: no critical or high findings; RF-001 stays open until Document.

## Implementation Notes

- Ceremony: HT-18 was assigned to the developer and moved To Do to In Progress by `@scrum-master` after the developer said to skip the label check (the ticket has no labels, estimate or sprint). `@scrum-master` did not re-read the status after the transition. Follow-up ticket for pagination: HT-19.

### Step 1 — DTO: rest-helper Address, drop City

As planned. `Address` is now `(uuid, name, countryCode, postalCode, addressDetails)`, `City.java` deleted; no `City` reference left in rest-helper or pl; `mvn clean install` of rest-helper succeeded and the installed jar holds `Address.class` and no `City.class`.

### Step 2 — Data: Liquibase changeset and entity

As planned. Changeset `pl:6` creates `address` exactly as in the plan (no `city` column, no named constraint); `AddressEntity` has no superclass, `Long id` with `IDENTITY`. Build passed, 83 tests, no `org.hibernate`. The log line for `pl::6` was not read; Step 3 proves the table through its tests.

### Step 3 — Data: repository and its tests

Repository with `findByIdAndCompanyId` and `findAllByCompanyId`; `AddressRepositoryTest` has 8 cases (AC-5 plus growing ids). First run: 3 errors, because with `IDENTITY` ids `save` inserts at once, so the `NOT NULL` violation is thrown by `save`, not by `flush` as in the other repository tests; the database behaved correctly, the tests were rewritten to expect it from `save`. Rerun passed: 91 tests, 0 failures. This also proves Liquibase created `address` (`pl:6`).

### Step 4 — Mapping: AddressMapper

As planned. `AddressMapper` generated `AddressMapperImpl` with `@Component`; `toEntity` and `updateEntity` ignore `id` and `companyId`; `toDto` turns the id into a hex uuid. Built together with the Step 5 service in one run (91 tests, 0 failures). The `ERROR` lines in the build log are database violations the existing tests provoke on purpose.

### Step 5 — Backend: service

As planned. `AddressService` scopes every lookup to `COMPANY_ID` through `findByIdAndCompanyId`, lets the database assign the id, removes the row on delete; `grep -rn 10000 pl/src/main` matches only `PlConstants`. Build passed, 91 tests.

### Step 6 — API: controller and tests

As planned. `AddressController` at `/api/pl/v1/address` (five endpoints, no exception handler, no OpenAPI annotation); `AddressApiTest` has 5 tests, one per endpoint; `SwaggerEnabledApiTest` also asserts the two address paths and that `/api/pl/v1/address/city` does not exist. Build passed: 96 tests (83 existing + 8 repository + 5 API), 0 failures. Greps clean: no `ControllerAdvice`/`ExceptionHandler`, no `org.hibernate`, `10000` only in `PlConstants`, no Position/Department/Contract/Employee file changed.

## Tech Debt

| #   | Description | Type | Tracker | Finding | Owner | Next action |
| --- | ----------- | ---- | ------- | ------- | ----- | ----------- |

<!--
Type values: blocker · dependency · cleanup · security · performance · ux
Tracker: fill in once a task is created (e.g. HT-XX), otherwise —
Rows are added here by the Implement stage (references/04-implement.md, tech debt while working on a step) as debt is discovered.
-->

## Test Results

| Project | Build | Tests | Typecheck | Lint | Written | Passed | Failed | Skipped | Evidence |
| ------- | ----- | ----- | --------- | ---- | ------- | ------ | ------ | ------- | -------- |
| pl | ✅ `mvn clean verify` BUILD SUCCESS | ✅ | n/a | n/a | 13 | 96 | 0 | 0 | 8 `AddressRepositoryTest`, 5 `AddressApiTest` (the `SwaggerEnabledApiTest` case was extended, not added); checks `test-build-pl-02` |
| rest-helper | ✅ `mvn clean verify` BUILD SUCCESS | — | n/a | n/a | 0 | — | 0 | — | check `test-build-rest-helper-01`; the module has no tests |

<!-- One row per non-overlapping project/suite scope, updated to its latest run.
Written = new test cases in this change, not files/assertions. Passed/Failed/Skipped
= latest runner case counts. Use unavailable when unknown, never infer counts from
exit status. Explicit 0 requires evidence; — is not measured. Evidence links runner
output and the diff supporting Written. Historical failed runs remain in stat.checks.
-->

## Documentation

| Doc / section | Tier | Action | Why | Done |
| ------------- | ---- | ------ | --- | ---- |

<!-- Written by the Document stage (references/06-document.md Step 3) before any doc
is touched; Done is ticked as @docs-writer returns each row. Tier is one from
Documentation/02 Structure.md. Action: new · updated · retired. Why points at the
plan Solution, an implementation note or an RF row. Empty means no doc impact was
identified, not that docs were skipped; say so in a line below the table. -->

## Efforts Spent

| Date | Phase | Human time | AI tokens | Notes |
| ---- | ----- | ---------- | --------- | ----- |
