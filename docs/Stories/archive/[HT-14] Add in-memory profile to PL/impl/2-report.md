---
id: 6219959e
type: Implementation Report
title: HT-14 Add in-memory profile to PL - Report
description: Living implementation report for HT-14, a Spring profile that runs PL locally on an in-memory database
tags: [pl, profile, in-memory, report]
generated: { by: process:dev-context, at: 2026-12-01T06:28:25Z }
updated: { by: process:dev-context, at: 2026-12-01T06:28:25Z }
---

# HT-14: Add in-memory profile to PL — Report

| Field  | Value                                                                                                          |
| ------ | -------------------------------------------------------------------------------------------------------------- |
| Ticket | HT-14                                                                                             |
| Branch | `feat/HT-14-in-memory-profile`                                                     |
| PR     | —                                                                                                              |
| Author | davitabovyan                                                                                  |
| Status | ✅ Complete |
| Phase  | 🎯 Context ✅ · 🚀 Ceremony ✅ · 📋 Plan ✅ · 🔨 Implement ✅ · 🧪 Test ✅ · 📝 Document ✅ · 🏁 Completion ✅ |

## Progress

| #   | Step         | Status     | Notes | Test | Docs |
| --- | ------------ | ---------- | ----- | ---- | ---- |
| 1   | Build: Maven profile in-memory | ✅ Done | profile added; h2 in jar only with -Pin-memory | ✅ | ✅ |
| 2   | Config: Spring profile in-memory | ✅ Done | profile yaml added; live run on H2 works; default still MySQL | ✅ | ✅ |
| 3   | Tests: reuse the profile | ✅ Done | tests run on in-memory profile; 13 tests green | ✅ | ✅ |

<!--
Status values : ⏳ Pending · 🔄 Active · ✅ Done · ⚠️ Blocked · ⏭️ Skipped
Test / Docs   : ✅ done · — not applicable · (empty) = not yet run
-->

## Stage Metrics

<!-- dev-metrics-stage:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the stage's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the stage. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem stages without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 7m 12s · Wait: 52m 8s · Unclassified: 1s

| Stage | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| context | 2026-12-01T06:28:26.206Z | 2026-12-01T06:33:38.753Z | 5m 13s | 16s | 4m 57s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| ceremony | 2026-12-01T06:33:38.807Z | 2026-12-01T06:39:14.786Z | 5m 36s | 16s | 5m 20s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| plan | 2026-12-01T06:39:14.838Z | 2026-12-01T06:52:32.597Z | 13m 18s | 46s | 12m 32s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| implement | 2026-12-01T06:52:32.654Z | 2026-12-01T07:14:45.807Z | 22m 13s | 2m 1s | 20m 12s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| test | 2026-12-01T07:14:45.859Z | 2026-12-01T07:16:38.015Z | 1m 52s | 49s | 1m 3s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| document | 2026-12-01T07:16:38.077Z | 2026-12-01T07:26:34.070Z | 9m 56s | 2m 39s | 7m 17s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| completion | 2026-12-01T07:26:34.126Z | 2026-12-01T07:27:46.139Z | 1m 12s | 25s | 47s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |

Quality (recorded inventory): findings 6 · open 0 · PR findings 3 · critical 0 · debt 0 · tests written 0 · latest failed cases 0 · failed test runs 0. Counts describe recorded coverage, not a quality score; kind/severity/resolution breakdowns are in [stat.json](stat.json).
<!-- dev-metrics-stage:end -->

## Step Metrics

<!-- dev-metrics-step:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the step's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the step. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem steps without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 7m 12s · Wait: 52m 8s · Unclassified: 1s

| Step | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| step-01: Build: Maven profile in-memory | 2026-12-01T06:52:38.469Z | 2026-12-01T06:53:12.187Z | 34s | 34s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-02: Config: Spring profile in-memory | 2026-12-01T06:53:12.246Z | 2026-12-01T06:54:06.317Z | 54s | 54s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-03: Tests: reuse the profile | 2026-12-01T06:54:06.366Z | 2026-12-01T06:54:33.169Z | 27s | 27s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
<!-- dev-metrics-step:end -->

