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
| Status | ✅ Complete |
| Phase  | 🎯 Context ✅ · 🚀 Ceremony ✅ · 📋 Plan ✅ · 🔨 Implement ✅ · 🧪 Test ✅ · 📝 Document ✅ · 🏁 Completion ✅ |

## Progress

| #   | Step         | Status     | Notes | Test | Docs |
| --- | ------------ | ---------- | ----- | ---- | ---- |
| 1 | Build: root reactor with the utilities, pl without the Boot plugin | ✅ Done | Root reactor builds 5 projects with no manual install; 96 tests green; stored Liquibase filename is `schema.sql` | ✅ | ✅ |
| 2 | Tests: app module skeleton and its cases (red) | ✅ Done | app skeleton; Swagger tests moved; Liquibase + ArchUnit tests; red as expected (no main) | ✅ | ✅ |
| 3 | PL: turn pl into a library | ✅ Done | pl is a plain jar; config and OpenAPI moved to app; changelog renamed with logicalFilePath schema.sql; 91 tests green | ✅ | ✅ |
| 4 | App: runnable application and master changelog | ✅ Done | AccountingApplication + master changelog + Boot plugin; 103 tests green; jar serves PL API; ArchUnit catches a violation | ✅ | ✅ |

<!--
Status values : ⏳ Pending · 🔄 Active · ✅ Done · ⚠️ Blocked · ⏭️ Skipped
Test / Docs   : ✅ done · — not applicable · (empty) = not yet run
-->

## Stage Metrics

<!-- dev-metrics-stage:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the stage's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the stage. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem stages without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 31m 6s · Wait: 13h 51m 30s · Unclassified: 9s

| Stage | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| context | 2026-12-07T18:24:33.595Z | 2026-12-07T18:31:27.203Z | 6m 54s | 25s | 6m 28s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| ceremony | 2026-12-07T18:31:27.269Z | 2026-12-07T18:33:09.312Z | 1m 42s | 20s | 1m 22s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| plan | 2026-12-07T18:33:09.372Z | 2026-12-07T18:38:47.736Z | 5m 38s | 4m 43s | 55s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| implement | 2026-12-07T18:38:47.795Z | 2026-12-07T18:52:56.470Z | 14m 9s | 6m 8s | 7m 56s | unavailable | unavailable | from_tracking_start | 1 | 1 | ⚠️ failed check |
| test | 2026-12-07T18:52:56.522Z | 2026-12-08T05:33:18.501Z | 10h 40m 22s | 4m 28s | 10h 35m 54s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| document | 2026-12-08T05:33:18.567Z | 2026-12-08T08:44:04.515Z | 3h 10m 46s | 14m 0s | 2h 56m 46s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| completion | 2026-12-08T08:44:08.324Z | 2026-12-08T08:47:17.625Z | 3m 9s | 1m 1s | 2m 8s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |

Quality (recorded inventory): findings 47 · open 0 · PR findings 0 · critical 0 · debt 1 · tests written 8 · latest failed cases unavailable · failed test runs 1. Counts describe recorded coverage, not a quality score; kind/severity/resolution breakdowns are in [stat.json](stat.json).
<!-- dev-metrics-stage:end -->

## Step Metrics

<!-- dev-metrics-step:start -->
Source: [stat.json](stat.json). **Elapsed** = wall-clock time from the step's first start to its completion (includes any wait). **Work** = summed observed work intervals (active effort) within that span. **Wait** = summed observed wait intervals (blocked on developer input, approval, or an external dependency) within that span. Work + Wait can read less than Elapsed when time went unclassified, or more after a retry reopened the step. Durations are shown as `Xh Ym Zs`, rounded to the nearest second; open intervals are excluded from Elapsed/Work/Wait. **Flags** surfaces non-initial attempt triggers (🔁 retried/rework, 🔀 scope change, 🔓 reopened) and any failed check (⚠️), derived from recorded data — never a new judgment call — so a reader can scan for problem steps without parsing every row. Token subtotals have unavailable coverage; ticket usage is not allocated to individual units.

Observed work: 31m 6s · Wait: 13h 51m 30s · Unclassified: 9s

