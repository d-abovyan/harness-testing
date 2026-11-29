---
id: 9f3d85a3
type: Implementation Report
title: HT-1 Init Spring Boot app for Payroll module - Report
description: Living implementation report for HT-1, the empty Spring Boot 3 application for the Payroll module
tags: [dev, ht-1, pl, payroll]
generated: { by: process:dev-context, at: 2026-11-29T13:30:00Z }
updated: { by: process:dev-context, at: 2026-11-29T13:30:00Z }
---

# HT-1: Init Spring Boot app for Payroll module — Report

| Field  | Value                                                                                                          |
| ------ | -------------------------------------------------------------------------------------------------------------- |
| Ticket | HT-1 |
| Branch | `feat/HT-1-init-pl-spring-boot-app` |
| PR     | —                                                                                                              |
| Author | davitabovyan                                                                                  |
| Status | ✅ Complete |
| Phase  | 🎯 Context ✅ · 🚀 Ceremony ✅ · 📋 Plan ✅ · 🔨 Implement ✅ · 🧪 Test ✅ · 📝 Document ✅ · 🏁 Completion ✅ |

## Progress

| #   | Step         | Status     | Notes | Test | Docs |
| --- | ------------ | ---------- | ----- | ---- | ---- |
| 1   | Build: Maven project skeleton | ✅ Done | Delegated to @pl; build and grep verified by me | ✅ | — |
| 2   | Tests: Spring test for the dummy API | ✅ Done | Red as expected; small config fix, see notes | ✅ | — |
| 3   | Data: table, entity and repository | ✅ Done | Delegated to @pl; test run verified by me | ✅ | — |
| 4   | API: service and controller | ✅ Done | Delegated to @pl; clean verify passes | ✅ | — |

<!--
Status values : ⏳ Pending · 🔄 Active · ✅ Done · ⚠️ Blocked · ⏭️ Skipped
Test / Docs   : ✅ done · — not applicable · (empty) = not yet run
-->

## Stage Metrics

<!-- dev-metrics-stage:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the stage's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the stage. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem stages without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 9m 11s · Wait: 1h 35m 0s · Unclassified: 2m 31s

| Stage | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| context | 2026-11-29T12:08:36.443Z | 2026-11-29T12:49:14.342Z | 40m 38s | 19s | 40m 19s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| ceremony | 2026-11-29T12:49:23.627Z | 2026-11-29T12:56:40.103Z | 7m 16s | 17s | 7m 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| plan | 2026-11-29T12:57:10.127Z | 2026-11-29T13:31:48.736Z | 34m 39s | 26s | 34m 13s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| implement | 2026-11-29T13:33:31.496Z | 2026-11-29T13:39:58.518Z | 6m 27s | 2m 40s | 3m 38s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| test | 2026-11-29T13:39:58.574Z | 2026-11-29T13:42:56.864Z | 2m 58s | 41s | 2m 17s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| document | 2026-11-29T13:42:56.922Z | 2026-11-29T13:51:30.152Z | 8m 33s | 3m 37s | 4m 57s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| completion | 2026-11-29T13:51:30.200Z | 2026-11-29T13:55:18.469Z | 3m 48s | 1m 11s | 2m 37s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |

Quality (recorded inventory): findings 4 · open 0 · PR findings 0 · critical 0 · debt 0 · tests written 1 · latest failed cases 0 · failed test runs 0. Counts describe recorded coverage, not a quality score; kind/severity/resolution breakdowns are in [stat.json](stat.json).
<!-- dev-metrics-stage:end -->

## Step Metrics

<!-- dev-metrics-step:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the step's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the step. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem steps without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 9m 11s · Wait: 1h 35m 0s · Unclassified: 2m 31s

| Step | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| step-01: Build: Maven project skeleton | 2026-11-29T13:33:31.771Z | 2026-11-29T13:34:23.110Z | 51s | 51s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-02: Tests: Spring test for the dummy API | 2026-11-29T13:34:31.695Z | 2026-11-29T13:35:14.830Z | 43s | 43s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-03: Data: table, entity and repository | 2026-11-29T13:35:14.956Z | 2026-11-29T13:35:49.062Z | 34s | 34s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-04: API: service and controller | 2026-11-29T13:35:49.185Z | 2026-11-29T13:36:20.116Z | 31s | 31s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
<!-- dev-metrics-step:end -->

## Review Findings

| ID  | Stage | Origin | Kind | Deviation type | Severity | Classification | Finding | Evidence | Resolution | TD  | Decision |
| --- | ----- | ------ | ---- | -------------- | -------- | -------------- | ------- | -------- | ---------- | --- | -------- |
| RF-001 | document | doc-consistency | docs | — | low | introduced | Conventions said Mockito is only planned, but spring-boot-starter-test provides it | `01 Conventions.md` Verification | doc-updated | — | Fixed by @docs-writer round; consistency graph and link checks pass |
| RF-002 | document | doc-consistency | docs | — | low | introduced | Overview sequence diagram omitted the select-then-insert of Spring Data `save` with an assigned id | `00. Overview.md` Execution flow | doc-updated | — | Diagram step relabelled; Mermaid check passes |
| RF-003 | document | doc-consistency | docs | — | low | introduced | Overview did not say the caller-supplied `Dummy.id` departs from the Entity IDs convention | `00. Overview.md` Constraints | doc-updated | — | One sentence added with link to Conventions |
| RF-004 | document | doc-consistency | docs | — | low | pre-existing | HLD PL.md points to System Overview for the ID format, which defers to GL.md | `System Overview.md` Identity | accepted | — | Pre-existing launch-doc indirection, not caused by HT-1; out of scope, no change (orchestrator ruling, low risk) |

