---
id: 21759fe6
type: Implementation Report
title: HT-4 Create rest-helper utility module
description: Living implementation report for HT-4, the rest-helper utility module holding cross-module DTOs
tags: [dev, report, rest-helper]
generated: { by: process:dev-context, at: 2026-11-30T12:00:00Z }
updated: { by: process:dev-context, at: 2026-11-30T12:00:00Z }
---

# HT-4: Create rest-helper utility module — Report

| Field  | Value                                                                                                          |
| ------ | -------------------------------------------------------------------------------------------------------------- |
| Ticket | HT-4 |
| Branch | `feat/HT-4-create-rest-helper-utility-module` |
| PR     | —                                                                                                              |
| Author | davitabovyan |
| Status | ✅ Complete |
| Phase  | 🎯 Context ✅ · 🚀 Ceremony ✅ · 📋 Plan ✅ · 🔨 Implement ✅ · 🧪 Test ✅ · 📝 Document ✅ · 🏁 Completion ✅ |

## Progress

| #   | Step         | Status     | Notes | Test | Docs |
| --- | ------------ | ---------- | ----- | ---- | ---- |
| 1 | Tests (skipped: tests deferred by developer) | ⏭️ Skipped | | — | — |
| 2 | exceptions: empty skeleton module | ✅ Done | `utilities/exceptions` pom only | ✅ | ✅ |
| 3 | utils: empty skeleton module | ✅ Done | `utilities/utils` pom only | ✅ | ✅ |
| 4 | rest-helper: module and package skeleton | ✅ Done | `rest-helper` pom + 20 package-info files, `utilities/.gitignore` | ✅ | ✅ |
| 5 | rest-helper: payroll enums | ✅ Done | 4 enums in `enums` | ✅ | ✅ |
| 6 | rest-helper: payroll leaf records | ✅ Done | Position, City, Address, Payment, Period | ✅ | ✅ |
| 7 | rest-helper: payroll Employee, Department, Contract | ✅ Done | Department, Contract, Employee; references are String uuids | ✅ | ✅ |
| 8 | rest-helper: payroll absence records | ✅ Done | Absence, Vacation, SickLeave, UnpaidLeave; `documented` | ✅ | ✅ |
| 9 | rest-helper: Timesheet and Payslip | ✅ Done | Timesheet (31 day fields), Payslip (Long money) | ✅ | ✅ |

<!--
Status values : ⏳ Pending · 🔄 Active · ✅ Done · ⚠️ Blocked · ⏭️ Skipped
Test / Docs   : ✅ done · — not applicable · (empty) = not yet run
-->

## Stage Metrics

<!-- dev-metrics-stage:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the stage's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the stage. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem stages without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 22m 7s · Wait: 2h 21m 20s · Unclassified: 27s

| Stage | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| context | 2026-11-30T08:48:13.452Z | 2026-11-30T09:27:45.870Z | 39m 32s | 43s | 38m 50s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| ceremony | 2026-11-30T09:27:49.891Z | 2026-11-30T09:44:48.894Z | 16m 59s | 14s | 16m 45s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| plan | 2026-11-30T09:44:51.954Z | 2026-11-30T10:08:01.484Z | 23m 10s | 2m 17s | 20m 52s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| implement | 2026-11-30T10:08:01.540Z | 2026-11-30T10:20:32.904Z | 12m 31s | 9m 14s | 3m 12s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| test | 2026-11-30T10:20:39.494Z | 2026-11-30T10:28:48.599Z | 8m 9s | 2m 27s | 5m 42s | unavailable | unavailable | from_tracking_start | 1 | 1 | ⚠️ failed check |
| document | 2026-11-30T10:28:48.650Z | 2026-11-30T11:25:59.816Z | 57m 11s | 6m 26s | 50m 45s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| completion | 2026-11-30T11:26:06.956Z | 2026-11-30T11:32:06.774Z | 6m 0s | 45s | 5m 14s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |

Quality (recorded inventory): findings 21 · open 0 · PR findings 1 · critical 0 · debt 1 · tests written 0 · latest failed cases unavailable · failed test runs 1. Counts describe recorded coverage, not a quality score; kind/severity/resolution breakdowns are in [stat.json](stat.json).
<!-- dev-metrics-stage:end -->

