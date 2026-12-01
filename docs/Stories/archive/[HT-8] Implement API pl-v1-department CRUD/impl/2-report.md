---
id: 4b708d7a
type: Implementation Report
title: HT-8 Implement API pl/v1/department CRUD - Report
description: Living implementation report for HT-8, the Department CRUD API in the PL module
tags: [pl, department, crud, report]
generated: { by: process:dev-context, at: 2026-12-01T08:39:01Z }
updated: { by: process:dev-context, at: 2026-12-01T08:39:01Z }
---

# HT-8: Implement API pl/v1/department CRUD — Report

| Field  | Value                                                                                                          |
| ------ | -------------------------------------------------------------------------------------------------------------- |
| Ticket | HT-8                                                                                             |
| Branch | `feat/HT-8-department-crud-api`                                                     |
| PR     | —                                                                                                              |
| Author | davitabovyan                                                                                  |
| Status | ✅ Complete |
| Phase  | 🎯 Context ✅ · 🚀 Ceremony ✅ · 📋 Plan ✅ · 🔨 Implement ✅ · 🧪 Test ✅ · 📝 Document ✅ · 🏁 Completion ✅ |

## Progress

| #   | Step         | Status     | Notes | Test | Docs |
| --- | ------------ | ---------- | ----- | ---- | ---- |
| 1   | Data: Liquibase changeset and entity | ✅ Done | pl:3 and entity; constraint renamed for H2 (developer decision) | ✅ | ✅ |
| 2   | Data: repository and its tests | ✅ Done | repository and 8 repository tests green | ✅ | ✅ |
| 3   | Mapping: DepartmentMapper | ✅ Done | mapper generated; build green | ✅ | ✅ |
| 4   | Backend: service | ✅ Done | service added; build green | ✅ | ✅ |
| 5   | API: controller and tests | ✅ Done | controller, 5 API tests, Swagger path check; 31 tests green | ✅ | ✅ |

<!--
Status values : ⏳ Pending · 🔄 Active · ✅ Done · ⚠️ Blocked · ⏭️ Skipped
Test / Docs   : ✅ done · — not applicable · (empty) = not yet run
-->

## Stage Metrics

<!-- dev-metrics-stage:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the stage's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the stage. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem stages without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 10m 20s · Wait: 49m 43s · Unclassified: 1s

| Stage | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| context | 2026-12-01T08:39:01.876Z | 2026-12-01T08:43:08.839Z | 4m 7s | 0s | 4m 7s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| ceremony | 2026-12-01T08:43:08.881Z | 2026-12-01T08:45:46.763Z | 2m 38s | 26s | 2m 12s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| plan | 2026-12-01T08:45:46.814Z | 2026-12-01T08:53:36.088Z | 7m 49s | 42s | 7m 7s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| implement | 2026-12-01T08:53:36.132Z | 2026-12-01T09:22:46.799Z | 29m 11s | 4m 37s | 24m 33s | unavailable | unavailable | from_tracking_start | 1 | 1 | ⚠️ failed check |
| test | 2026-12-01T09:22:46.844Z | 2026-12-01T09:32:20.170Z | 9m 33s | 54s | 8m 40s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| document | 2026-12-01T09:32:20.217Z | 2026-12-01T09:37:59.535Z | 5m 39s | 3m 15s | 2m 24s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| completion | 2026-12-01T09:37:59.579Z | 2026-12-01T09:39:05.788Z | 1m 6s | 27s | 40s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |

Quality (recorded inventory): findings 7 · open 0 · PR findings 5 · critical 0 · debt 0 · tests written 13 · latest failed cases 0 · failed test runs 0. Counts describe recorded coverage, not a quality score; kind/severity/resolution breakdowns are in [stat.json](stat.json).
<!-- dev-metrics-stage:end -->

## Step Metrics

<!-- dev-metrics-step:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the step's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the step. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem steps without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 10m 20s · Wait: 49m 43s · Unclassified: 1s

| Step | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| step-01: Data: Liquibase changeset and entity | 2026-12-01T08:53:36.401Z | 2026-12-01T09:15:43.972Z | 22m 8s | 1m 27s | 20m 40s | unavailable | unavailable | from_tracking_start | 1 | 1 | ⚠️ failed check |
| step-02: Data: repository and its tests | 2026-12-01T09:15:44.014Z | 2026-12-01T09:16:41.042Z | 57s | 57s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-03: Mapping: DepartmentMapper | 2026-12-01T09:16:41.088Z | 2026-12-01T09:17:19.469Z | 38s | 38s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-04: Backend: service | 2026-12-01T09:17:19.521Z | 2026-12-01T09:17:48.377Z | 29s | 29s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-05: API: controller and tests | 2026-12-01T09:17:48.445Z | 2026-12-01T09:18:53.538Z | 1m 5s | 1m 5s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
<!-- dev-metrics-step:end -->

