---
id: 5a9db015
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
| Status | ✅ Complete |
| Phase  | 🎯 Context ✅ · 🚀 Ceremony ✅ · 📋 Plan ✅ · 🔨 Implement ✅ · 🧪 Test ✅ · 📝 Document ✅ · 🏁 Completion ✅ |

## Progress

| #   | Step         | Status     | Notes | Test | Docs |
| --- | ------------ | ---------- | ----- | ---- | ---- |
| 1   | Build: rest-helper and MapStruct wiring | ✅ Done | pom wired; rest-helper installed to local .m2 | ✅ | ✅ |
| 2   | Data: Liquibase changeset and entities | ✅ Done | H2 accepted the script as written; no dbms fallback needed | ✅ | ✅ |
| 3   | Data: repository and its tests | ✅ Done | 7 repository tests green | ✅ | ✅ |
| 4   | Mapping: shared config and PositionMapper | ✅ Done | mapper generated, build green | ✅ | ✅ |
| 5   | Backend: service and constant | ✅ Done | service and COMPANY_ID done, build green | ✅ | ✅ |
| 6   | API: controller and integration tests | ✅ Done | controller and 5 API tests green; full build 13 tests | ✅ | ✅ |

<!--
Status values : ⏳ Pending · 🔄 Active · ✅ Done · ⚠️ Blocked · ⏭️ Skipped
Test / Docs   : ✅ done · — not applicable · (empty) = not yet run
-->

## Stage Metrics

<!-- dev-metrics-stage:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the stage's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the stage. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem stages without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 15m 24s · Wait: 11h 13m 52s · Unclassified: 37s

| Stage | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| context | 2026-11-30T18:46:10.947Z | 2026-11-30T19:23:20.505Z | 37m 10s | 31s | 36m 38s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| ceremony | 2026-11-30T19:23:30.439Z | 2026-12-01T05:07:50.274Z | 9h 44m 20s | 29s | 9h 43m 50s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| plan | 2026-12-01T05:07:53.623Z | 2026-12-01T05:28:04.275Z | 20m 11s | 2m 0s | 18m 11s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| implement | 2026-12-01T05:28:08.860Z | 2026-12-01T05:42:36.969Z | 14m 28s | 4m 45s | 9m 42s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| test | 2026-12-01T05:42:44.320Z | 2026-12-01T05:47:11.847Z | 4m 28s | 2m 27s | 2m 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| document | 2026-12-01T05:47:19.172Z | 2026-12-01T06:12:33.162Z | 25m 14s | 4m 3s | 21m 11s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| completion | 2026-12-01T06:12:36.654Z | 2026-12-01T06:16:03.199Z | 3m 27s | 1m 8s | 2m 19s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |

Quality (recorded inventory): findings 13 · open 0 · PR findings 7 · critical 0 · debt 5 · tests written 12 · latest failed cases 0 · failed test runs 0. Counts describe recorded coverage, not a quality score; kind/severity/resolution breakdowns are in [stat.json](stat.json).
<!-- dev-metrics-stage:end -->

## Step Metrics