| Step | Started (UTC) | Completed (UTC) | Elapsed | Work | Wait | Input tokens | Output tokens | Coverage | Attempts | Failed checks | Flags |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| step-01: Build: root reactor with the utilities, pl without the Boot plugin | 2026-12-07T18:39:00.839Z | 2026-12-07T18:40:39.612Z | 1m 39s | 1m 39s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-02: Tests: app module skeleton and its cases (red) | 2026-12-07T18:40:39.660Z | 2026-12-07T18:41:46.404Z | 1m 7s | 1m 7s | 0s | unavailable | unavailable | from_tracking_start | 1 | 1 | ⚠️ failed check |
| step-03: PL: turn pl into a library | 2026-12-07T18:41:46.458Z | 2026-12-07T18:42:50.956Z | 1m 4s | 1m 4s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
| step-04: App: runnable application and master changelog | 2026-12-07T18:42:51.018Z | 2026-12-07T18:44:55.197Z | 2m 4s | 2m 4s | 0s | unavailable | unavailable | from_tracking_start | 1 | 0 | — |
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
| RF-010 | test | implementation-review | docs | — | medium | introduced | Docs and harness still name the old layout: the Conventions Schema rows and the `@pl` agent say changesets live in `schema.sql`; `.claude/skills/dev/references/05-test.md:33`, `.claude/agents/pl.md:14`, `.claude/agents/onboarding.md:31`, `pl/README.md:47`, `utilities/README.md` give `mvn -f pl/pom.xml` / a manual rest-helper install. A future ticket could recreate `schema.sql` (not in `master.yaml`) or run a build that skips the app tests. | `@pl` review finding 1, 8; `@architect` audit findings 10, 11, 14 | doc-updated | — | Fixed in the Document stage under AC-9 by `@docs-writer`: Conventions, `@pl`/`@onboarding` agents, `05-test.md`, READMEs now use the root reactor commands and `db/changelog/<module>.sql`. |
| RF-011 | test | implementation-review | design | — | medium | advisory | ArchUnit sees compile-time references only: a rest-helper interface implemented by a PL bean and injected into a future GL bean would couple modules in-process through Spring DI without failing any rule. How GL/PL/FA/IV integrate inside one app is not decided (HLD says REST between modules). | `@architect` audit finding 1; `ArchitectureTest.java`; HLD v1 System Overview, Shared libraries | doc-updated | — | Developer chose 1a: no rule now; recorded as an HLD open item in the Document stage, next to the undecided in-process integration path. HLD audit 7 (2026-12-08) re-found it: `System Overview.md:84` "module-to-module REST calls" must be qualified. Javadoc in `ArchitectureTest` states the limit. |
| RF-012 | test | implementation-review | improve | — | low | introduced | No rule enforced that only `AccountingApplication` sits in `com.accounting`; a class in another root (e.g. `com.accounting.config`, or an RP root other than `rp`) escaped every rule. | `@architect` audit findings 2, 3 | fixed | — | Added `everyClassLivesInAKnownRoot` (allow-list: modules, utility roots, `com.accounting.app..`, only `AccountingApplication` in the root). Scratch `com.accounting.config.Stray` failed it; removed (check `test-arch-neg-02`). Build `test-build-root-02` green. |
| RF-013 | test | implementation-review | improve | — | low | introduced | Entity rule `com.accounting.*.entity..` also accepted `app.entity` / `resthelper.entity` and ignored `@Embeddable` / `@MappedSuperclass`. | `@architect` audit finding 4 | fixed | — | Rule narrowed to `com.accounting.{pl,gl,fa,iv}.entity..` and extended to `@Embeddable` and `@MappedSuperclass` (`BaseEntity` passes). `test-build-root-02` green. |
| RF-014 | test | implementation-review | design | — | low | advisory | The importer only sees `app`'s classpath (`exceptions`, `utils` are on no module's classpath; an unwired future module passes silently); two rules repeat Maven guarantees. | `@architect` audit findings 5, 6 | accepted | — | Not vacuous today (PL import guard, AC-7 negative check). Javadoc now says to add an import guard per module as it is wired in and that two rules are defence in depth. |
| RF-015 | test | implementation-review | improve | — | low | introduced | The app got web, JPA, Liquibase and the MySQL driver only transitively from the `pl` library; runtime wiring belongs to the app. | `@pl` review findings 2, 3; `@architect` audit finding 7 | fixed | — | `app/pom.xml` declares web, data-jpa, liquibase-core and mysql-connector-j (runtime); `pl/pom.xml` drops the driver and scopes liquibase-core to test (`@pl`). Build green (91 + 13); jar holds liquibase, mysql and h2 and serves `/api/pl/v1/position` (check `test-live-02`). |
| RF-016 | test | implementation-review | improve | — | low | introduced | `pl` kept the `in-memory` Maven profile (runtime H2) although it can no longer run; under `-Pin-memory` it leaked H2 into the app's runtime classpath. | `@pl` review finding 5; `@architect` audit finding 8 | fixed | — | Profile removed from `pl/pom.xml` (`@pl`); the app's own profile supplies H2. `test-build-root-02` green. |
| RF-017 | test | implementation-review | improve | — | low | introduced | `pl/src/test/resources/application.yaml` copied the app's name and MySQL datasource although every pl test runs under `in-memory`, so it could drift silently. | `@pl` review finding 6 | fixed | — | Trimmed to `ddl-auto`, `liquibase.change-log`, `sql.init.mode` with a comment that it mirrors the app yaml (`@pl`). 91 pl tests green. |
| RF-018 | test | implementation-review | design | — | low | pre-existing | `ehcache:jakarta` is declared in `pl` but unused and now reaches the app transitively. | `@pl` review finding 4; `pl/pom.xml` | accepted | — | Predates HT-20; caching is HT-9's scope (provider likely moves to app). No change here. |
| RF-019 | test | implementation-review | design | — | low | introduced | App-owned config is still PL-named: `spring.application.name: pl`, OpenAPI bean `plOpenApi` / title `PL API`, `PL_DB_*` variables, H2 db `pl`, test db `plswagger`. | `@pl` review finding 7; `@architect` audit findings 12, 13; `app/src/main/resources/application.yaml:3` | tech-debt | TD-1 | Developer chose 2a: kept as is, tracked as TD-1 (HLD audit 8 re-found it, no HLD change); rename when a second module lands. |
| RF-020 | test | implementation-review | improve | — | info | ruled-out | The Lombok exclude in the app's Boot plugin does nothing, because Lombok is `optional` in `pl` and never reaches `app`. | `@architect` audit finding 9; `app/pom.xml` | accepted | — | Harmless and protects against a future non-optional Lombok dependency; kept. |
| RF-021 | test | implementation-review | design | — | info | advisory | `LiquibaseChangelogTest` proves the stored filename on a fresh H2, not on a database migrated earlier; an older Liquibase could have stored `classpath:schema.sql`. | `@architect` audit finding 15 | accepted | — | Measured `schema.sql` with Liquibase 4.31.1, the only version this repo has used; risk low. Optional one-off check against a pre-HT-20 MySQL before first deployment is a guarded command for the developer. |
| RF-022 | test | implementation-review | docs | — | info | introduced | The Step 2 implementation note was duplicated in `2-report.md`. | `@pl` review finding 9; `@architect` audit finding 16 | fixed | — | Duplicate removed. |
| RF-023 | document | hld-audit | deviation | contradiction | high | introduced | HLD v1 says every module is independently built and deployed (`System Overview.md:5,13,67`, `Containers/PL.md:15`); PL is now a library jar deployed inside `app/`. | `@architect` HLD audit 1; `app/pom.xml`, `pl/pom.xml` | doc-updated | — | Developer (2026-12-08, "continue" on the four recommendations): retarget HLD v1 per intent answer 4; System Overview and PL.md rewritten in Document. |
| RF-024 | document | hld-audit | deviation | contradiction | medium | introduced | HLD says modules share no code and have their own codebase (`System Overview.md:63`); a shared root parent/aggregator pom now governs pl, app and utilities. No module uses another's code (ArchUnit-enforced). | `@architect` HLD audit 2; `pom.xml` | doc-updated | — | Developer (2026-12-08, "continue" on the four recommendations): retarget with RF-023; "share no code / own codebase" wording rewritten. |
| RF-025 | document | hld-audit | deviation | contradiction | medium | introduced | `Containers/GL.md:15`, `FA.md:15`, `IV.md:15`, HLD `README.md:17`, `v1/index.md:4` still say independent codebase/deployment, contradicting the layout the code fixes for gl/fa/iv; plan AC-9 named only System Overview and PL.md. | `@architect` HLD audit 3; `ArchitectureTest.java` BUSINESS_MODULES | doc-updated | — | Developer (2026-12-08, "continue" on the four recommendations): v1 update widened to GL.md, FA.md, IV.md, HLD README and v1 index. |
| RF-026 | document | hld-audit | deviation | contradiction | low | introduced | `Containers/PL.md:59` names `schema.sql`; the changelog is now `pl/.../db/changelog/pl.sql` (logicalFilePath `schema.sql`) included from the app's `master.yaml`. GL/FA/IV/RP still name `schema.sql` as a convention. | `@architect` HLD audit 4 | doc-updated | — | Developer (2026-12-08, "continue" on the four recommendations): changelog location updated in PL.md; schema.sql convention updated in GL/FA/IV/RP. |
| RF-027 | document | hld-audit | deviation | extension | medium | introduced | No HLD container for the `app` composition root (runtime wiring, config, master changelog, OpenAPI) or for the separate security service named by the Confluence decision and `ArchitectureTest`. | `@architect` HLD audit 5, 6; `app/`, `ArchitectureTest.java` | doc-updated | — | Developer (2026-12-08, "continue" on the four recommendations): app composition root and separate security service added to the System Overview. |
| RF-028 | document | hld-audit | deviation | extension | low | introduced | `ArchitectureTest` enforces boundary rules the HLD does not state (module isolation, no module→app, utilities→modules, rp/security off classpath, package allow-list, entity packages). | `@architect` HLD audit 6 | doc-updated | — | Developer (2026-12-08, "continue" on the four recommendations): enforced module boundaries described in the System Overview. |
| RF-029 | document | hld-audit | deviation | omission | low | pre-existing | HLD requires Docker / Docker Compose deployment; the new runnable `app` has no Dockerfile or compose file (none existed before HT-20 either). | `@architect` HLD audit 9; `System Overview.md:88` | accepted | — | Developer (2026-12-08, "continue" on the four recommendations): accepted as out of scope; HT-20 changes the layout only and no Dockerfile existed before. |
| RF-030 | document | doc-consistency | docs | — | medium | introduced | RP agent still names `schema.sql` and uses the old independence wording. | `@architect` consistency round 1; `.claude/agents/rp.md:19`, `:9`, `:35` | fixed | — | Fixed by `@docs-writer` in round 1 (Javadoc fixed inline); re-checked in round 2. |
| RF-031 | document | doc-consistency | docs | — | medium | introduced | Schema row puts every module's changelog in the app's `master.yaml`; RP runs its own. | `@architect` consistency round 1; `docs/Engineering Guide/01 Conventions.md:36` | fixed | — | Fixed by `@docs-writer` in round 1 (Javadoc fixed inline); re-checked in round 2. |
| RF-032 | document | doc-consistency | docs | — | low | introduced | Says modules are independent codebases and deployments; the layer table has no `app`/`utilities` rows. | `@architect` consistency round 1; `.claude/agents/architect.md:78`, `:39-45` | fixed | — | Fixed by `@docs-writer` in round 1 (Javadoc fixed inline); re-checked in round 2. |
| RF-033 | document | doc-consistency | docs | — | low | introduced | "Empty until the payroll controller exists", but controllers exist. | `@architect` consistency round 1; `docs/System Architecture (LLD)/utilities/00. Overview.md:64,116` | fixed | — | Fixed by `@docs-writer` in round 1 (Javadoc fixed inline); re-checked in round 2. |
| RF-034 | document | doc-consistency | docs | — | low | introduced | Says there's no migrate command and to copy example env files, and that the app runs GL/IV/FA, which isn't wired in. | `@architect` consistency round 1; `.claude/agents/onboarding.md:32,33,38` | fixed | — | Fixed by `@docs-writer` in round 1 (Javadoc fixed inline); re-checked in round 2. |
| RF-035 | document | doc-consistency | docs | — | low | introduced | "app is not an HLD container" while the System Overview lists it as a container. | `@architect` consistency round 1; `docs/System Architecture (LLD)/README.md:13`, `app/00. Overview.md:13` | fixed | — | Fixed by `@docs-writer` in round 1 (Javadoc fixed inline); re-checked in round 2. |
| RF-036 | document | doc-consistency | docs | — | low | introduced | "service" is forbidden but used for RP; App is "not a module" although it is a Maven module; Introduced in holds a path. | `@architect` consistency round 1; `docs/Engineering Guide/Documentation/07 Terminology.md:39-40` | fixed | — | Fixed by `@docs-writer` in round 1 (Javadoc fixed inline); re-checked in round 2. |
| RF-037 | document | doc-consistency | docs | — | low | introduced | Claims Maven enforces no module-to-module dependency; it is by declaration only. | `@architect` consistency round 1; `System Overview.md:99`, `ArchitectureTest.java:27` | fixed | — | Fixed by `@docs-writer` in round 1 (Javadoc fixed inline); re-checked in round 2. |
| RF-038 | document | doc-consistency | docs | — | low | introduced | Single-module command has no `JAVA_HOME` prefix. | `@architect` consistency round 1; `CLAUDE.md:18` | fixed | — | Fixed by `@docs-writer` in round 1 (Javadoc fixed inline); re-checked in round 2. |
| RF-039 | document | doc-consistency | docs | — | low | introduced | "Integration path not decided" is an open question in HLD, against the certainty principle. | `@architect` consistency round 1; `System Overview.md:106`, `utilities/00. Overview.md:116` | fixed | — | Fixed by `@docs-writer` in round 1 (Javadoc fixed inline); re-checked in round 2. |
| RF-040 | document | doc-consistency | docs | — | low | introduced | Interim `app/` ownership is missing from the Layer scope, and the disclaimer still excludes deployment config. | `@architect` consistency round 1; `.claude/agents/pl.md:9,13` | fixed | — | Fixed by `@docs-writer` in round 1 (Javadoc fixed inline); re-checked in round 2. |
| RF-041 | document | doc-consistency | docs | — | low | pre-existing | `.harness/state/launch/answers.json:18` still describes the modules as deployed independently. | `@architect` consistency round 1 | accepted | — | Frozen launch record of the harness install, not a living doc; left as is. |
| RF-042 | document | doc-consistency | docs | — | low | introduced | App LLD still says Maven guarantees the module rules, contradicting the Javadoc and the System Overview. | `@architect` consistency round 2; `docs/System Architecture (LLD)/app/00. Overview.md:138` | fixed | — | Fixed by `@docs-writer` in round 2 (utilities Maven cell narrowed inline); re-checked in round 3. |
| RF-043 | document | doc-consistency | docs | — | low | introduced | "Enforced twice" overstates it: Maven blocks only some rows. | `@architect` consistency round 2; `System Overview.md:95` | fixed | — | Fixed by `@docs-writer` in round 2 (utilities Maven cell narrowed inline); re-checked in round 3. |
| RF-044 | document | doc-consistency | docs | — | low | introduced | Say Maven enforces module isolation; it is ArchUnit. | `@architect` consistency round 2; `01 Conventions.md:13`, `Containers/{GL,FA,IV,PL}.md`, `.claude/agents/{gl,fa,iv,pl}.md:9` | fixed | — | Fixed by `@docs-writer` in round 2 (utilities Maven cell narrowed inline); re-checked in round 3. |
| RF-045 | document | doc-consistency | docs | — | low | introduced | The Service term can be confused with the Spring `@Service` layer. | `@architect` consistency round 2; `07 Terminology.md:40` | fixed | — | Fixed by `@docs-writer` in round 2 (utilities Maven cell narrowed inline); re-checked in round 3. |
| RF-046 | document | doc-consistency | docs | — | low | pre-existing | `System Sizing.md:32` says the server size "is not yet decided", against the certainty principle. | `@architect` consistency round 2 | accepted | — | Predates HT-20 and is outside its doc scope; left for a sizing ticket. |
| RF-047 | document | doc-consistency | docs | — | low | introduced | "Maven blocks only module-to-app dependencies" (app LLD:138, `ArchitectureTest.java:27`) and "rows marked yes" (System Overview:95) missed the partial `rest-helper` cycle in row 101. | `@architect` consistency round 3 | fixed | — | Fixed inline with the reviewer's exact wording; root `mvn clean verify` green (pl 91, app 13). No round 4 (limit 3). |