## Step Metrics

<!-- dev-metrics-step:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the step's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the step. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem steps without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 22m 7s · Wait: 2h 21m 20s · Unclassified: 27s

| Step | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| step-02: exceptions: empty skeleton module | 2026-11-30T10:08:08.367Z | 2026-11-30T10:08:16.587Z | 8s | 8s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-03: utils: empty skeleton module | 2026-11-30T10:08:16.645Z | 2026-11-30T10:08:25.139Z | 8s | 8s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-04: rest-helper: module and package skeleton | 2026-11-30T10:08:25.199Z | 2026-11-30T10:08:33.648Z | 8s | 8s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-05: rest-helper: payroll enums | 2026-11-30T10:08:33.708Z | 2026-11-30T10:08:42.910Z | 9s | 9s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-06: rest-helper: payroll leaf records | 2026-11-30T10:08:47.977Z | 2026-11-30T10:08:56.848Z | 9s | 9s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-07: rest-helper: payroll Employee, Department, Contract | 2026-11-30T10:08:56.911Z | 2026-11-30T10:09:05.802Z | 9s | 9s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-08: rest-helper: payroll absence records | 2026-11-30T10:09:05.856Z | 2026-11-30T10:09:17.734Z | 12s | 12s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-09: rest-helper: payroll Timesheet and Payslip | 2026-11-30T10:09:17.795Z | 2026-11-30T10:09:37.062Z | 19s | 19s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
<!-- dev-metrics-step:end -->

## Review Findings

