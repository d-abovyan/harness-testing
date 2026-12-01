---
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
| Status | 🔄 In Progress _(→ ✅ Complete, set by Completion)_                                                            |
| Phase  | 🎯 Context ✅ · 🚀 Ceremony ✅ · 📋 Plan ✅ · 🔨 Implement ✅ · 🧪 Test 🔄 · 📝 Document ⏳ · 🏁 Completion ⏳ |

## Progress

| #   | Step         | Status     | Notes | Test | Docs |
| --- | ------------ | ---------- | ----- | ---- | ---- |
| 1   | Data: Liquibase changeset and entity | ✅ Done | pl:3 and entity; constraint renamed for H2 (developer decision) |      |      |
| 2   | Data: repository and its tests | ✅ Done | repository and 8 repository tests green |      |      |
| 3   | Mapping: DepartmentMapper | ✅ Done | mapper generated; build green |      |      |
| 4   | Backend: service | ✅ Done | service added; build green |      |      |
| 5   | API: controller and tests | ✅ Done | controller, 5 API tests, Swagger path check; 31 tests green |      |      |

<!--
Status values : ⏳ Pending · 🔄 Active · ✅ Done · ⚠️ Blocked · ⏭️ Skipped
Test / Docs   : ✅ done · — not applicable · (empty) = not yet run
-->

## Stage Metrics

<!-- dev-metrics-stage:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the stage's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the stage. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem stages without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 5m 45s · Wait: 36m 54s · Unclassified: 1s

| Stage | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| context | 2026-12-01T08:39:01.876Z | 2026-12-01T08:43:08.839Z | 4m 7s | 0s | 4m 7s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| ceremony | 2026-12-01T08:43:08.881Z | 2026-12-01T08:45:46.763Z | 2m 38s | 26s | 2m 12s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| plan | 2026-12-01T08:45:46.814Z | 2026-12-01T08:53:36.088Z | 7m 49s | 42s | 7m 7s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| implement | 2026-12-01T08:53:36.132Z | unavailable | unavailable | 4m 37s | 23m 28s | unavailable | unavailable | from_tracking_start | 1 | 1 | ⚠️ failed check |
| test | unavailable | unavailable | unavailable | 0s | 0s | unavailable | unavailable | from_tracking_start | 0 | 0 | — |
| document | unavailable | unavailable | unavailable | 0s | 0s | unavailable | unavailable | from_tracking_start | 0 | 0 | — |
| completion | unavailable | unavailable | unavailable | 0s | 0s | unavailable | unavailable | from_tracking_start | 0 | 0 | — |

Quality (recorded inventory): findings 0 · open 0 · PR findings 0 · critical 0 · debt 0 · tests written unavailable · latest failed cases unavailable · failed test runs 0. Counts describe recorded coverage, not a quality score; kind/severity/resolution breakdowns are in [stat.json](stat.json).
<!-- dev-metrics-stage:end -->

## Step Metrics

<!-- dev-metrics-step:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the step's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the step. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem steps without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 5m 45s · Wait: 36m 54s · Unclassified: 1s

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