<!-- One row per underlying issue; see patterns/review-gate.md. Empty means no recorded findings, not proof of review. -->

## Implementation Notes

- Ceremony: `@scrum-master` assigned HT-20 to the developer and moved it To Do → In Progress (2026-12-07). The developer overrode the readiness check: no labels, acceptance criteria, estimate, sprint or Epic.

### Step 1 — Build: root reactor with the utilities, pl without the Boot plugin

As planned. Before the move, a temporary `@SpringBootTest @ActiveProfiles("in-memory")` test in `pl` (deleted, never committed) printed `DATABASECHANGELOG.FILENAME` = `schema.sql` (source: H2, current build; Liquibase 4.31.1 normalises `classpath:schema.sql` the same way on every database). That value becomes the `logicalFilePath` in Step 3. The root `pom.xml` (inline) and the three utilities poms (inline) were changed; `@pl` changed `pl/pom.xml` (parent, managed versions, compiler and Boot plugins removed; its Lombok exclusion moves to `app` in Step 4). `target/` added to `.gitignore`. Root `mvn clean verify` with `~/.m2/repository/com/accounting` deleted: all five reactor projects SUCCESS, 96 tests, 0 failures (`step-01-build-run-01`); `archunit-junit5` 1.5.1 resolves; the `pl` jar has no `BOOT-INF/`.