| ID  | Stage | Origin | Kind | Deviation type | Severity | Classification | Finding | Evidence | Resolution | TD  | Decision |
| --- | ----- | ------ | ---- | -------------- | -------- | -------------- | ------- | -------- | ---------- | --- | -------- |
| RF-001 | plan | plan-audit; hld-audit | deviation | contradiction | high | introduced | A shared build-time library conflicts with the HLD: PL.md:64 "PL shares no code with other modules", "independently built and deployed" (PL.md:15, GL.md:15), System Overview lists no shared library. Conventions:23 already names `rest-helper` as a pom dependency, so Conventions and HLD disagree. | architect review of 1-plan.md; HLD v1 PL.md:64, System Overview.md; Conventions.md:23; HLD PL.md:64, GL.md:58, IV.md:28, FA.md:28, RP.md:28 "shares no code" | doc-updated | — | Developer, 2026-11-30: update the HLD. `utilities` is the one exception allowed for other modules; modules still must not use code from other modules. Document stage amends PL.md, System Overview and the other module docs; set to doc-updated then. Document-stage audit raised severity to high: the HLD still contradicts the code until the amendment lands. Developer, 2026-11-30: confirmed, proceed with the HLD amendment despite high severity. Done: System Overview "Shared libraries" section and PL, GL, IV, FA, RP constraint lines carry the utilities exception; verified by consistency review round 1 (no remaining finding) and grep. |
| RF-002 | plan | plan-audit; hld-audit | design | — | low | introduced | `exceptions` and `utils` are not sanctioned in any doc and are empty. | architect review; Conventions.md names only `rest-helper` | accepted | — | Developer asked for both as empty skeletons (intent, 2026-11-30). Document stage records them with RF-001. |
| RF-003 | plan | plan-audit; hld-audit | design | — | medium | introduced | `String uuid` on every record differs from the ID convention (Conventions:32: IDs are `Long`, fit `BIGINT`) and from the intent's own "ids are `Long`" line. | architect review; Conventions.md:32; 0-intent.md Constraints; HLD GL.md:56, System Overview.md:64 (IDs fit Long) | accepted | — | Developer, 2026-11-30: the Long id from the DB is converted to hex and passed as a String in `uuid`, a pseudo UUID. Document stage notes it beside the Conventions ID rule. Hex of the Long id is the same identifier in another form; docs say so. |
| RF-004 | plan | plan-audit; hld-audit | docs | — | low | introduced | The HLD shows no module-to-module REST flows, but the DTOs exist for them; CLAUDE.md lists cross-module data flows as undecided. | architect review; System Overview.md | doc-updated | — | Document stage records that module-to-module REST calls are intended, with RF-001, if authorized. Done: System Overview states module-to-module REST is intended, with rest-helper DTOs as the contract. |
| RF-005 | plan | plan-audit | design | — | low | introduced | No distribution path for the artifact (local `.m2`, registry or build order) and monorepo tooling is undecided. | architect review; CLAUDE.md | accepted | — | Out of scope: the plan stops at `verify`. Added as a planning decision in 1-plan.md (auto-applied, no scope change). |
| RF-006 | plan | plan-audit | design | — | medium | introduced | `Department.head` / `Employee.contract` / `Contract.department` cycle; whole `Employee` (including `Payment.accountNumber`) travels inside `Department`. | architect review; 1-plan.md AC-13 | accepted | — | Developer, 2026-11-30: a reference to another DTO is that DTO's uuid as a String under the same field name (Department.head holds the Employee uuid). Plan changed; AC-13 rewritten. |
| RF-007 | plan | plan-audit | docs | — | info | introduced | `ZonedDateTime` used per Conventions, but the UTC+4 serialisation zone is not stated for DTOs. | architect review; Conventions.md:33 | accepted | — | Zone handling belongs to the later `base` implementation; noted as a planning decision in 1-plan.md (auto-applied, no scope change). |
| RF-008 | plan | plan-audit; hld-audit | docs | — | low | introduced | PL.md lists vacation, sick leave, paternity leave and unpaid leave; the DTOs have no paternity type (ticket has MATERNITY_LEAVE only). | architect review; PL.md:36 | doc-updated | — | Developer, 2026-11-30: remove paternity leave from PL.md. Document stage does it; set to doc-updated then. Done: paternity leave removed from HLD PL.md; grep finds none left outside the story folder. |
| RF-009 | plan | plan-audit | design | — | info | introduced | Record component `Boolean isDocumented` yields accessor `isDocumented()`, awkward for bean-style JSON naming. | architect review; ticket field name | accepted | — | Developer, 2026-11-30: rename to `documented`, and apply the same to other components where applicable; none other starts with `is`. Plan changed. |
| RF-010 | test | pr-review | design | — | info | introduced | Package names `generalLedger` and `fixedAssets` are camelCase, against the usual all-lowercase Java package convention. | utilities/rest-helper/src/main/java/com/accounting/resthelper/{generalLedger,fixedAssets} | fixed | — | Developer, 2026-11-30 (Test sign-off): package names are all lowercase in every module, regardless of the ticket. Renamed to `generalledger` and `fixedassets`; builds pass and the sweep (test-ac-sweep-03, with the new AC-16) has 0 failures. Plan Addendum 1 records it. |
| RF-011 | document | hld-audit | deviation | contradiction | medium | introduced | Business dates are `LocalDate` (`Employee.startDate`/`endDate`, `startAt`/`endAt`, `Vacation.requestedAt`), while the HLD and Conventions say dates are `ZonedDateTime` at UTC+4. Only timestamps (`approvedAt`, `closedAt`) follow it. | System Overview.md (Time); Conventions.md:33; Employee.java, Absence.java, Vacation.java | doc-updated | — | Developer, 2026-11-30: `ZonedDateTime` for fields recording when a record was added or updated (created at, updated at, approved at); `LocalDate` for fields saying which calendar day the object belongs to (vacation start or end, invoice date). HLD System Overview (Time) is updated to say so; no code change. Set to doc-updated once the HLD edit lands. Done: Time rule in System Overview, GL.md, Conventions and the LLD overview. Amended 2026-11-30: `Vacation.requestedAt` is the exception under TD-1 (to become ZonedDateTime); `startAt`/`endAt` stay LocalDate as calendar-day fields. |
| RF-012 | document | hld-audit | deviation | extension | low | introduced | Empty v1 package trees for generalledger, inventory, fixedassets and report; those containers have no DTO scope in the HLD. | rest-helper/src/main/java/com/accounting/resthelper/{generalledger,inventory,fixedassets,report}; IV.md, FA.md, RP.md | accepted | — | Developer, 2026-11-30 (intent): create the packages for all applications. Placeholders only. |
| RF-013 | document | hld-audit | deviation | extension | low | introduced | `Payment`/`PaymentMethod` and money as `Long` with the last two digits as cents are not described in the HLD. | Payment.java, PaymentMethod.java, Payslip.java, Contract.salary | doc-updated | — | Developer set the money rule in the intent (2026-11-30). Document stage records it in the docs; set to doc-updated then. Done: Money rule (Long, last two digits cents) in System Overview, Conventions and the LLD overview; Payment and PaymentMethod in the LLD record tables. |
| RF-014 | document | hld-audit | deviation | omission | low | introduced | HLD flow step 1 prefills timesheets from "each employee's daily work time per contract"; `Contract` has `weeklyHours` and `vacationPerYear` but no daily work time. | PL.md Primary flows; Contract.java | accepted | — | Developer, 2026-11-30 ("all is good"): out of scope for a DTO ticket; a PL design question for the payroll tickets. |
| RF-015 | document | hld-audit | deviation | omission | info | introduced | The HLD sends payslips by email or SMS; `Payslip` has no delivery channel. | PL.md flow step 4; Payslip.java | accepted | — | Developer, 2026-11-30 ("all is good"): delivery is PL behaviour, outside this DTO ticket. |
| RF-016 | document | doc-consistency | docs | — | low | introduced | `Containers/GL.md:57` still states the blanket "Dates are `ZonedDateTime` at UTC+4" rule, narrowed elsewhere (RF-011). | HLD GL.md:57; System Overview.md (Time) | fixed | — | Fix through @docs-writer. Fixed by @docs-writer, checked in the files (consistency round 2, inline): GL.md:57 now carries the narrowed rule. |
| RF-017 | document | doc-consistency | docs | — | low | introduced | LLD utilities overview says "Records that were named DTOs repeat seqNum, name, description": leftover `NamedDto` wording, term undefined. | LLD utilities/00. Overview.md DTO rules | fixed | — | Name the seven records (Department, Position, Contract, Absence, Vacation, SickLeave, UnpaidLeave). Fixed by @docs-writer, checked in the files (consistency round 2, inline): LLD DTO rules name the seven records; no NamedDto wording. |
| RF-018 | document | doc-consistency | docs | — | low | introduced | Conventions row says "separate `rest-helper` utility module" while Terminology approves "utilities library" and the HLD says it is not a module. | 01 Conventions.md:24; 07 Terminology.md | fixed | — | Say "utilities library". Fixed by @docs-writer, checked in the files (consistency round 2, inline): Conventions row says "utilities library"; grep finds no "utility module" in docs. |
| RF-019 | document | doc-consistency | docs | — | info | introduced | Conventions Dates row keeps "Documented team decision" although its text now includes the HT-4 LocalDate split; status mixed. | 01 Conventions.md Dates row | fixed | — | Make the status say both sources. Fixed by @docs-writer, checked in the files (consistency round 2, inline): Dates row Status reads "Documented team decision, extended by HT-4 developer decision". |
| RF-020 | document | doc-consistency | docs | — | low | introduced | `Vacation.requestedAt` is `LocalDate`; the LLD rule could read as if it should be `ZonedDateTime` (a request is "added"). | LLD utilities/00. Overview.md; Vacation.java | tech-debt | TD-1 | Developer, 2026-11-30: `requestedAt` should be `ZonedDateTime`; fields ending in "At" are usually `ZonedDateTime` and a ticket typing one as LocalDate gets a confirmation question first. Not fixed in HT-4: tracked as TD-1 / HT-6 on the developer's instruction. The LLD and Conventions say so. |
| RF-021 | document | doc-consistency | docs | — | info | pre-existing | `1-plan.md` AC-4 and Step 4 still say `generalLedger`/`fixedAssets`. | 1-plan.md | accepted | — | The plan is immutable after approval; Addendum 1 records the lowercase decision and the code and docs use the lowercase names. No change. |

