---
type: Implementation Report
title: HT-7 Implement API pl/v1/position CRUD - Report
description: Living implementation report for HT-7, the Position CRUD API in the PL module
tags: [pl, position, crud, report]
generated: { by: process:dev-context, at: 2026-11-30T18:46:10Z }
updated: { by: process:dev-context, at: 2026-11-30T18:46:10Z }
---

# HT-7: Implement API pl/v1/position CRUD — Report

| Field  | Value                                                                                                          |
| ------ | -------------------------------------------------------------------------------------------------------------- |
| Ticket | HT-7                                                                                             |
| Branch | `feat/HT-7-position-crud-api`                                                     |
| PR     | —                                                                                                              |
| Author | davitabovyan                                                                                  |
| Status | 🔄 In Progress _(→ ✅ Complete, set by Completion)_                                                            |
| Phase  | 🎯 Context ✅ · 🚀 Ceremony ✅ · 📋 Plan ✅ · 🔨 Implement ✅ · 🧪 Test 🔄 · 📝 Document ⏳ · 🏁 Completion ⏳ |

## Progress

| #   | Step         | Status     | Notes | Test | Docs |
| --- | ------------ | ---------- | ----- | ---- | ---- |
| 1   | Build: rest-helper and MapStruct wiring | ✅ Done | pom wired; rest-helper installed to local .m2 |      |      |
| 2   | Data: Liquibase changeset and entities | ✅ Done | H2 accepted the script as written; no dbms fallback needed |      |      |
| 3   | Data: repository and its tests | ✅ Done | 7 repository tests green |      |      |
| 4   | Mapping: shared config and PositionMapper | ✅ Done | mapper generated, build green |      |      |
| 5   | Backend: service and constant | ✅ Done | service and COMPANY_ID done, build green |      |      |
| 6   | API: controller and integration tests | ✅ Done | controller and 5 API tests green; full build 13 tests |      |      |

<!--
Status values : ⏳ Pending · 🔄 Active · ✅ Done · ⚠️ Blocked · ⏭️ Skipped
Test / Docs   : ✅ done · — not applicable · (empty) = not yet run
-->

## Stage Metrics

<!-- dev-metrics-stage:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the stage's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the stage. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem stages without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 7m 45s · Wait: 10h 40m 23s · Unclassified: 19s

| Stage | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| context | 2026-11-30T18:46:10.947Z | 2026-11-30T19:23:20.505Z | 37m 10s | 31s | 36m 38s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| ceremony | 2026-11-30T19:23:30.439Z | 2026-12-01T05:07:50.274Z | 9h 44m 20s | 29s | 9h 43m 50s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| plan | 2026-12-01T05:07:53.623Z | 2026-12-01T05:28:04.275Z | 20m 11s | 2m 0s | 18m 11s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| implement | 2026-12-01T05:28:08.860Z | unavailable | unavailable | 4m 45s | 1m 43s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| test | unavailable | unavailable | unavailable | 0s | 0s | unavailable | unavailable | from_tracking_start | 0 | 0 | — |
| document | unavailable | unavailable | unavailable | 0s | 0s | unavailable | unavailable | from_tracking_start | 0 | 0 | — |
| completion | unavailable | unavailable | unavailable | 0s | 0s | unavailable | unavailable | from_tracking_start | 0 | 0 | — |

Quality (recorded inventory): findings 0 · open 0 · PR findings 0 · critical 0 · debt 3 · tests written unavailable · latest failed cases unavailable · failed test runs 0. Counts describe recorded coverage, not a quality score; kind/severity/resolution breakdowns are in [stat.json](stat.json).
<!-- dev-metrics-stage:end -->

## Step Metrics

<!-- dev-metrics-step:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the step's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the step. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem steps without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 7m 45s · Wait: 10h 40m 23s · Unclassified: 19s

| Step | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| step-01: Build: rest-helper and MapStruct wiring | 2026-12-01T05:28:22.075Z | 2026-12-01T05:29:08.229Z | 46s | 46s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-02: Data: Liquibase changeset and entities | 2026-12-01T05:29:08.283Z | 2026-12-01T05:29:53.878Z | 46s | 46s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-03: Data: repository and its tests | 2026-12-01T05:29:53.963Z | 2026-12-01T05:30:43.116Z | 49s | 49s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-04: Mapping: shared config and PositionMapper | 2026-12-01T05:30:43.188Z | 2026-12-01T05:31:22.793Z | 40s | 40s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-05: Backend: service and constant | 2026-12-01T05:31:22.856Z | 2026-12-01T05:32:06.285Z | 43s | 43s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-06: API: controller and integration tests | 2026-12-01T05:32:06.373Z | 2026-12-01T05:32:54.001Z | 48s | 48s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
<!-- dev-metrics-step:end -->

## Review Findings

