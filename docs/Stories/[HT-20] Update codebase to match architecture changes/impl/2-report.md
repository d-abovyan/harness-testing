---
type: Implementation Report
title: HT-20 Update codebase to match architecture changes - Report
description: Living implementation report for HT-20, the move to one multi-module Spring Boot app
tags: [architecture, maven, multi-module, report]
generated: { by: process:dev-context, at: 2026-12-07T18:24:32Z }
updated: { by: process:dev-context, at: 2026-12-07T18:24:32Z }
---

# HT-20: Update codebase to match architecture changes — Report

| Field  | Value                                                                                                          |
| ------ | -------------------------------------------------------------------------------------------------------------- |
| Ticket | HT-20                                                                                             |
| Branch | `refactor/HT-20-multi-module-app` |
| PR     | —                                                                                                              |
| Author | davitabovyan                                                                                  |
| Status | 🔄 In Progress                                                            |
| Phase  | 🎯 Context ✅ · 🚀 Ceremony ✅ · 📋 Plan ✅ · 🔨 Implement 🔄 · 🧪 Test ⏳ · 📝 Document ⏳ · 🏁 Completion ⏳ |

## Progress

| #   | Step         | Status     | Notes | Test | Docs |
| --- | ------------ | ---------- | ----- | ---- | ---- |
| 1 | Build: root reactor with the utilities, pl without the Boot plugin | ⏳ Pending |  |  |  |
| 2 | Tests: app module skeleton and its cases (red) | ⏳ Pending |  |  |  |
| 3 | PL: turn pl into a library | ⏳ Pending |  |  |  |
| 4 | App: runnable application and master changelog | ⏳ Pending |  |  |  |

<!--
Status values : ⏳ Pending · 🔄 Active · ✅ Done · ⚠️ Blocked · ⏭️ Skipped
Test / Docs   : ✅ done · — not applicable · (empty) = not yet run
-->

## Stage Metrics

<!-- dev-metrics-stage:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the stage's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the stage. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem stages without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 5m 29s · Wait: 8m 22s · Unclassified: 0s

| Stage | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| context | 2026-12-07T18:24:33.595Z | 2026-12-07T18:31:27.203Z | 6m 54s | 25s | 6m 28s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| ceremony | 2026-12-07T18:31:27.269Z | 2026-12-07T18:33:09.312Z | 1m 42s | 20s | 1m 22s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| plan | 2026-12-07T18:33:09.372Z | unavailable | unavailable | 4m 43s | 33s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| implement | unavailable | unavailable | unavailable | 0s | 0s | unavailable | unavailable | from_tracking_start | 0 | 0 | — |
| test | unavailable | unavailable | unavailable | 0s | 0s | unavailable | unavailable | from_tracking_start | 0 | 0 | — |
| document | unavailable | unavailable | unavailable | 0s | 0s | unavailable | unavailable | from_tracking_start | 0 | 0 | — |
| completion | unavailable | unavailable | unavailable | 0s | 0s | unavailable | unavailable | from_tracking_start | 0 | 0 | — |

Quality (recorded inventory): findings 9 · open 0 · PR findings 0 · critical 0 · debt 0 · tests written unavailable · latest failed cases unavailable · failed test runs 0. Counts describe recorded coverage, not a quality score; kind/severity/resolution breakdowns are in [stat.json](stat.json).
<!-- dev-metrics-stage:end -->

## Step Metrics

<!-- dev-metrics-step:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the step's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the step. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem steps without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 5m 29s · Wait: 8m 22s · Unclassified: 0s

| Step | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |

<!-- dev-metrics-step:end -->

## Review Findings

