---
type: Implementation Report
title: HT-16 Implement API pl/v1/contract CRUD - Report
description: Living implementation report for HT-16, the Contract CRUD API in the PL module
tags: [pl, contract, crud, report]
generated: { by: process:dev-context, at: 2026-12-01T10:28:19Z }
updated: { by: process:dev-context, at: 2026-12-01T10:28:19Z }
---

# HT-16: Implement API pl/v1/contract CRUD — Report

| Field  | Value                                                                                                          |
| ------ | -------------------------------------------------------------------------------------------------------------- |
| Ticket | HT-16                                                                                             |
| Branch | `feat/HT-16-contract-crud-api`                                                     |
| PR     | —                                                                                                              |
| Author | davitabovyan                                                                                  |
| Status | 🔄 In Progress _(→ ✅ Complete, set by Completion)_                                                            |
| Phase  | 🎯 Context ✅ · 🚀 Ceremony ✅ · 📋 Plan ✅ · 🔨 Implement ✅ · 🧪 Test ✅ · 📝 Document 🔄 · 🏁 Completion ⏳ |

## Progress

| #   | Step         | Status     | Notes | Test | Docs |
| --- | ------------ | ---------- | ----- | ---- | ---- |
| 1   | Data: Liquibase changeset and entity | ✅ Done | pl:4 and entity; H2 accepted the SQL | ✅ |      |
| 2   | Data: repository and its tests | ✅ Done | repository and 9 repository tests green | ✅ |      |
| 3   | Mapping: ContractMapper and its unit test | ✅ Done | mapper and 9 mapper unit tests green | ✅ |      |
| 4   | Backend: service | ✅ Done | service added; build green | ✅ |      |
| 5   | API: controller and tests | ✅ Done | controller, 5 API tests, Swagger path check; 54 tests green | ✅ |      |

<!--
Status values : ⏳ Pending · 🔄 Active · ✅ Done · ⚠️ Blocked · ⏭️ Skipped
Test / Docs   : ✅ done · — not applicable · (empty) = not yet run
-->

## Stage Metrics

<!-- dev-metrics-stage:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the stage's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the stage. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem stages without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 6m 12s · Wait: 16m 25s · Unclassified: 1s

| Stage | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| context | 2026-12-01T10:28:19.968Z | 2026-12-01T10:32:28.297Z | 4m 8s | 0s | 4m 8s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| ceremony | 2026-12-01T10:32:28.344Z | 2026-12-01T10:39:37.890Z | 7m 10s | 21s | 6m 48s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| plan | 2026-12-01T10:39:37.931Z | 2026-12-01T10:42:17.361Z | 2m 39s | 38s | 2m 2s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| implement | 2026-12-01T10:42:17.404Z | 2026-12-01T10:49:08.456Z | 6m 51s | 3m 50s | 3m 1s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| test | 2026-12-01T10:49:08.499Z | unavailable | unavailable | 1m 23s | 26s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| document | unavailable | unavailable | unavailable | 0s | 0s | unavailable | unavailable | from_tracking_start | 0 | 0 | — |
| completion | unavailable | unavailable | unavailable | 0s | 0s | unavailable | unavailable | from_tracking_start | 0 | 0 | — |

Quality (recorded inventory): findings 4 · open 0 · PR findings 4 · critical 0 · debt 0 · tests written 27 · latest failed cases 0 · failed test runs 0. Counts describe recorded coverage, not a quality score; kind/severity/resolution breakdowns are in [stat.json](stat.json).
<!-- dev-metrics-stage:end -->

## Step Metrics

<!-- dev-metrics-step:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the step's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the step. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem steps without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 6m 12s · Wait: 16m 25s · Unclassified: 1s

| Step | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| step-01: Data: Liquibase changeset and entity | 2026-12-01T10:42:17.665Z | 2026-12-01T10:43:01.129Z | 43s | 43s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-02: Data: repository and its tests | 2026-12-01T10:43:01.171Z | 2026-12-01T10:43:46.584Z | 45s | 45s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-03: Mapping: ContractMapper and its unit test | 2026-12-01T10:43:46.636Z | 2026-12-01T10:44:35.281Z | 49s | 49s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-04: Backend: service | 2026-12-01T10:44:35.324Z | 2026-12-01T10:45:13.255Z | 38s | 38s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-05: API: controller and tests | 2026-12-01T10:45:13.299Z | 2026-12-01T10:46:06.660Z | 53s | 53s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
<!-- dev-metrics-step:end -->

## Review Findings