### Step 2 — Tests: app module skeleton and its cases (red)

As planned, inline (no owner for `app/`). `app/pom.xml` depends on `pl` and springdoc; test scope spring-boot-starter-test, h2, archunit-junit5; `in-memory` Maven profile adds runtime h2. The two Swagger tests moved from `pl/src/test/.../pl/api/` to `app/src/test/java/com/accounting/app/` with plain `mv` (only the package line changed; Git sees the rename at commit). New `LiquibaseChangelogTest` (ids 1..6, author `pl`, filename `schema.sql`) and `ArchitectureTest` (6 cases, including the guard that `PositionEntity` is imported). The importer keeps jar archives, because in a reactor `verify` the `pl` classes reach `app` as a jar. Result as expected: pl 91 green; app red only in the 3 Spring test classes with "Unable to find a @SpringBootConfiguration"; ArchitectureTest 6/6 green (`step-02-test-run-01`, `step-02-acceptance-01`).

### Step 3 — PL: turn pl into a library

As planned. I moved the cross-boundary files myself with plain `mv` (no staging): `OpenApiConfiguration` to `app/src/main/java/com/accounting/app/configuration/` (only the package line changed, title still `PL API`); `application.yaml` and `application-in-memory.yaml` to `app/src/main/resources/` (only `change-log` changed, to `classpath:db/changelog/master.yaml`; `PL_DB_*` and the `pl` default are as before); `schema.sql` to `pl/src/main/resources/db/changelog/pl.sql`. `@pl` dropped springdoc from `pl/pom.xml`, set the `pl.sql` header to `--liquibase formatted sql logicalFilePath:schema.sql`, and added the test-only `PlTestApplication` plus `pl/src/test/resources/application.yaml` / `application-in-memory.yaml`. `@pl` has no delete tool, so I deleted `PlApplication.java`. Verified: `mvn -pl pl -am clean verify` BUILD SUCCESS, 91 tests, 0 failures, all found `PlTestApplication`; the `pl` jar has no `BOOT-INF/`; nothing under `pl/src/main` carries `@SpringBootApplication`; the changelog body is byte-identical to the old `schema.sql` from line 2 (`step-03-build-run-01`, `step-03-acceptance-01`).