<!-- One row per underlying issue; see patterns/review-gate.md. Empty means no recorded findings, not proof of review. -->

## Implementation Notes

- Ceremony: HT-4 was already assigned to the developer; the readiness check (no Original Estimate or Sprint) was overridden on the developer's instruction and HT-4 moved to In Progress. HT-2 was also assigned to the developer on request.

### Step 2 — exceptions: empty skeleton module

Pom only; `mvn clean verify` passes, jar holds only `META-INF`.

### Step 3 — utils: empty skeleton module

Pom only; build passes, 0 classes in the jar.

### Step 4 — rest-helper: module and package skeleton

Pom plus 20 `package-info.java` files (5 applications x `base`, `enums`, `dto`, `rest`); build passes, no `enum` directory.

### Step 5 — rest-helper: payroll enums

Four enums, constants as in the ticket (checked with `javap`).

### Step 6 — rest-helper: payroll leaf records

Position, City, Address, Payment, Period. `Address.city` is a String uuid (RF-006).

### Step 7 — rest-helper: payroll Employee, Department, Contract

All references are String uuids; `Contract.positions` is `Set<String>`.

### Step 8 — rest-helper: payroll absence records

Absence fields repeated in Vacation, SickLeave and UnpaidLeave; `Vacation.type` named by the implementation, `SickLeave.documented` per RF-009.