<!-- dev-metrics-step:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the step's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the step. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem steps without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 15m 24s · Wait: 11h 13m 52s · Unclassified: 37s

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
| RF-001 | test | pr-review | bug | — | high | introduced | Test isolation: PositionApiTest commits rows and cleared them only in `@BeforeEach`, so PositionRepositoryTest (same named H2) could see leftovers depending on class order | `PositionApiTest.java` review by @pl | fixed | — | Added `@AfterEach` cleanup; full build green and both surefire orders (alphabetical, reversealphabetical) green: 13 tests |
| RF-002 | test | pr-review | design | — | medium | introduced | `BaseEntity.id` is a primitive set by the service, so `save` runs merge (select then insert); on an id collision merge overwrites the existing row instead of failing | `PositionService.java:36`, `BaseEntity.java` | tech-debt | TD-2 | Folded into TD-2 (id rule and race, developer decisions 5 and 8); fix options: `Persistable` or `EntityManager.persist` |
| RF-003 | test | pr-review | design | — | medium | introduced | No time zone configuration: `createdAt` and `updatedAt` are `ZonedDateTime` over plain `TIMESTAMP`, the zone depends on the JVM default; the intent said it is set at database level but nothing in the repo does it | `application.yaml` (main and test) | tech-debt | TD-4 | Nothing writes `updated_at` yet; configure before it does |
| RF-011 | document | doc-consistency | docs | — | medium | introduced | Root `README.md` still said no module is scaffolded | `README.md:3` | doc-updated | — | Reworded to say only PL is scaffolded, with the Position CRUD API; verified by grep |
| RF-012 | document | doc-consistency | docs | — | low | introduced | The PL LLD used story-local labels TD-1 to TD-5 that no doc defines | `PL/00. Overview.md` Constraints | doc-updated | — | Labels dropped, plain wording kept, HT-9 linked for caching; grep finds no `TD-` in the doc |
| RF-013 | document | doc-consistency | docs | — | low | introduced | The `SMALLINT UNSIGNED` limit on `seq_num` (65535) was not mentioned | `PL/00. Overview.md` Constraints | doc-updated | — | Added a "Position number limit" row |
| RF-004 | test | pr-review | improve | — | low | introduced | POST create parses a body `uuid` that the service then overwrites, so a non-hex body uuid answers 500 | `PositionMapper.java:40` | accepted | — | Falls under "no error handling for now" (TD-3); mapper maps `id` from uuid as planned |
| RF-005 | test | pr-review | improve | — | low | introduced | AC-6 test did not assert the POST response `uuid` | `PositionApiTest.java` | fixed | — | Test now reads the POST response uuid and compares it with the hex of the new id; build green |
| RF-006 | test | pr-review | improve | — | low | introduced | Tests used the literal 10000 instead of `PlConstants.COMPANY_ID` | `PositionApiTest.java`, `PositionRepositoryTest.java` | fixed | — | Literals replaced, `grep -rn 10000 pl/src/test` finds nothing; build green |
| RF-007 | test | pr-review | improve | — | info | advisory | Read methods lack `@Transactional(readOnly = true)`; `record_state` is nullable with a default; `created_at` test does not re-read the entity; PUT with a null name hits the NOT NULL column | `PositionService.java`, `schema.sql:13` | accepted | — | Optional hardening, no bug today; PUT null name falls under "no error handling" (TD-3) |
| RF-008 | document | hld-audit | deviation | omission | low | introduced | HLD says EhCache is the application-level entity cache; `PositionEntity` has no cache annotation or region and nothing in `pl/` configures EhCache | `System Overview.md` Cross-cutting decisions; `pl/pom.xml:48` | tech-debt | TD-5 | Developer (2026-12-01): add a tech debt ticket for caching; not fixed in HT-7 |
| RF-009 | document | hld-audit | deviation | contradiction | medium | introduced | HLD says entity ids are pre-generated with server number, tenant id and epoch day; `PositionService.save` assigns last id + 1 | `System Overview.md` Identity; `System Sizing.md`; `PositionService.java:36` | tech-debt | TD-2 | Developer decision 5 in `0-intent.md` (2026-11-30): interim rule, to be replaced by server number, company id and a random part |
| RF-010 | document | hld-audit | deviation | extension | low | advisory | HLD does not describe the `position` table's `seq_num`, soft delete through `record_state` (CURRENT, DELETED) or `last_action_by`; nothing in it forbids them | `Containers/PL.md`; `schema.sql` `pl:2` | doc-updated | — | Developer (2026-12-01) accepted: documented in the PL LLD only, HLD untouched; LLD row done and consistency-reviewed |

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

### Test stage — acceptance check records

The first batch of AC records (`test-ac-02` to `test-ac-13` in `stat.json`) carries the previous criterion's evidence text, because of an off-by-one in the shell loop that recorded them; `test-ac-01` holds the correct AC-1 evidence. The correct records are `test-acv2-01` to `test-acv2-13`. The superseded records were not removed, since `stat.json` is not edited by hand.

## Tech Debt