### Step 4 — App: runnable application and master changelog

As planned, inline (no owner for `app/`), with two deviations in how the live check was run (not in what it checks):

- **Stale jar.** The first `mvn -Pin-memory -DskipTests package` (no `clean`) after a plain `verify` left the earlier repackaged jar in place, so it had no H2 inside and the app could not start. The effective pom showed H2 correctly in runtime scope under the profile, which ruled out the pom. Root cause: `spring-boot:repackage` kept the jar built by the previous `verify` without the profile. Fix: `mvn -Pin-memory -DskipTests -pl app -am clean package`; the jar then holds `BOOT-INF/lib/h2-2.3.232.jar`. Docs should use `clean package` for the runnable jar.
- **Port.** On this machine port 8080 is answered by a local nginx (404 page) before the app binds, so the app ran with `--server.port=18080`. The default port stays 8080; nothing changed in config.

Results: root `mvn clean verify` BUILD SUCCESS, pl 91 + app 12 (5 Swagger, 1 Liquibase, 6 ArchUnit), 0 failures (`step-04-test-run-01`). The running jar started `AccountingApplication`; `GET /api/pl/v1/position` → `[]` HTTP 200; `/v3/api-docs` → `PL API` v1 with the ten PL paths and `/api/dummy` (`step-04-acceptance-01`). A scratch `com.accounting.gl.Scratch` holding a `PositionEntity` field made `businessModulesDoNotDependOnEachOther` fail with its rule message; after deleting it the 6 ArchUnit cases pass (`step-04-acceptance-02`). The log still shows the application name `pl`, because `spring.application.name` was moved unchanged.

