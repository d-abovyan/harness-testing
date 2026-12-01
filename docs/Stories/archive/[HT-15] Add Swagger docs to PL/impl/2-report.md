---
id: 3f2008a6
type: Implementation Report
title: HT-15 Add Swagger docs to PL - Report
description: Living implementation report for HT-15, Swagger documentation for the PL API
tags: [pl, swagger, openapi, report]
generated: { by: process:dev-context, at: 2026-12-01T07:33:31Z }
updated: { by: process:dev-context, at: 2026-12-01T07:33:31Z }
---

# HT-15: Add Swagger docs to PL — Report

| Field  | Value                                                                                                          |
| ------ | -------------------------------------------------------------------------------------------------------------- |
| Ticket | HT-15                                                                                             |
| Branch | `feat/HT-15-swagger-docs`                                                     |
| PR     | —                                                                                                              |
| Author | davitabovyan                                                                                  |
| Status | ✅ Complete |
| Phase  | 🎯 Context ✅ · 🚀 Ceremony ✅ · 📋 Plan ✅ · 🔨 Implement ✅ · 🧪 Test ✅ · 📝 Document ✅ · 🏁 Completion ✅ |

## Progress

| #   | Step         | Status     | Notes | Test | Docs |
| --- | ------------ | ---------- | ----- | ---- | ---- |
| 1   | Tests: Swagger enabled under in-memory, off by default | ✅ Done | 2 test classes written; red for the expected reason | ✅ | ✅ |
| 2   | Build: springdoc dependency | ✅ Done | springdoc added; docs now on everywhere (expected red until Step 3) | ✅ | ✅ |
| 3   | Config: switches, title and version | ✅ Done | switches, title/version bean added; 18 tests green; live run serves Swagger | ✅ | ✅ |
| 4   | Docs: README | ✅ Done | README updated with the verified command and Swagger links | ✅ | ✅ |

<!--
Status values : ⏳ Pending · 🔄 Active · ✅ Done · ⚠️ Blocked · ⏭️ Skipped
Test / Docs   : ✅ done · — not applicable · (empty) = not yet run
-->

## Stage Metrics

<!-- dev-metrics-stage:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the stage's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the stage. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem stages without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 6m 11s · Wait: 29m 25s · Unclassified: 1s

| Stage | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| context | 2026-12-01T07:33:32.182Z | 2026-12-01T07:40:17.946Z | 6m 46s | 17s | 6m 29s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| ceremony | 2026-12-01T07:40:18.009Z | 2026-12-01T07:42:53.195Z | 2m 35s | 19s | 2m 16s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| plan | 2026-12-01T07:42:53.247Z | 2026-12-01T07:48:51.015Z | 5m 58s | 45s | 5m 13s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| implement | 2026-12-01T07:48:51.098Z | 2026-12-01T07:54:02.968Z | 5m 12s | 3m 11s | 2m 1s | unavailable | unavailable | from_tracking_start | 1 | 2 | ⚠️ failed check |
| test | 2026-12-01T07:54:03.028Z | 2026-12-01T07:58:13.151Z | 4m 10s | 49s | 3m 21s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| document | 2026-12-01T07:58:13.216Z | 2026-12-01T08:07:18.075Z | 9m 5s | 28s | 8m 37s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| completion | 2026-12-01T08:07:18.130Z | 2026-12-01T08:09:09.340Z | 1m 51s | 23s | 1m 28s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |

Quality (recorded inventory): findings 9 · open 0 · PR findings 3 · critical 0 · debt 1 · tests written 5 · latest failed cases 0 · failed test runs 2. Counts describe recorded coverage, not a quality score; kind/severity/resolution breakdowns are in [stat.json](stat.json).
<!-- dev-metrics-stage:end -->

## Step Metrics

<!-- dev-metrics-step:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the step's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the step. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem steps without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 6m 11s · Wait: 29m 25s · Unclassified: 1s

| Step | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| step-01: Tests: Swagger enabled under in-memory, off by default | 2026-12-01T07:48:51.420Z | 2026-12-01T07:49:51.963Z | 1m 1s | 1m 1s | 0s | unavailable | unavailable | from_tracking_start | 1 | 1 | ⚠️ failed check |
| step-02: Build: springdoc dependency | 2026-12-01T07:49:52.023Z | 2026-12-01T07:50:21.120Z | 29s | 29s | 0s | unavailable | unavailable | from_tracking_start | 1 | 1 | ⚠️ failed check |
| step-03: Config: switches, title and version | 2026-12-01T07:50:21.201Z | 2026-12-01T07:51:37.478Z | 1m 16s | 1m 16s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-04: Docs: README | 2026-12-01T07:51:37.534Z | 2026-12-01T07:52:01.606Z | 24s | 24s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
<!-- dev-metrics-step:end -->

## Review Findings