## Review Findings

| ID  | Stage | Origin | Kind | Deviation type | Severity | Classification | Finding | Evidence | Resolution | TD  | Decision |
| --- | ----- | ------ | ---- | -------------- | -------- | -------------- | ------- | -------- | ---------- | --- | -------- |
| RF-007 | document | doc-consistency | docs | — | low | introduced | Four wording gaps: the PL index bullet missed "Swagger docs"; the Conventions Verification line did not name the Swagger-disabled test as the exception to `@ActiveProfiles`; the LLD row "Position number limit" also covers departments; the "Errors" row named a null `name` only for PUT | `PL/index.md`; `01 Conventions.md`; `PL/00. Overview.md` | doc-updated | — | All four corrected; consistency review otherwise found no contradictions (31 tests, endpoints, schema, links agree) |
| RF-006 | document | hld-audit | deviation | omission | low | introduced | `updated_at` and `last_action_by` are never written on update or soft delete, though the HLD defines an updated-at field; the columns exist and stay null | `DepartmentService.java`; `System Overview.md` Time | accepted | — | Developer decision on record: for Position (HT-7 intent decision 6, 2026-11-30) and repeated for departments (HT-8 intent decision 3, 2026-12-01) these columns stay null for now; `last_action_by` needs the JWT (HT-10) |
| RF-001 | test | pr-review | design | — | low | advisory | `desired_size` is `SMALLINT UNSIGNED` while `desiredSize` is an `Integer`: a value above 65535 or below 0 fails at the database (HTTP 500) | `DepartmentEntity`, `schema.sql` pl:3 | accepted | — | Falls under "no error handling for now" (HT-12); the Document stage records the 0 to 65535 limit next to the `seq_num` limit |
| RF-002 | test | pr-review | design | — | low | advisory | A non-hex or over-63-bit hex `uuid` or `head` throws `NumberFormatException` in `Long.parseLong`, so the API answers 500; a null `head` passes through all three mapper methods | `DepartmentMapper` | accepted | — | Same as the accepted non-hex uuid behaviour (HT-12); no fix in this ticket |
| RF-003 | test | pr-review | design | — | low | advisory | `updateEntity` copies nulls (no `NullValuePropertyMappingStrategy`), so PUT is a full replace: a PUT without `head` or `name` gives a 500 from the NOT NULL columns, and without `description`, `costCenter`, `revenueCenter` or `desiredSize` clears them; same as Position | `DepartmentMapper`, `MapperConfiguration` | accepted | — | Matches Position and the "no error handling" decision; the Document stage notes PUT as full replace; a partial update would be a shared decision for all mappers |
| RF-004 | test | pr-review | improve | — | low | advisory | Small test gaps and style: the PUT test does not assert the id is unchanged (implied by the uuid in the response), the create test checks `head` only as `ff`, the tests use fully qualified `PlConstants` and `JsonPath` instead of imports | `DepartmentApiTest.java`, `DepartmentRepositoryTest.java` | accepted | — | Optional polish; coverage meets AC-4 to AC-10 |
| RF-005 | test | pr-review | docs | — | info | advisory | H2 constraint names are schema-wide: the ticket SQL reused `uq_company_id_seqNum`, which broke `pl:3` on H2; the constraint was renamed (developer decision), and future tables must name their constraints `uq_<table>_...` | `schema.sql` | accepted | — | Developer decision 2026-12-01 (option 1); the Document stage records the rule in the PL LLD and Conventions |

<!-- One row per underlying issue; see patterns/review-gate.md. Empty means no recorded findings, not proof of review. -->

## Implementation Notes

- Ceremony: HT-8 was already assigned to the authenticated user and in To Do; moved to In Progress.

_Added for every step — a brief confirmation for smooth steps, detailed notes for surprises, workarounds, or decisions made._

### Step 1 — Data: Liquibase changeset and entity

Appended changeset `pl:3` (table `department`, MySQL types kept, no AUTO_INCREMENT, rollback) and `DepartmentEntity`. **Divergence from the ticket SQL:** the first run failed on H2 with `Constraint "UQ_COMPANY_ID_SEQNUM" already exists`: H2 constraint names are schema-wide, and the ticket reuses the name of `position`'s constraint (MySQL names are per table). The developer chose to rename it (2026-12-01): `uq_department_company_id_seq_num`, otherwise as in the ticket. `mvn clean verify`: BUILD SUCCESS, 18 tests, Liquibase ran `pl::3`; no `org.hibernate` in `pl/src`. The first failed build is check step-01-build-run-01 in `stat.json`; the passing rerun has the same check name. Future tables copying the ticket SQL will need their own constraint names for the same reason.

### Step 2 — Data: repository and its tests