### Step 9 — rest-helper: payroll Timesheet and Payslip

31 `Integer dayN` components; `Payslip` money fields `Long`, hours `Integer`. Final sweep: 14 records in `dto`, 20 packages in the jar, no `extends`/`implements`, nothing changed outside `utilities/` and the story folder.

### Test stage: AC sweep re-run

The first AC sweep script (`test-ac-sweep-01`) exited 0 although it printed 24 FAIL lines: `javap` indents its output, so my first-component comparisons never matched, and the script did not return a non-zero status on failure. The check was recorded as passed in error; a failed correction check (`test-ac-sweep-01-correction`) is on record, and the fixed script passed 25 of 25 assertions with exit 0 (`test-ac-sweep-02`). No product code changed.

### Test stage: lowercase package names (RF-010)

On the developer's instruction, `generalLedger` and `fixedAssets` became `generalledger` and `fixedassets` (directories and `package` lines). `git mv` fails on a case-only rename on macOS, so the directories went through a temporary name. The plan stays unedited; Addendum 1 in `1-plan.md` records the change and adds AC-16. Builds of all three modules and the AC sweep were re-run clean.

### Document stage

Deviation audit (`@architect`, origin `hld-audit`) found ten items: five already in the ledger (RF-001, 002, 003, 004, 008) and RF-011 to RF-015 new. Doc rows were written by `@docs-writer` and verified on disk. Consistency review round 1 returned six wording findings (RF-016 to RF-021); five were fixed and round 2 (inline re-read of the changed lines) found nothing; RF-021 (stale names in the immutable plan) is accepted because Addendum 1 covers it. HT-6 (Low, 1h estimate, To Do, linked to HT-4) was created for TD-1; the estimate was set with a follow-up edit and not re-read. The docs-writer had no shell, so the `updated` stamps were set by the orchestrator. The graph indexed the new LLD overview and three graduation edges; `index.md` is an OKF-reserved file the graph skips by design.

### Metrics incident (step registration)

The step titles were first registered one position off (a zsh array index slip), and the metrics CLI cannot rename a step. No work had been recorded on those steps, so `stat.json` was restored from the Plan commit and the resume, plan-complete and implement-start events were replayed; steps were then registered correctly. Plan's completion time and the commit wait are therefore recorded at replay time. The pre-restore file was kept in the session scratchpad only.

## Tech Debt

| #   | Description | Type | Tracker | Finding | Owner | Next action |
| --- | ----------- | ---- | ------- | ------- | ----- | ----------- |
| TD-1 | `Vacation.requestedAt` is `LocalDate` (as the ticket gave it) but records when a request was made, so it should be `ZonedDateTime` at UTC+4. Change the type, rebuild, update the LLD and Conventions sentences that say it is currently LocalDate. | cleanup | HT-6 | RF-020 | developer | Do HT-6 (Low, 1h); it updates the LLD and Conventions sentences when the type changes. |