| ID  | Stage | Origin | Kind | Deviation type | Severity | Classification | Finding | Evidence | Resolution | TD  | Decision |
| --- | ----- | ------ | ---- | -------------- | -------- | -------------- | ------- | -------- | ---------- | --- | -------- |
| RF-001 | test | pr-review | design | — | low | advisory | `weekly_hours` and `vacation_per_year` are `TINYINT UNSIGNED` (0 to 255) and `salary` is `BIGINT UNSIGNED`, but the entity and DTO use `Integer` and `Long`: a value above 255, or any negative value, passes the mapper and fails at MySQL (HTTP 500); H2 may accept it, so tests cannot catch it | `schema.sql` pl:4, `ContractEntity` | accepted | — | Falls under "no error handling for now" (HT-12); the Document stage records the limits |
| RF-002 | test | pr-review | improve | — | low | introduced | A PUT with `positions` or `department` null clears them (full replace) and the mapper tests covered only the non-null path; `toEntity` with a null department was not covered | `ContractMapperTest.java` | fixed | — | Two cases added (`toEntityWithNullDepartmentKeepsDepartmentNull`, `updateEntityWithNullPositionsAndDepartmentClearsThem`); clean verify: 56 tests, 0 failures (test-build-run-02) |
| RF-003 | test | pr-review | improve | — | low | advisory | `ContractMapperTest` builds `new ContractMapperImpl()`, which works only while the mapper has no injected collaborators | `ContractMapperTest.java` | accepted | — | Fine today (no `uses` in the shared config); would fail visibly if that changes |
| RF-004 | test | pr-review | improve | — | low | advisory | The second-company id 20000 is a literal in two tests | `ContractApiTest.java`, `ContractRepositoryTest.java` | accepted | — | Test-only, harmless; cleanup runs before and after each test |

<!-- One row per underlying issue; see patterns/review-gate.md. Empty means no recorded findings, not proof of review. -->

## Implementation Notes

- Ceremony: HT-16 was unassigned and in To Do; auto-assigned to the authenticated user and moved to In Progress.

_Added for every step — a brief confirmation for smooth steps, detailed notes for surprises, workarounds, or decisions made._

### Step 1 — Data: Liquibase changeset and entity

Appended changeset `pl:4` (table `contract`, MySQL types kept, no AUTO_INCREMENT, rollback; the trailing 'C' of the ticket SQL dropped and `salary` widened to `BIGINT UNSIGNED`, both as decided) and `ContractEntity`. `mvn clean verify`: BUILD SUCCESS, 31 tests, Liquibase ran `pl::4` on H2; the plan's H2 risk (column named `position`, `TINYINT UNSIGNED`) did not materialise; no `org.hibernate` in `pl/src`.

### Step 2 — Data: repository and its tests

Added `ContractRepository` (three derived queries) and `ContractRepositoryTest` (`@DataJpaTest`, `@ActiveProfiles("in-memory")`, 9 cases: save/read of all fields, unique `(company_id, seq_num)`, last-by-id, empty, state filters (2), created_at default, null salary rejected, null department and position). `mvn clean verify`: 40 tests, 0 failures, BUILD SUCCESS.

### Step 3 — Mapping: ContractMapper and its unit test

Added `ContractMapper` (`toDto`, `toEntity`, `updateEntity`; hex uuid and department, `position` as a set of one hex uuid (empty for null; two or more throw `IllegalArgumentException`), defaults 40 and 20 when null, on create and update) and `ContractMapperTest` (plain JUnit on `ContractMapperImpl`, 9 cases). `mvn clean verify`: 49 tests, 0 failures, BUILD SUCCESS; `ContractMapperImpl` generated with `@Component`.

### Step 4 — Backend: service

Added `ContractService` (copy of the `DepartmentService` semantics: `COMPANY_ID`, id and seqNum as last row + 1 including deleted rows, soft delete, `CURRENT` reads, `@Transactional` writes, constructor injection). `mvn clean verify`: BUILD SUCCESS, 49 tests; `grep 10000 pl/src/main` matches only `PlConstants.java`. Behaviour is covered by the API tests in Step 5.

### Step 5 — API: controller and tests

Added `ContractController` (five endpoints on `/api/pl/v1/contract`; 200, 204, 404 via `ResponseEntity`; constructor injection; no exception handler, no OpenAPI annotation), `ContractApiTest` (`@SpringBootTest`, MockMvc, `@ActiveProfiles("in-memory")`, table cleared before and after each test, exactly five tests) and two `contract` path assertions in `SwaggerEnabledApiTest`. `mvn clean verify`: 54 tests (31 existing, 9 repository, 9 mapper, 5 API), 0 failures, BUILD SUCCESS. grep finds no `ControllerAdvice`/`ExceptionHandler`, `io.swagger` only in `OpenApiConfiguration`, no `org.hibernate`; the Position and Department files are unchanged versus `main`.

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
| pl | ✅ `mvn -f pl/pom.xml clean verify` | ✅ | — | — | 27 | 56 | 0 | 0 | surefire after the review additions (56 tests): ContractRepositoryTest 9, ContractMapperTest 11, ContractApiTest 5, plus the 31 earlier tests; 25 cases written for the story plus 2 from the review fixes; plus two path assertions in an existing Swagger test; checks test-build-run-01 and test-build-run-02 in stat.json |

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