## Review Findings

| ID  | Stage | Origin | Kind | Deviation type | Severity | Classification | Finding | Evidence | Resolution | TD  | Decision |
| --- | ----- | ------ | ---- | -------------- | -------- | -------------- | ------- | -------- | ---------- | --- | -------- |
| RF-006 | document | doc-consistency | docs | — | low | advisory | Three optional polish points: the LLD diagram's test node does not name the profile; the README Configuration section does not say the profile ignores the `PL_DB_*` variables (the Run locally section does); the Conventions "Local run on H2" row is long | LLD diagram; `pl/README.md`; `01 Conventions.md` | accepted | — | Consistency review verdict: no blocking or medium findings, docs agree with code, HLD and each other; polish left as is, nothing contradicts |
| RF-005 | document | doc-consistency | deviation | contradiction | medium | introduced | Conventions "Configuration files" says use `application.yaml`, never `application.properties`; HT-14 added `pl/src/test/resources/application.properties` to activate the profile (my plan decision, missed in the Plan review) | `01 Conventions.md` Configuration files row; `pl/src/test/resources/application.properties` | fixed | — | Developer chose "1, fix it" (2026-12-01): properties file deleted, `@ActiveProfiles("in-memory")` added to the three Spring test classes; `mvn clean verify` BUILD SUCCESS, 13 tests, test log shows profile `in-memory` active (rf005-fix-build-run-01); docs corrected |
| RF-004 | document | hld-audit | deviation | extension | low | advisory | The HLD names only MySQL 8 as PL's store; the opt-in `in-memory` profile adds H2 as a runtime datasource for local runs (default stays MySQL, H2 already existed at test scope) | `Containers/PL.md` Structure; `pl/pom.xml`; `application-in-memory.yaml` | doc-updated | — | Described in the PL LLD configuration section, HLD untouched; consistency-reviewed |
| RF-001 | test | pr-review | design | — | low | introduced | The Maven profile re-declares `h2`, so with `-Pin-memory` its `runtime` scope replaces the `test` scope instead of sitting beside it; the plan said the test-scoped declaration stays | `pl/pom.xml` | accepted | — | Runtime scope is still on the test classpath; `mvn clean verify -Pin-memory` ran green with no duplicate warning (test-build-run-02); plan AC-2 does not distinguish the two |
| RF-002 | test | pr-review | improve | — | low | introduced | Tests take the profile from `spring.profiles.active` in a test properties file, so an externally set `SPRING_PROFILES_ACTIVE` or `SPRING_DATASOURCE_URL` on a machine or CI would override it and the tests would lose H2 | `pl/src/test/resources/application.properties` | fixed | — | Superseded by RF-005: tests set the profile with `@ActiveProfiles`, so an environment `SPRING_PROFILES_ACTIVE` no longer matters; the README keeps a caveat for `SPRING_DATASOURCE_URL` |
| RF-003 | test | pr-review | docs | — | info | advisory | README and the PL LLD configuration section do not yet explain how to run the profile | `pl/README.md` | doc-updated | — | Written in the Document stage: README "Run locally without MySQL" and the PL LLD configuration section |

<!-- One row per underlying issue; see patterns/review-gate.md. Empty means no recorded findings, not proof of review. -->

## Implementation Notes

- Ceremony: HT-14 was unassigned and in To Do; auto-assigned to the authenticated user and moved to In Progress.

_Added for every step — a brief confirmation for smooth steps, detailed notes for surprises, workarounds, or decisions made._

### Step 1 — Build: Maven profile in-memory

Added Maven profile `in-memory` (no activation) to `pl/pom.xml` with `h2` at `runtime` scope. `mvn clean package -DskipTests`: BUILD SUCCESS and no `BOOT-INF/lib/h2-*.jar`; with `-Pin-memory`: BUILD SUCCESS, no warnings, `BOOT-INF/lib/h2-2.3.232.jar` present.

### Step 2 — Config: Spring profile in-memory