## Tech Debt

| #   | Description | Type | Tracker | Finding | Owner | Next action |
| --- | ----------- | ---- | ------- | ------- | ----- | ----------- |
| TD-1 | App-wide config still PL-named: `spring.application.name: pl`, `plOpenApi` / `PL API`, `PL_DB_*` variables, H2 db `pl`, test db `plswagger`. | cleanup | HT-21 | RF-019 | developer | Rename to app-level names in the ticket that adds the second business module. |

<!--
Type values: blocker · dependency · cleanup · security · performance · ux
Tracker: fill in once a task is created (e.g. HT-XX), otherwise —
Rows are added here by the Implement stage (references/04-implement.md, tech debt while working on a step) as debt is discovered.
-->

## Test Results

| Project | Build | Tests | Typecheck | Lint | Written | Passed | Failed | Skipped | Evidence |
| ------- | ----- | ----- | --------- | ---- | ------- | ------ | ------ | ------- | -------- |
| pl | ✅ | ✅ | — | — | 0 | 91 | 0 | 0 | `test-build-root-02` (root `mvn clean verify`); cases unchanged, 2 Swagger cases moved to app |
| app | ✅ | ✅ | — | — | 8 | 13 | 0 | 0 | `test-build-root-02`; written = `LiquibaseChangelogTest` (1) + `ArchitectureTest` (7); 5 Swagger cases moved from pl, assertions unchanged |
| utilities (rest-helper, exceptions, utils) | ✅ | — | — | — | 0 | — | — | — | built in the same reactor run; no tests exist |

