---
type: Implementation Report
title: HT-5 Update stale build command references
description: Living implementation report for HT-5, updated across the dev lifecycle
tags: [dev, harness, cleanup]
generated: { by: process:dev-context, at: 2026-11-30T13:01:36Z }
updated: { by: process:dev-context, at: 2026-11-30T13:01:36Z }
---

# HT-5: Update stale build command references — Report

| Field  | Value                                                                                                          |
| ------ | -------------------------------------------------------------------------------------------------------------- |
| Ticket | HT-5 |
| Branch | `chore/HT-5-update-stale-build-command-references` |
| PR     | —                                                                                                              |
| Author | davitabovyan |
| Status | ✅ Complete |
| Phase  | 🎯 Context ✅ · 🚀 Ceremony ✅ · 📋 Plan ✅ · 🔨 Implement ✅ · 🧪 Test ✅ · 📝 Document ✅ · 🏁 Completion ✅ |

## Progress

| #   | Step         | Status     | Notes | Test | Docs |
| --- | ------------ | ---------- | ----- | ---- | ---- |
| 1   | Tests: skipped (Markdown only, grep-verified) | ⏭️ Skipped |       | —    | —    |
| 2   | `@pl` agent: state the PL build command | ✅ Done | PL command replaces stale text; lint/typecheck still none | ✅ | — |
| 3   | `@onboarding` agent: install step names the build command | ✅ Done | Install step names PL command, other modules none; env/URL table left as is | ✅ | — |
| 4   | `/dev test` reference: state the build command | ✅ Done | PL and utilities commands added; Never invent one kept | ✅ | — |
| 5   | `README.md`: state the run and build command | ✅ Done | Line 3 and Run locally updated; no run command added | ✅ | ✅ |
| 6   | Cross-check all edited files | ✅ Done | Command in 5 files; only 4 expected files changed | ✅ | — |

<!--
Status values : ⏳ Pending · 🔄 Active · ✅ Done · ⚠️ Blocked · ⏭️ Skipped
Test / Docs   : ✅ done · — not applicable · (empty) = not yet run
-->

## Stage Metrics

<!-- dev-metrics-stage:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the stage's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the stage. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem stages without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 4m 22s · Wait: 1h 6m 24s · Unclassified: 16s

| Stage | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| context | 2026-11-30T13:01:36.871Z | 2026-11-30T13:55:54.164Z | 54m 17s | 24s | 53m 53s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| ceremony | 2026-11-30T13:55:54.226Z | 2026-11-30T13:58:06.218Z | 2m 12s | 41s | 1m 31s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| plan | 2026-11-30T13:58:06.285Z | 2026-11-30T14:03:03.075Z | 4m 57s | 34s | 4m 23s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| implement | 2026-11-30T14:03:03.132Z | 2026-11-30T14:05:09.082Z | 2m 6s | 51s | 59s | unavailable | unavailable | from_tracking_start | 1 | 1 | ⚠️ failed check |
| test | 2026-11-30T14:05:09.149Z | 2026-11-30T14:07:38.004Z | 2m 29s | 58s | 1m 31s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| document | 2026-11-30T14:07:38.080Z | 2026-11-30T14:11:27.867Z | 3m 50s | 19s | 3m 30s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| completion | 2026-11-30T14:11:27.925Z | 2026-11-30T14:12:38.975Z | 1m 11s | 34s | 37s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |

Quality (recorded inventory): findings 1 · open 0 · PR findings 1 · critical 0 · debt 0 · tests written 0 · latest failed cases 0 · failed test runs 1. Counts describe recorded coverage, not a quality score; kind/severity/resolution breakdowns are in [stat.json](stat.json).
<!-- dev-metrics-stage:end -->

## Step Metrics

<!-- dev-metrics-step:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the step's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the step. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem steps without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 4m 22s · Wait: 1h 6m 24s · Unclassified: 16s

| Step | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| step-02: Plan step 2 | 2026-11-30T14:03:09.503Z | 2026-11-30T14:03:18.043Z | 9s | 9s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-03: Plan step 3 | 2026-11-30T14:03:24.029Z | 2026-11-30T14:03:29.508Z | 5s | 5s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-04: Plan step 4 | 2026-11-30T14:03:29.569Z | 2026-11-30T14:03:34.688Z | 5s | 5s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-05: Plan step 5 | 2026-11-30T14:03:34.760Z | 2026-11-30T14:03:38.070Z | 3s | 3s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-06: Plan step 6 | 2026-11-30T14:03:38.134Z | 2026-11-30T14:03:59.703Z | 22s | 22s | 0s | unavailable | unavailable | from_tracking_start | 1 | 1 | ⚠️ failed check |
<!-- dev-metrics-step:end -->

## Review Findings