Added `application-in-memory.yaml` (datasource only). Live run with `-Pin-memory -Dspring-boot.run.profiles=in-memory` (`PL_DB_URL` pointed at an unused port to prove it is not used): profile active, Hikari connected to `jdbc:h2:mem:pl`, Liquibase `pl::1` and `pl::2` ran, app started, POST then GET on `/api/pl/v1/position` returned the created position (seqNum 1). **Divergence from the plan text:** the no-profile check ran against an unused port (`PL_DB_URL=jdbc:mysql://localhost:3399/pl`) instead of `localhost:3306`, because a local MySQL is listening on 3306 and the check would have run Liquibase against the developer's real `pl` database. Result: startup failed on the MySQL connection, no H2 in the log, so no silent fallback.

### Step 3 — Tests: reuse the profile

Deleted `src/test/resources/application.yaml`; added `src/test/resources/application.properties` (`spring.profiles.active=in-memory`). `mvn clean verify`: BUILD SUCCESS, 13 tests (7 repository, 5 PositionApiTest, 1 dummy), 0 failures; test log shows profile `in-memory` active; no H2 console reference and no `data*.sql` under `pl/src`; `application.yaml` unchanged versus `main`.

### Document stage — RF-005 fix (change to the plan's Step 3)

The plan's Step 3 added `pl/src/test/resources/application.properties` to activate the profile for tests. The Conventions row "Configuration files" says to use `application.yaml`, never `application.properties`; this was caught while writing the docs. The developer chose to fix it: the file is deleted and `@ActiveProfiles("in-memory")` is on `DummyApiTest`, `PositionApiTest` and `PositionRepositoryTest`. `1-plan.md` stays unchanged (immutable); this note is the addendum. Build and tests were rerun: 13 tests, 0 failures.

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
| pl | ✅ `mvn -f pl/pom.xml clean verify` (also with `-Pin-memory`) | ✅ | — | — | 0 | 13 | 0 | 0 | surefire: PositionRepositoryTest 7, PositionApiTest 5, DummyApiTest 1; no test written (config change, plan decision), the existing suite now runs on the `in-memory` profile via `@ActiveProfiles` (after the RF-005 fix, rf005-fix-build-run-01: 13 tests, 0 failures); checks test-build-run-01, test-build-run-02, rf005-fix-build-run-01 in stat.json |

<!-- One row per non-overlapping project/suite scope, updated to its latest run.
Written = new test cases in this change, not files/assertions. Passed/Failed/Skipped
= latest runner case counts. Use unavailable when unknown, never infer counts from
exit status. Explicit 0 requires evidence; — is not measured. Evidence links runner
output and the diff supporting Written. Historical failed runs remain in stat.checks.
-->

## Documentation

| Doc / section | Tier | Action | Why | Done |
| ------------- | ---- | ------ | --- | ---- |
| `docs/System Architecture (LLD)/PL/00. Overview.md` (component diagram, Configuration, test paragraph, Constraints stack and test lines) | LLD | updated | `application-in-memory.yaml`, the Spring and Maven profiles, tests now activating the profile through `src/test/resources/application.properties` (the test `application.yaml` link is dead), H2 as an opt-in local runtime datasource (RF-004) | ✅ |
| `pl/README.md` | App README | updated | How to run PL locally with `-Pin-memory` and `-Dspring-boot.run.profiles=in-memory` (verified live in Step 2); tests run on the profile; caveat that `SPRING_PROFILES_ACTIVE` or `SPRING_DATASOURCE_URL` in the environment overrides it (RF-002) | ✅ |
| `docs/Engineering Guide/01 Conventions.md` (Verification line, one new row) | Eng Guide | updated | Tests run on the `in-memory` Spring profile; the profile naming and the opt-in Maven profile are the HT-14 developer decisions | ✅ |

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
- Archive: `docs/Stories/archive/[HT-14] Add in-memory profile to PL/`
- PR title: `feat(pl): add in-memory profile to run locally on H2`
- Tech debt: none raised by this ticket.
- External actions (developer answered "yes"): HT-14 moved to Done. No tech-debt tickets (none raised).