| ID  | Stage | Origin | Kind | Deviation type | Severity | Classification | Finding | Evidence | Resolution | TD  | Decision |
| --- | ----- | ------ | ---- | -------------- | -------- | -------------- | ------- | -------- | ---------- | --- | -------- |
| RF-001 | plan | plan-audit | design | — | high | introduced | Step 2 ArchUnit would pass vacuously: `pl` still had `spring-boot-maven-plugin`, so `app` would see a repackaged jar (classes under `BOOT-INF/classes`). | `@architect` plan audit, `pl/pom.xml` build plugins | fixed | — | Plugin removed from `pl` in Step 1; Step 2 verification checks `PositionEntity` is imported. Auto-applied to `1-plan.md`, no scope change. |
| RF-002 | plan | plan-audit | design | — | high | introduced | ArchUnit rules with empty subjects fail by default (`failOnEmptyShould`), and `..exceptions..`/`..utils..` patterns would match future module packages. | `@architect` plan audit; `utilities/exceptions`, `utilities/utils` have no sources | fixed | — | `allowEmptyShould(true)` on empty-subject rules; exact utility roots `com.accounting.{resthelper,exceptions,utils}..`; modules `pl,gl,fa,iv` (IN read as IV). Auto-applied to `1-plan.md`, no scope change. |
| RF-003 | plan | plan-audit | design | — | high | introduced | AC-6 assumed the stored Liquibase filename; the value already-migrated databases hold was never measured. | `@architect` plan audit; `application.yaml` `change-log: classpath:schema.sql` | fixed | — | Step 1 measures `DATABASECHANGELOG.FILENAME` before the move; that exact value becomes `logicalFilePath` and the AC-6 expectation. Auto-applied to `1-plan.md`, no scope change. |
| RF-004 | plan | plan-audit | design | — | medium | introduced | Per-changeset `logicalFilePath` would force every future `pl:7+` changeset to repeat it. | `@architect` plan audit, Liquibase 4.31.1 formatted-SQL parser | fixed | — | Header form `--liquibase formatted sql logicalFilePath:<value>`. Auto-applied to `1-plan.md`, no scope change. |
| RF-005 | plan | plan-audit | design | — | medium | introduced | `com.accounting.configuration` sits beside module packages and is not guarded by the app-package rule. | `@architect` plan audit | fixed | — | App code under `com.accounting.app..`; only `AccountingApplication` in `com.accounting`; rule forbids both. Auto-applied to `1-plan.md`, no scope change. |
| RF-006 | plan | plan-audit | design | — | medium | introduced | Renaming the OpenAPI title to `Accounting API` is a visible change against the intent's "PL behaviour unchanged". | `@architect` plan audit, `OpenApiConfiguration.java:14` | fixed | — | Title stays `PL API`; Swagger tests move unchanged except the package line. Auto-applied to `1-plan.md`, no scope change. |
| RF-007 | plan | plan-audit | design | — | medium | introduced | Step 3 moved `OpenApiConfiguration` to `app` before springdoc reached `app/pom.xml`; DB settings could drift in the yaml move. | `@architect` plan audit | fixed | — | springdoc added to `app` in Step 2; Step 3 states `PL_DB_*` and the `pl` default stay as they are; pl test yaml mirrors app settings. Auto-applied to `1-plan.md`, no scope change. |
| RF-008 | plan | plan-audit | design | — | low | introduced | Nice-to-haves: guard RP/security off the app classpath, `target/` in root `.gitignore`, `schema.sql` named in HLD PL.md, module-to-module integration path now open, ArchUnit 1.5.1 resolution. | `@architect` plan audit | fixed | — | RP/security rule added (Step 2); `.gitignore` and ArchUnit resolution in Step 1; PL.md and integration-path open item added to AC-9 for the Document stage. Auto-applied to `1-plan.md`, no scope change. |
| RF-009 | plan | plan-audit | design | — | low | introduced | Round 2: the H2 console isn't enabled, so the filename measurement method didn't work; the "PositionEntity imported" check was only an observation; the `com.accounting.security..` ban could catch future in-app JWT validation. | `@architect` plan audit round 2 | fixed | — | Temporary in-memory `@SpringBootTest` in `pl` for the measurement (deleted after); permanent import assertion in `ArchitectureTest`; in-app JWT validation reserved for `com.accounting.app.security..` or a utility root. Auto-applied to `1-plan.md`, no scope change. Audit verdict: go. |

<!-- One row per underlying issue; see patterns/review-gate.md. Empty means no recorded findings, not proof of review. -->

## Implementation Notes

_Added for every step — a brief confirmation for smooth steps, detailed notes for surprises, workarounds, or decisions made._

- Ceremony: `@scrum-master` assigned HT-20 to the developer and moved it To Do → In Progress (2026-12-07). The developer overrode the readiness check: no labels, acceptance criteria, estimate, sprint or Epic.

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