| ID  | Stage | Origin | Kind | Deviation type | Severity | Classification | Finding | Evidence | Resolution | TD  | Decision |
| --- | ----- | ------ | ---- | -------------- | -------- | -------------- | ------- | -------- | ---------- | --- | -------- |
| RF-001 | test | pr-review | improve | — | low | pre-existing | The command uses `/usr/libexec/java_home`, which exists on macOS only; a Linux or Windows developer would need a different way to select JDK 17. | `CLAUDE.md:18`, `pl/README.md`, `docs/Engineering Guide/01 Conventions.md:41` use the same string; the ticket gives it verbatim | accepted | — | Accepted, out of scope: the ticket and CLAUDE.md fix the command, and no other platform is in use. Copied unchanged (agent review, no human decision needed). |

<!-- One row per underlying issue; see patterns/review-gate.md. Empty means no recorded findings, not proof of review. -->

## Implementation Notes

- Ceremony: HT-5 moved To Do to In Progress; assignee left as is (already Davit Abovyan; the authenticated account could not be matched by id).

_Added for every step — a brief confirmation for smooth steps, detailed notes for surprises, workarounds, or decisions made._

- Ceremony: HT-5 moved To Do to In Progress; assignee left as is (already Davit Abovyan; the authenticated account could not be matched by id).

### Step 2 — `@pl` agent
Replaced the "not configured yet (module not scaffolded)" sentence in `.claude/agents/pl.md:14` with the PL command; lint and typecheck stay "none configured". Verified by grep (step-02-test-run-01).

### Step 3 — `@onboarding` agent
`.claude/agents/onboarding.md:31` now names the PL command and says other modules have none. The first-run table is unchanged on purpose: its columns are env file and local URL, and `pl/README.md` documents neither (plan decision, differs from the intent's "build cell" wording). Verified by grep (step-03-test-run-01).

### Step 4 — `/dev test` reference
`05-test.md:33` names the PL command and the `utilities/<project>` command (taken from `docs/Engineering Guide/01 Conventions.md`) and keeps "Never invent one". Verified by grep (step-04-test-run-01).

### Step 5 — README
`README.md` line 3 and "Run locally" updated; no run command added since none is documented. Verified by grep (step-05-test-run-01).

### Step 6 — Cross-check
The first run (step-06-test-run-01) failed because of my check script, not the files: macOS `wc -l` pads its output with spaces, so `"       5" = 5` was false. Fixed the comparison with `tr -d " "` and re-ran as step-06-test-run-02, which passed: the command string is in all five files and only the four expected files changed.

### Test stage note
The first build run (`step-test-build-run-01`) piped Maven through `tail`, which hid Maven's exit status, so it is not counted as evidence. `step-test-build-run-02` re-ran it with the real exit status; the log shows `BUILD SUCCESS` and `Tests run: 1, Failures: 0`. Acceptance checks ac-1 to ac-6 all passed.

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
| pl (documented command, run to prove it) | ✅ BUILD SUCCESS | ✅ | — | — | 0 | 1 | 0 | 0 | `mvn -f pl/pom.xml clean verify`, 1 test (DummyApiTest) passed, check `step-test-build-run-02` |

<!-- One row per non-overlapping project/suite scope, updated to its latest run.
Written = new test cases in this change, not files/assertions. Passed/Failed/Skipped
= latest runner case counts. Use unavailable when unknown, never infer counts from
exit status. Explicit 0 requires evidence; — is not measured. Evidence links runner
output and the diff supporting Written. Historical failed runs remain in stat.checks.
-->

## Documentation

| Doc / section | Tier | Action | Why | Done |
| ------------- | ---- | ------ | --- | ---- |
| `README.md` → Run locally and intro | App README (repo root) | updated | Plan step 5: PL now has a build command and is scaffolded | ✅ |

<!-- Written by the Document stage (references/06-document.md Step 3) before any doc
is touched; Done is ticked as @docs-writer returns each row. Tier is one from
Documentation/02 Structure.md. Action: new · updated · retired. Why points at the
plan Solution, an implementation note or an RF row. Empty means no doc impact was
identified, not that docs were skipped; say so in a line below the table. -->

No other doc needed a change, so `@docs-writer` was not called. `CLAUDE.md` and `docs/Engineering Guide/01 Conventions.md` already carried the PL command on `main`; the HLD and LLD do not mention build commands. A grep over `docs/`, `.claude/agents` and `.claude/skills/dev/references` found no remaining stale text: what is left says "not configured yet" for start/migrate commands or for modules that have none, which is true.

Deviation audit: `@architect` not run. The change touches no code, container, data flow or NFR (harness prompt files and a README), so there is nothing to compare against the HLD. Consistency review done inline by grep: the command string is identical in five files, no contradictions.

## Efforts Spent

| Date | Phase | Human time | AI tokens | Notes |
| ---- | ----- | ---------- | --------- | ----- |

## Completion

- Date: 2026-11-30
- Archive: `docs/Stories/archive/[HT-5] Update stale build command references/`
- PR title: `docs(harness): state the PL build command in harness files and README`
- External actions: HT-5 moved In Progress to Done through `@scrum-master` (developer approved); no tech debt tickets, no worklog.