<!-- One row per underlying issue; see patterns/review-gate.md. Empty means no recorded findings, not proof of review. -->

Document-stage HLD deviation audit (`@architect`, read-only): no deviations. Covered `Containers/PL.md` and `System Overview.md` against every file in `pl/`; JWT security, Redis and the ID generator are not built yet by design (plan AC-2/AC-8, intent out of scope), so they are not deviations.

Test-stage review: `@pl` reviewed all of `pl/src` and `pl/pom.xml` against the intent's out-of-scope list, AC-1 to AC-9 and the project conventions. Verdict: go, no findings. The `@architect` audit was skipped: one container, no cross-container integration. Note from the reviewer, not a defect: `Dummy` has no ID generator, so the client supplies `id` (known scaffold simplification).

## Implementation Notes

_Added for every step — a brief confirmation for smooth steps, detailed notes for surprises, workarounds, or decisions made._

### Step 1 — Build: Maven project skeleton

Went as planned: `pl/pom.xml` (Boot 3.5.16, `com.accounting:pl`, Java 17), `PlApplication`, `application.yaml`, header-only `schema.sql`, `.gitignore`. `mvn package` under JDK 17 built `pl-0.0.1-SNAPSHOT.jar`; no security or Redis in the pom.

### Step 2 — Tests: Spring test for the dummy API

`@pl` wrote `DummyApiTest` and the test `application.yaml` (H2 in MySQL mode). The first run was red for the wrong reason: the context failed because Spring Boot's own SQL initializer picks up the classpath `schema.sql` as a script ("'script' must not be null or empty"), and it would also run the Liquibase changesets a second time later. Divergence from the plan, small and in scope: added `spring.sql.init.mode: never` to `pl/src/main/resources/application.yaml` (Step 1 file) and to the test `application.yaml`, so Liquibase is the only schema runner. Rerun under JDK 17: context loads and the test fails with `Status expected:<200> but was:<404>`, the expected reason.

### Step 3 — Data: table, entity and repository

Went as planned: Liquibase changeset `pl:1` creates `dummy` (`id BIGINT NOT NULL PRIMARY KEY`), `entity.Dummy` and `api.repository.DummyRepository` added. Under JDK 17 the changeset ran and the only remaining failure in `DummyApiTest` is the 404 from the missing endpoint.

### Step 4 — API: service and controller

Went as planned: `DummyService` and `DummyController` (`POST /api/dummy`, entity in and out). `mvn clean verify` under JDK 17 passes: 1 test, 0 failures; no `application.properties`, caching, Redis or security references.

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
| pl | ✅ | ✅ | — | — | 1 | 1 | 0 | 0 | `mvn clean verify` under JDK 17 (check test-verify-run-01); surefire `TEST-com.accounting.pl.api.DummyApiTest.xml` |

<!-- One row per non-overlapping project/suite scope, updated to its latest run.
Written = new test cases in this change, not files/assertions. Passed/Failed/Skipped
= latest runner case counts. Use unavailable when unknown, never infer counts from
exit status. Explicit 0 requires evidence; — is not measured. Evidence links runner
output and the diff supporting Written. Historical failed runs remain in stat.checks.
-->

## Documentation

| Doc / section | Tier | Action | Why | Done |
| ------------- | ---- | ------ | --- | ---- |
| `pl/README.md` | App README | new | the app now exists: what it is, how to build and test, env vars, links to HLD and LLD (plan Solution) | ✅ |
| `System Architecture (LLD)/PL/00. Overview.md` (+ LLD README and index bullets) | LLD | new | built structure: packages, Liquibase schema flow, config and the `spring.sql.init.mode: never` decision (Step 2 note) | ✅ |
| `Engineering Guide/01 Conventions.md` → Verification and Spring rows | Eng Guide | updated | a Maven build and test command now exist; `schema.sql`-as-Liquibase needs `spring.sql.init.mode: never` (Step 2 note) | ✅ |
| `CLAUDE.md` → Conventions and Architecture | Root context | updated | says "no build or test command is configured" and "no module is scaffolded": now false for `pl/` | ✅ |

<!-- Written by the Document stage (references/06-document.md Step 3) before any doc
is touched; Done is ticked as @docs-writer returns each row. Tier is one from
Documentation/02 Structure.md. Action: new · updated · retired. Why points at the
plan Solution, an implementation note or an RF row. Empty means no doc impact was
identified, not that docs were skipped; say so in a line below the table. -->

## Efforts Spent

| Date | Phase | Human time | AI tokens | Notes |
| ---- | ----- | ---------- | --------- | ----- |

Ceremony: HT-1 was already assigned to Davit Abovyan; transitioned To Do to In Progress via @scrum-master (estimate, sprint and epic checks waived: Kanban).

## Completion

- Date: 2026-11-29
- Archived: `docs/Stories/archive/[HT-1] Init Spring Boot app for Payroll module/`
- PR title: `feat(pl): add empty Spring Boot application for the payroll module`
- External actions (approved by the developer): HT-1 and sub-task HT-3 moved to Done via `@scrum-master`; TD-1 filed as [HT-5](https://davitabovyan.atlassian.net/browse/HT-5), linked to HT-1.