| ID  | Stage | Origin | Kind | Deviation type | Severity | Classification | Finding | Evidence | Resolution | TD  | Decision |
| --- | ----- | ------ | ---- | -------------- | -------- | -------------- | ------- | -------- | ---------- | --- | -------- |
| RF-007 | document | doc-consistency | docs | — | medium | introduced | The Conventions "Local run on H2" row said `application-in-memory.yaml` sets the datasource only, but it also enables springdoc | `01 Conventions.md` | doc-updated | — | Reworded; verified by grep |
| RF-008 | document | doc-consistency | docs | — | medium | introduced | The LLD Tests table said the disabled-by-default test checks `/swagger-ui.html`; the code checks `/swagger-ui/index.html` | `PL/00. Overview.md` Tests | doc-updated | — | Row corrected; verified by grep |
| RF-009 | document | doc-consistency | docs | — | low | introduced | Four low points: README test paragraph did not mention the Swagger-disabled test uses no profile; LLD intro did not mention the docs endpoints; LLD and README gave different run commands; diagram places springdoc outside the subgraph | `pl/README.md`; `PL/00. Overview.md` | doc-updated | — | First three fixed and verified; the diagram placement is optional polish and accepted as is |
| RF-004 | document | hld-audit | deviation | extension | low | advisory | springdoc is a new third-party dependency no HLD doc lists (System Overview Stack); it is in the default MySQL build with its switches off | `pl/pom.xml`; `System Overview.md`; `Containers/PL.md` Constraints | doc-updated | — | Described in the PL LLD (constraints), HLD untouched; consistency-reviewed |
| RF-005 | document | hld-audit | deviation | extension | low | advisory | `/v3/api-docs` and `/swagger-ui.html` are HTTP surfaces outside the PL boundary contracts (JWT-authorized input and output); they exist only under the `in-memory` profile and PL has no authorization code yet, so they are not weaker than the existing API | `Containers/PL.md` Boundary contracts; `application-in-memory.yaml` | doc-updated | — | Described in the PL LLD (contracts and constraints); consistency-reviewed |
| RF-006 | document | hld-audit | deviation | omission | low | advisory | `OpenApiConfiguration` declares only title and version, no JWT bearer security scheme, though the HLD makes JWT the access mechanism, so the generated contract does not show how callers authenticate | `OpenApiConfiguration.java`; `Containers/PL.md`; `System Overview.md` Security | tech-debt | TD-1 | Developer (2026-12-01) chose tech debt, folded into the JWT work in HT-10; a comment with the request was added to HT-10 (comment id 10473, per the tool's success response) |
| RF-001 | test | pr-review | improve | — | medium | introduced | `swaggerUiRedirectsToIndex` asserts the redirect `Location` ends with `/swagger-ui/index.html`; a query string appended by springdoc would break it | `SwaggerEnabledApiTest.java` | accepted | — | The test is green on springdoc 2.8.17 and the live run redirected to exactly `http://localhost:8080/swagger-ui/index.html` with no query; loosening it is optional |
| RF-002 | test | pr-review | improve | — | low | introduced | `SwaggerDisabledByDefaultApiTest` relies on the real `application.yaml`, so an exported `SPRING_PROFILES_ACTIVE=in-memory` or `SPRINGDOC_*` variable in the shell or CI would make it fail | `SwaggerDisabledByDefaultApiTest.java`, `pl/README.md` | accepted | — | The README command sets the variable inline for one command, not exported; the Document stage adds a README caveat to unset it before running tests |
| RF-003 | test | pr-review | improve | — | info | advisory | The springdoc and Swagger UI jars ship in the default jar but are inactive in the default startup | `pl/pom.xml` | accepted | — | By decision (intent: dependency is normal, switches off by default); the PL LLD notes it in the Document stage |

<!-- One row per underlying issue; see patterns/review-gate.md. Empty means no recorded findings, not proof of review. -->

## Implementation Notes

- Ceremony: HT-15 was unassigned and in To Do; auto-assigned to the authenticated user and moved to In Progress.

_Added for every step — a brief confirmation for smooth steps, detailed notes for surprises, workarounds, or decisions made._

### Step 1 — Tests: Swagger enabled under in-memory, off by default

Added `SwaggerEnabledApiTest` (3 tests: api-docs content, UI redirect, UI index) and `SwaggerDisabledByDefaultApiTest` (2 tests, no profile, H2 datasource through test properties). `mvn clean verify`: 18 tests, 3 failures, all in `SwaggerEnabledApiTest` with 404 because springdoc is not on the classpath yet; the 2 disabled-by-default tests and the 13 existing tests pass. The failed run is the expected red (check step-01-test-run-01 in `stat.json`).

### Step 2 — Build: springdoc dependency

Added `springdoc.version` 2.8.17 and `springdoc-openapi-starter-webmvc-ui` to `pl/pom.xml`. `mvn clean verify`: 18 tests, 3 failures, all expected: the 2 disabled-by-default tests (docs answer 200 without the profile; switches come in Step 3) and `apiDocsDescribePlApi` (default title 'OpenAPI definition'; the bean comes in Step 3). The UI redirect and index tests and the 13 existing tests pass, so springdoc works with Spring Boot 3.5.16.

### Step 3 — Config: switches, title and version

Added `springdoc.api-docs.enabled` and `springdoc.swagger-ui.enabled` as `false` in `application.yaml` and `true` in `application-in-memory.yaml`, and `OpenApiConfiguration` (`OpenAPI` bean: title 'PL API', version 'v1'). `mvn clean verify`: BUILD SUCCESS, 18 tests (13 existing, 3 enabled, 2 disabled-by-default), 0 failures. Live run with the command the README will show (`SPRING_PROFILES_ACTIVE=in-memory mvn -f pl/pom.xml spring-boot:run -Pin-memory`): app on H2, `/v3/api-docs` is OpenAPI 3.1.0 with title 'PL API', version 'v1' and the three paths, `/swagger-ui.html` answers 302 to `/swagger-ui/index.html`, which answers 200 HTML. **Incident:** my first live run failed because port 8080 was already taken by a Java process I had not started (PID 42513, probably the developer's own PL instance); my broad `pkill -f com.accounting.pl.PlApplication` then most likely stopped it. The developer was told; the rerun and its cleanup used the PID I started only.

### Step 4 — Docs: README

Updated the 'Run locally without MySQL' section of `pl/README.md` with the command verified in Step 3 (`SPRING_PROFILES_ACTIVE=in-memory ... spring-boot:run -Pin-memory`), why both the env var and the Maven profile are needed, and a 'Swagger' subsection with `/swagger-ui.html` and `/v3/api-docs`, noting the docs exist only under the `in-memory` profile. grep finds all four required terms.

## Tech Debt

| #   | Description | Type | Tracker | Finding | Owner | Next action |
| --- | ----------- | ---- | ------- | ------- | ----- | ----------- |
| TD-1 | The OpenAPI description declares no JWT bearer security scheme, so the Swagger docs do not show how callers authenticate (RF-006) | security | HT-10 | RF-006 | Developer | Declare the bearer scheme and a security requirement in `OpenApiConfiguration` when JWT security is added (HT-10) |

<!--
Type values: blocker · dependency · cleanup · security · performance · ux
Tracker: fill in once a task is created (e.g. HT-XX), otherwise —
Rows are added here by the Implement stage (references/04-implement.md, tech debt while working on a step) as debt is discovered.
-->

## Test Results

| Project | Build | Tests | Typecheck | Lint | Written | Passed | Failed | Skipped | Evidence |
| ------- | ----- | ----- | --------- | ---- | ------- | ------ | ------ | ------- | -------- |
| pl | ✅ `mvn -f pl/pom.xml clean verify` | ✅ | — | — | 5 | 18 | 0 | 0 | surefire: PositionRepositoryTest 7, PositionApiTest 5, DummyApiTest 1, SwaggerEnabledApiTest 3, SwaggerDisabledByDefaultApiTest 2 (5 written by HT-15); checks test-build-run-01 in stat.json; expected-red runs step-01-test-run-01 and step-02-test-run-01 are the tests-first reds |

<!-- One row per non-overlapping project/suite scope, updated to its latest run.
Written = new test cases in this change, not files/assertions. Passed/Failed/Skipped
= latest runner case counts. Use unavailable when unknown, never infer counts from
exit status. Explicit 0 requires evidence; — is not measured. Evidence links runner
output and the diff supporting Written. Historical failed runs remain in stat.checks.
-->

## Documentation

| Doc / section | Tier | Action | Why | Done |
| ------------- | ---- | ------ | --- | ---- |
| `docs/System Architecture (LLD)/PL/00. Overview.md` (component structure, Configuration, Contracts, Constraints, Tests) | LLD | updated | `OpenApiConfiguration`, the springdoc switches in both yaml files, the docs endpoints served only under `in-memory` (RF-004, RF-005), springdoc 2.8.17 jars present but inactive in the default start, the 5 new tests (18 in total) | ✅ |
| `pl/README.md` (run and test notes) | App README | updated | Caveat from RF-002 of the Test stage: unset an exported `SPRING_PROFILES_ACTIVE` or `SPRINGDOC_*` variable before running tests | ✅ |
| `docs/Engineering Guide/01 Conventions.md` (new row, Verification line) | Eng Guide | updated | API documentation convention from the developer's decisions: springdoc generated from controllers, no hand-written annotations, on only under `in-memory`; Verification line test kinds | ✅ |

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
- Archive: `docs/Stories/archive/[HT-15] Add Swagger docs to PL/`
- PR title: `feat(pl): add swagger docs served under the in-memory profile`
- Tech debt: TD-1 (JWT bearer scheme in the OpenAPI description) already tracked in HT-10, with a comment added there during Document.
- External actions (developer answered "yes"): HT-15 moved to Done. No new tech-debt tickets (TD-1 is tracked in HT-10).