<!-- One row per non-overlapping project/suite scope, updated to its latest run.
Written = new test cases in this change, not files/assertions. Passed/Failed/Skipped
= latest runner case counts. Use unavailable when unknown, never infer counts from
exit status. Explicit 0 requires evidence; — is not measured. Evidence links runner
output and the diff supporting Written. Historical failed runs remain in stat.checks.
-->

## Documentation

| Doc / section | Tier | Action | Why | Done |
| ------------- | ---- | ------ | --- | ---- |
| `Target Architecture (HLD)/v1/System Overview.md` | HLD | updated | One app for GL/PL/FA/IV, RP and security separate, `app` composition root, shared root pom, enforced boundaries, in-process integration open item incl. DI coupling (RF-011, RF-023, RF-024, RF-027, RF-028) | ✅ |
| `Target Architecture (HLD)/v1/Containers/PL.md` | HLD | updated | Deployed inside the app; changelog `db/changelog/pl.sql` via app `master.yaml` (RF-023, RF-026) | ✅ |
| `Target Architecture (HLD)/v1/Containers/GL.md`, `FA.md`, `IV.md` | HLD | updated | Module of the one app, not an independent deployment; changelog convention (RF-025, RF-026) | ✅ |
| `Target Architecture (HLD)/v1/Containers/RP.md` | HLD | updated | Stays a separate service; changelog convention (RF-026) | ✅ |
| `Target Architecture (HLD)/README.md`, `v1/index.md` | HLD | updated | "Five independent modules" note is false (RF-025) | ✅ |
| `System Architecture (LLD)/app/00. Overview.md` + `index.md` | LLD | new | Built composition root with no LLD home: main class, config, master changelog, OpenAPI, ArchUnit rules, `in-memory` profile, jar build (plan Steps 2, 4) | ✅ |
| `System Architecture (LLD)/README.md` | LLD | updated | Add the app row (plan Step 4) | ✅ |
| `System Architecture (LLD)/PL/00. Overview.md` | LLD | updated | PL is a library: no main, config and OpenAPI moved to app, `pl.sql` with logicalFilePath, test bootstrap, build command (plan Step 3, RF-010) | ✅ |
| `System Architecture (LLD)/utilities/00. Overview.md` | LLD | updated | Now in the root reactor with the root parent (plan Step 1) | ✅ |
| `Engineering Guide/01 Conventions.md` → Schema, Testing | Eng Guide | updated | `schema.sql` rows and build command stale (RF-010) | ✅ |
| `README.md`, `pl/README.md`, `utilities/README.md` | App README | updated | Build/run commands and changelog path stale (RF-010) | ✅ |
| `app/README.md` | App README | new | Run, build and profile instructions for the runnable app (plan Step 4) | ✅ |
| `CLAUDE.md` → Why, Conventions, Architecture | Harness | updated | Build command, deployment wording, `app/` row with `@pl` interim (RF-010, RF-023) | ✅ |
| `.claude/agents/pl.md`, `onboarding.md`, `gl.md`, `fa.md`, `iv.md` | Harness | updated | Build command, changelog path, "independent deployment unit" wording (RF-010, RF-025) | ✅ |
| `.claude/skills/dev/references/05-test.md:33` | Harness | updated | Build command stale (RF-010) | ✅ |
| `Engineering Guide/Documentation/07 Terminology.md` → Module, App | Eng Guide | updated | "Module" was defined as independently deployed; "App" added (RF-023) | ✅ |

<!-- Written by the Document stage (references/06-document.md Step 3) before any doc
is touched; Done is ticked as @docs-writer returns each row. Tier is one from
Documentation/02 Structure.md. Action: new · updated · retired. Why points at the
plan Solution, an implementation note or an RF row. Empty means no doc impact was
identified, not that docs were skipped; say so in a line below the table. -->

Consistency review: three `@architect` rounds (12, 4 and 1 low/medium findings, none high); all fixed or accepted (RF-030..RF-047). Closure ran clean: every RF row resolved, TD-1 has an owner and next action, root build green after the Javadoc wording edits.

## Completion

- Date: 2026-12-08
- Archive: `docs/Stories/archive/[HT-20] Update codebase to match architecture changes/`
- PR title: `refactor: restructure into one multi-module spring boot app`
- PR: _pending; added when the developer shares the link_
- External actions (developer: "all"): HT-21 created for TD-1 (`tech-debt`, relates to HT-20); HT-20 moved to Done

## Efforts Spent

| Date | Phase | Human time | AI tokens | Notes |
| ---- | ----- | ---------- | --------- | ----- |
| 2026-12-07 | Implement | sign-offs only | unavailable | 4 steps; `@pl` did the pl/ edits, the root/app/utilities work was inline |