Added `DepartmentRepository` (three derived queries) and `DepartmentRepositoryTest` (`@DataJpaTest`, `@ActiveProfiles("in-memory")`, 8 cases: save/read of all fields, unique `(company_id, seq_num)`, last-by-id, empty, state filters (2), created_at default with updated_at and last_action_by null, missing `head` rejected). `mvn clean verify`: 26 tests, 0 failures, BUILD SUCCESS.

### Step 3 — Mapping: DepartmentMapper

Added `DepartmentMapper` (`componentModel = "spring"`, shared `MapperConfiguration`; `toDto`, `toEntity`, `updateEntity`; `uuid` and `head` as hex with null-safe `head` helpers). `mvn clean verify`: BUILD SUCCESS, 26 tests, no MapStruct errors; `DepartmentMapperImpl` generated with `@Component`. Behaviour is covered by the API tests in Step 5.

### Step 4 — Backend: service

Added `DepartmentService` (copy of the `PositionService` semantics: `COMPANY_ID`, id and seqNum as last row + 1 including deleted rows, soft delete, `CURRENT` reads, `@Transactional` writes, constructor injection). `mvn clean verify`: BUILD SUCCESS, 26 tests; `grep 10000 pl/src/main` matches only `PlConstants.java`; no Position file touched. Behaviour is covered by the API tests in Step 5.

### Step 5 — API: controller and tests

Added `DepartmentController` (five endpoints on `/api/pl/v1/department`; 200, 204, 404 via `ResponseEntity`; constructor injection; no exception handler, no OpenAPI annotation), `DepartmentApiTest` (`@SpringBootTest`, MockMvc, `@ActiveProfiles("in-memory")`, table cleared before and after each test, exactly five tests) and two `department` path assertions in `SwaggerEnabledApiTest`. `mvn clean verify`: 31 tests (18 existing, 8 repository, 5 API), 0 failures, BUILD SUCCESS. grep finds no `ControllerAdvice`/`ExceptionHandler`, `io.swagger` only in `OpenApiConfiguration`, no `org.hibernate`; the Position files are unchanged versus `main`.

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
| pl | ✅ `mvn -f pl/pom.xml clean verify` | ✅ | — | — | 13 | 31 | 0 | 0 | surefire: DepartmentRepositoryTest 8, DepartmentApiTest 5, PositionRepositoryTest 7, PositionApiTest 5, DummyApiTest 1, SwaggerEnabledApiTest 3, SwaggerDisabledByDefaultApiTest 2 (13 written by HT-8, plus two path assertions added to an existing Swagger test); checks test-build-run-01 in stat.json; the failed first build is step-01-build-run-01 (H2 constraint name) |

<!-- One row per non-overlapping project/suite scope, updated to its latest run.
Written = new test cases in this change, not files/assertions. Passed/Failed/Skipped
= latest runner case counts. Use unavailable when unknown, never infer counts from
exit status. Explicit 0 requires evidence; — is not measured. Evidence links runner
output and the diff supporting Written. Historical failed runs remain in stat.checks.
-->

## Documentation

| Doc / section | Tier | Action | Why | Done |
| ------------- | ---- | ------ | --- | ---- |
| `docs/System Architecture (LLD)/PL/00. Overview.md` (component diagram and table, Record lifecycle, Contracts, Constraints, Tests) | LLD | updated | The Department chain, the `department` table (`pl:3`, `head`, cost and revenue centres, desired size), the five department endpoints, `head` as hex uuid without an existence check, the `desired_size` limit (0 to 65535), PUT as full replace, the renamed constraint, 31 tests (RF-001 to RF-003, RF-005) | ✅ |
| `pl/README.md` (intro) | App README | updated | Names the Position API only; the Department API now exists | ✅ |
| `docs/Engineering Guide/01 Conventions.md` (new row) | Eng Guide | updated | Constraint names must be unique per table (`uq_<table>_...`) because H2 constraint names are schema-wide; developer decision 2026-12-01 (RF-005) | ✅ |

<!-- Written by the Document stage (references/06-document.md Step 3) before any doc
is touched; Done is ticked as @docs-writer returns each row. Tier is one from
Documentation/02 Structure.md. Action: new · updated · retired. Why points at the
plan Solution, an implementation note or an RF row. Empty means no doc impact was
identified, not that docs were skipped; say so in a line below the table. -->

## Efforts Spent

| Date | Phase | Human time | AI tokens | Notes |
| ---- | ----- | ---------- | --------- | ----- |

## Completion

- Date: 2026-12-01
- Archive: `docs/Stories/archive/[HT-8] Implement API pl-v1-department CRUD/`
- PR title: `feat(pl): add department crud api at /api/pl/v1/department`
- Tech debt: none raised by this ticket.
- External actions (developer answered "yes"): HT-8 moved to Done. No tech-debt tickets (none raised).