| #   | Description | Type | Tracker | Finding | Owner | Next action |
| --- | ----------- | ---- | ------- | ------- | ----- | ----------- |
| TD-1 | Endpoints are unauthenticated and `COMPANY_ID` is the constant 10000; the HLD input contract expects JWT read/write masks and the tenant id from the JWT | security | HT-10 | — | Developer | Replace `PlConstants.COMPANY_ID` with the JWT value and add the mask checks when PL security is built |
| TD-2 | Id and `seqNum` use "last row + 1"; Conventions "Entity IDs" defines server digit, tenant, epochDay and random part. Concurrent creates can collide on id or `(company_id, seq_num)`, and because the service sets the primitive id, `save` merges and a collided id silently overwrites the row (RF-002) | cleanup | HT-11 | — | Developer | Move to the pre-generated id rule and handle the race (developer decisions 5 and 8) |
| TD-3 | A malformed uuid (not hex) throws `NumberFormatException`, so the API answers 500; no error handling by decision | cleanup | HT-12 | — | Developer | Add error handling for the PL API (ticket said "for now") |
| TD-4 | No time zone configuration for `ZonedDateTime` columns (RF-003); the zone follows the JVM default | cleanup | HT-13 | RF-003 | Developer | Configure the zone (JDBC time zone property or DB level) before `updated_at` is written |
| TD-5 | EhCache entity caching is not configured and `PositionEntity` has no cache region, though the HLD names EhCache the application-level entity cache (RF-008) | performance | HT-9 | RF-008 | Developer | Configure EhCache with JPA-level annotations for the registers, Position first |

<!--
Type values: blocker · dependency · cleanup · security · performance · ux
Tracker: fill in once a task is created (e.g. HT-XX), otherwise —
Rows are added here by the Implement stage (references/04-implement.md, tech debt while working on a step) as debt is discovered.
-->

## Test Results

| Project | Build | Tests | Typecheck | Lint | Written | Passed | Failed | Skipped | Evidence |
| ------- | ----- | ----- | --------- | ---- | ------- | ------ | ------ | ------- | -------- |
| pl | ✅ `mvn -f pl/pom.xml clean verify` | ✅ | — | — | 12 | 13 | 0 | 0 | surefire: PositionRepositoryTest 7, PositionApiTest 5, DummyApiTest 1 (12 written by HT-7, the 13th is the pre-existing dummy test); checks test-build-run-02 and test-order-* in stat.json |

<!-- One row per non-overlapping project/suite scope, updated to its latest run.
Written = new test cases in this change, not files/assertions. Passed/Failed/Skipped
= latest runner case counts. Use unavailable when unknown, never infer counts from
exit status. Explicit 0 requires evidence; — is not measured. Evidence links runner
output and the diff supporting Written. Historical failed runs remain in stat.checks.
-->

## Documentation

| Doc / section | Tier | Action | Why | Done |
| ------------- | ---- | ------ | --- | ---- |
| `docs/System Architecture (LLD)/PL/00. Overview.md` (components, flow, contracts, constraints, tests) | LLD | updated | Position chain, mapper, entities, endpoints, `pl:2` changeset, tests built in Steps 2-6; replaces the dummy-only description; documents the record lifecycle (RF-010) | ✅ |
| `docs/System Architecture (LLD)/PL/index.md` | LLD | updated | Overview bullet text no longer says "one dummy API chain" | ✅ |
| `pl/README.md` | App README | updated | Position API listed; rest-helper must be installed locally with `mvn install` before building pl (Step 1) | ✅ |
| `docs/System Architecture (LLD)/utilities/00. Overview.md` (resolution sentence) | LLD | updated | PL is the first module consuming rest-helper, resolved through local `mvn install` (Step 1) | ✅ |
| `docs/Engineering Guide/01 Conventions.md` (Testing line, new rows) | Eng Guide | updated | Test setup is now repository and API tests; HT-7 developer decisions: API path `/api/{module}/v1/{objectType}`, JPA-only persistence, soft delete, interim id and tenant rules (intent decisions 4-11) | ✅ |
| `README.md` (root, intro sentence) | App README | updated | Said no module was scaffolded; found by the consistency review (RF-011) | ✅ |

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
- Archive: `docs/Stories/archive/[HT-7] Implement API pl-v1-position CRUD/`
- PR title: `feat(pl): add position crud api at /api/pl/v1/position`
- External actions (developer answered "all"): HT-7 moved to Done. Tech-debt tickets created and linked to HT-7: HT-10 (TD-1, JWT security and company id), HT-11 (TD-2, entity id rule), HT-12 (TD-3, API error handling), HT-13 (TD-4, time zone). TD-5 was already HT-9. None has an Epic yet.