| ID  | Stage | Origin | Kind | Deviation type | Severity | Classification | Finding | Evidence | Resolution | TD  | Decision |
| --- | ----- | ------ | ---- | -------------- | -------- | -------------- | ------- | -------- | ---------- | --- | -------- |

<!-- One row per underlying issue; see patterns/review-gate.md. Empty means no recorded findings, not proof of review. -->

## Implementation Notes

- Ceremony: HT-7 was unassigned and in To Do; auto-assigned to the authenticated user and moved to In Progress.

_Added for every step — a brief confirmation for smooth steps, detailed notes for surprises, workarounds, or decisions made._

### Step 1 — Build: rest-helper and MapStruct wiring

Added rest-helper, MapStruct 1.6.3 and the processor path (Lombok, lombok-mapstruct-binding, mapstruct-processor) to `pl/pom.xml`. Installed rest-helper with `mvn install` (local only). `mvn -f pl/pom.xml clean verify`: BUILD SUCCESS, DummyApiTest passes (1 test).

### Step 2 — Data: Liquibase changeset and entities

Appended changeset `pl:2` (table `position`, MySQL types kept, no AUTO_INCREMENT, rollback). Added `RecordState`, `BaseEntity` (`@MappedSuperclass`, `lastActionBy` is a `Long`, `createdAt` insertable/updatable false) and `PositionEntity`. `mvn clean verify`: Liquibase ran `pl::2` on H2 without error, BUILD SUCCESS, no `org.hibernate` in `pl/src/main`. The H2 risk from the plan (UNSIGNED, table name `position`, ENGINE clause) did not materialise at the DDL level; entity mapping is exercised in Step 3.

### Step 3 — Data: repository and its tests

Added `PositionRepository` (three derived queries) and `PositionRepositoryTest` (`@DataJpaTest`, `Replace.NONE`, 7 cases: save/read, unique `(company_id, seq_num)`, last-by-id, empty, state filters, created_at default with updated_at and last_action_by null). `mvn clean verify`: 8 tests, 0 failures, BUILD SUCCESS. The H2 unique-violation ERROR line in the log is the expected failure the unique-constraint test provokes.

### Step 4 — Mapping: shared config and PositionMapper

Added `MapperConfiguration` (`@MapperConfig`: `unmappedTargetPolicy = ERROR`, `injectionStrategy = CONSTRUCTOR`) and `PositionMapper` (`componentModel = "spring"`; `toDto`, `toEntity`, `updateEntity`; uuid via `Long.toHexString` / `Long.parseLong(uuid, 16)`). `mvn clean verify`: BUILD SUCCESS with no MapStruct errors; `PositionMapperImpl` generated with `@Component`. Behaviour is covered by the API tests in Step 6.

### Step 5 — Backend: service and constant

Added `PlConstants.COMPANY_ID = 10000` (only place the number appears in `pl/src/main`, checked with grep) and `PositionService` (save assigns id and seqNum as last row of the company plus 1, or 1; findAll and findByUuid read CURRENT rows only; update changes name and description; delete sets DELETED). `mvn clean verify`: BUILD SUCCESS, 8 tests. Known and accepted: concurrent saves can pick the same id (developer decision 8); a malformed uuid throws `NumberFormatException` (no error handling by decision). Behaviour is covered by the API tests in Step 6.

### Step 6 — API: controller and integration tests

Added `PositionController` (five endpoints on `/api/pl/v1/position`; 200, 204, 404 via `ResponseEntity`; constructor injection; no exception handler) and `PositionApiTest` (`@SpringBootTest` + MockMvc, exactly five tests, one per endpoint; table cleaned in `@BeforeEach`). `mvn clean verify`: 13 tests (7 repository, 5 API, 1 dummy), 0 failures, BUILD SUCCESS. `grep ControllerAdvice|ExceptionHandler pl/src` finds nothing; `grep org.hibernate pl/src` finds nothing.

## Tech Debt

| #   | Description | Type | Tracker | Finding | Owner | Next action |
| --- | ----------- | ---- | ------- | ------- | ----- | ----------- |
| TD-1 | Endpoints are unauthenticated and `COMPANY_ID` is the constant 10000; the HLD input contract expects JWT read/write masks and the tenant id from the JWT | security | — | — | Developer | Replace `PlConstants.COMPANY_ID` with the JWT value and add the mask checks when PL security is built |
| TD-2 | Id and `seqNum` use "last row + 1"; Conventions "Entity IDs" defines server digit, tenant, epochDay and random part. Concurrent creates can collide on id or `(company_id, seq_num)` | cleanup | — | — | Developer | Move to the pre-generated id rule and handle the race (developer decisions 5 and 8) |
| TD-3 | A malformed uuid (not hex) throws `NumberFormatException`, so the API answers 500; no error handling by decision | cleanup | — | — | Developer | Add error handling for the PL API (ticket said "for now") |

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