<!--
Type values: blocker · dependency · cleanup · security · performance · ux
Tracker: fill in once a task is created (e.g. HT-XX), otherwise —
Rows are added here by the Implement stage (references/04-implement.md, tech debt while working on a step) as debt is discovered.
-->

## Test Results

| Project | Build | Tests | Typecheck | Lint | Written | Passed | Failed | Skipped | Evidence |
| ------- | ----- | ----- | --------- | ---- | ------- | ------ | ------ | ------- | -------- |
| exceptions | ✅ `mvn clean verify` | — no tests | — | — | 0 | unavailable | unavailable | unavailable | check test-build-exceptions-01; `git diff` shows no test files |
| utils | ✅ `mvn clean verify` | — no tests | — | — | 0 | unavailable | unavailable | unavailable | check test-build-utils-01 |
| rest-helper | ✅ `mvn clean verify` | — no tests | — | — | 0 | unavailable | unavailable | unavailable | check test-build-rest-helper-01; AC sweep test-ac-sweep-02 (25 assertions, 0 failures) |

<!-- One row per non-overlapping project/suite scope, updated to its latest run.
Written = new test cases in this change, not files/assertions. Passed/Failed/Skipped
= latest runner case counts. Use unavailable when unknown, never infer counts from
exit status. Explicit 0 requires evidence; — is not measured. Evidence links runner
output and the diff supporting Written. Historical failed runs remain in stat.checks.
-->

## Documentation

| Doc / section | Tier | Action | Why | Done |
| ------------- | ---- | ------ | --- | ---- |
| `Target Architecture (HLD)/v1/System Overview.md` → new "Shared libraries" section, cross-cutting Time and Money rules, REST between modules | HLD | updated | RF-001, RF-002, RF-004, RF-011, RF-013: `utilities` (rest-helper, exceptions, utils) is the one allowed shared build-time code; module-to-module REST calls intended; time and money rules | ✅ |
| `Target Architecture (HLD)/v1/Containers/PL.md` → Absences list, Constraints | HLD | updated | RF-001 (shares no code, except utilities), RF-008 (remove paternity leave) | ✅ |
| `Target Architecture (HLD)/v1/Containers/GL.md`, `IV.md`, `FA.md`, `RP.md` → Constraints | HLD | updated | RF-001: same "shares no code" line gets the utilities exception | ✅ |
| `System Architecture (LLD)/utilities/00. Overview.md` and `utilities/index.md` | LLD | new | Built: three modules, rest-helper package layout, payroll v1 enums and records, the uuid and reference rules | ✅ |
| `System Architecture (LLD)/README.md` and `index.md` | LLD | updated | Router rows for the new `utilities/` folder (a library, not an HLD container) | ✅ |
| `Engineering Guide/01 Conventions.md` → DTOs, Entity IDs, Dates, Verification, new rows | Eng Guide | updated | RF-003 (uuid), RF-006 (references), RF-010 and the lowercase rule (packages), RF-011 (dates), RF-013 (money), and a utilities build command now exists | ✅ |
| `Engineering Guide/Documentation/07 Terminology.md` | Eng Guide | updated | Name the utilities library so docs use one term | ✅ |
| `utilities/README.md` | App README | new | Local quickstart: what the three modules are, the build command, links to HLD and LLD | ✅ |

Nothing here retires a doc.

<!-- Written by the Document stage (references/06-document.md Step 3) before any doc
is touched; Done is ticked as @docs-writer returns each row. Tier is one from
Documentation/02 Structure.md. Action: new · updated · retired. Why points at the
plan Solution, an implementation note or an RF row. Empty means no doc impact was
identified, not that docs were skipped; say so in a line below the table. -->

## Completion

- Date: 2026-11-30
- Archive: `docs/Stories/archive/[HT-4] Create rest-helper utility module/`
- Tracker: HT-4 moved In Progress to Done on 2026-11-30; the missing-estimate check was overridden on the developer's instruction (no Original or Remaining Estimate was ever set)
- Tech debt tickets: TD-1 is HT-6 (Low, 1h, To Do, linked to HT-4)
- PR: —

## Efforts Spent

| Date | Phase | Human time | AI tokens | Notes |
| ---- | ----- | ---------- | --------- | ----- |
