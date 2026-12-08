---
id: 0e8d9f44
type: Implementation Plan
title: HT-20 Update codebase to match architecture changes - Plan
description: How HT-20 turns the standalone PL Boot app into one Maven reactor with an app module, a PL library module, the utilities, and build-enforced module boundaries
tags: [architecture, maven, multi-module, plan]
generated: { by: process:dev-plan, at: 2026-12-07T18:55:00Z }
updated: { by: process:dev-plan, at: 2026-12-07T19:30:00Z }
---

# HT-20: Update codebase to match architecture changes — Plan

| Field   | Value                               |
| ------- | ----------------------------------- |
| Ticket  | HT-20                               |
| Intent  | [0-intent.md](0-intent.md)          |
| Branch  | `refactor/HT-20-multi-module-app`   |
| Created | 2026-12-07                          |

## Solution

A root `pom.xml` acts as parent and aggregator (parent `spring-boot-starter-parent` 3.5.16). Its modules are `utilities/rest-helper`, `utilities/exceptions`, `utilities/utils`, `pl` and a new `app`.

- **`app/` is the only runnable artifact.** `AccountingApplication` sits alone in the root package `com.accounting`, so component, entity and repository scanning cover every module. All other app-owned code (the OpenAPI bean) lives under `com.accounting.app..`. The app also holds the yaml config and a Liquibase master changelog that includes each module's changelog.
- **`pl/` becomes a plain library jar.** It keeps all its code, REST paths and changesets, and its tests bootstrap through a test-only `@SpringBootApplication`.
- **Boundaries are enforced twice:**
  - The Maven graph lets business modules depend only on `utilities/*`.
  - An ArchUnit test in `app` fails the build when a business module uses another business module or app code, when a utility uses a business module, or when a separate service (RP or security) lands on the app classpath.

HLD containers: PL now, GL, IV and FA as they arrive. Security and RP stay separate services and are untouched. Reused as is: every PL class, the MapStruct and Lombok processor setup, the `in-memory` Spring and Maven profiles, the DB settings, and the existing 96 tests. HLD v1, the LLDs, READMEs, agents and skills that name the old build command or `schema.sql` are updated in the Document stage, as the intent asks.

```mermaid
flowchart TB
    ROOT["root pom.xml<br/>parent + aggregator"]:::changed
    subgraph APPJ["app (runnable jar)"]
      MAIN["AccountingApplication<br/>com.accounting"]:::changed
      CFG["application*.yaml<br/>com.accounting.app.configuration"]:::changed
      MASTER["db/changelog/master.yaml"]:::changed
      ARCH["ArchitectureTest (ArchUnit)"]:::changed
    end
    subgraph PLJ["pl (library jar)"]
      PLCODE["entities, repositories,<br/>services, controllers, mappers"]:::existing
      PLSQL["db/changelog/pl.sql<br/>header logicalFilePath"]:::changed
    end
    subgraph UT["utilities"]
      RH["rest-helper"]:::existing
      EX["exceptions"]:::existing
      UU["utils"]:::existing
    end
    ROOT -. modules .-> APPJ & PLJ & UT
    MAIN --> PLCODE
    MASTER -- include --> PLSQL
    PLCODE --> RH
    ARCH -. checks .-> PLCODE
    GL["gl / fa / iv (future)"]:::future -.-> RH
    classDef changed fill:#176B54,stroke:#104D3C,color:#fff
    classDef existing fill:#2C3E50,stroke:#1A252F,color:#fff
    classDef future fill:#7F8C8D,stroke:#5D6D7E,color:#fff
```

Decisions taken while planning (architecture audit RF-001..RF-008 in `2-report.md`):

- `AccountingApplication` alone sits in `com.accounting`. All other app code goes under `com.accounting.app..` (RF-005).
- `schema.sql` moves to `pl/src/main/resources/db/changelog/pl.sql`, with `logicalFilePath` in the header line, so later `pl:7+` changesets inherit it (RF-004). The value is the exact `FILENAME` that the current build records in `DATABASECHANGELOG`, measured in Step 1 before the move (RF-003).
- springdoc and the OpenAPI bean move from `pl` to `app`. The title stays `PL API`, so `/v3/api-docs` is unchanged (RF-006); renaming it waits for a second module.
- `application.yaml` keeps `PL_DB_URL`, `PL_DB_USERNAME`, `PL_DB_PASSWORD` and the `pl` database default as they are, so no schema-per-module work slips in.
- Module packages under ArchUnit are `pl`, `gl`, `fa` and `iv` (IV per CLAUDE.md and HLD; the Confluence "IN" is read as IV). Utility roots are exact: `com.accounting.resthelper..`, `com.accounting.exceptions..`, `com.accounting.utils..` (RF-002). Rules whose subject is empty today use `allowEmptyShould(true)` (RF-002).
- `spring-boot-maven-plugin` leaves `pl` in Step 1, so `app` sees PL classes in a plain jar (RF-001).
- ArchUnit `com.tngtech.archunit:archunit-junit5` 1.5.1 (the current release on Maven Central; resolution is checked in Step 1), in test scope in `app` only.

## Acceptance Criteria

- [ ] `AC-1` — From the repo root with `~/.m2/repository/com/accounting` deleted first, `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn clean verify` ends in `BUILD SUCCESS`. The reactor order is rest-helper, exceptions, utils, pl, app, and no manual `mvn install` is needed.
- [ ] `AC-2` — All existing test cases still pass, 96 in total with 0 failures and 0 errors: 91 in `pl` plus the 5 Swagger cases moved unchanged to `app`.
- [ ] `AC-3` — `pl` is a plain library. `pl/target/pl-0.0.1-SNAPSHOT.jar` has no `BOOT-INF/`, there is no `@SpringBootApplication` under `pl/src/main`, and `pl/pom.xml` has no `spring-boot-maven-plugin`.
- [ ] `AC-4` — `app/target/app-0.0.1-SNAPSHOT.jar` is a Boot jar. Built with `-Pin-memory` and started with `--spring.profiles.active=in-memory`, `GET /api/pl/v1/position` returns 200 `[]`, and `/v3/api-docs` returns title `PL API` and lists the ten PL paths plus `/api/dummy`.
- [ ] `AC-5` — The PL REST contract is unchanged. The diff touches no file under `pl/src/main/java/com/accounting/pl/{api,entity,constant}` and no rest-helper DTO. `pl.sql` matches the old `schema.sql` byte for byte except its first line.
- [ ] `AC-6` — Liquibase records all six PL changesets under the `FILENAME` measured in Step 1. An app test reads `DATABASECHANGELOG` after startup and finds ids `1..6`, author `pl`, and that exact filename.
- [ ] `AC-7` — The ArchUnit test passes on the real code. A scratch violation makes it fail with a rule message and passes again after the revert. The violation is a temporary `app/src/main/java/com/accounting/gl/Scratch.java` that references `com.accounting.pl.entity.PositionEntity`; Maven already stops `pl` from seeing `app`.
- [ ] `AC-8` — Out of scope stays untouched:
  - no `@Table(schema=…)`;
  - no Flyway dependency;
  - no change to id generation (`findFirstByCompanyIdOrderByIdDesc` still used);
  - no cache configuration;
  - unchanged `PL_DB_*` settings;
  - no `gl/`, `fa/` or `iv/` folders.
- [ ] `AC-9` — Docs match the new layout. Outside `docs/Stories/archive/`, nothing still says `mvn -f pl/pom.xml`, nothing tells you to `mvn install` rest-helper, and no PL doc names `schema.sql` as the changelog path. HLD v1 (System Overview and Containers/PL.md) states that GL, PL, FA and IV ship as one application with separate code modules, that security and RP are separate services, and that the in-process integration path between modules is an open item.

## Steps

### Step 1 — Build: root reactor with the utilities, pl without the Boot plugin

**Changes:**

- Measure first, before any change: add a temporary `@SpringBootTest @ActiveProfiles("in-memory")` test in `pl` that prints `SELECT DISTINCT FILENAME FROM DATABASECHANGELOG`, run it on the current build, then delete it (never committed). Record the value and its source (H2, current build) in the report.
- `pom.xml` (new): `com.accounting:accounting:0.0.1-SNAPSHOT`, `packaging pom`, parent `spring-boot-starter-parent` 3.5.16.
  - properties `java.version` 17, `mapstruct.version`, `springdoc.version`, `archunit.version`;
  - `dependencyManagement` for rest-helper, exceptions, utils, pl (`${project.version}`), mapstruct, springdoc, archunit-junit5;
  - `pluginManagement`: the compiler plugin with the Lombok, binding and MapStruct processors;
  - modules: the three utilities plus `pl`.
- `utilities/{rest-helper,exceptions,utils}/pom.xml`: the parent becomes `com.accounting:accounting` (`relativePath ../../pom.xml`), and the duplicated `java.version` is dropped.
- `pl/pom.xml`: the parent becomes the root, versions come from management, compiler config is inherited, and `spring-boot-maven-plugin` is removed (RF-001).
- `.gitignore`: add `target/`.

**Verification:**

> Run: `rm -rf ~/.m2/repository/com/accounting && JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn clean verify`, then `mvn dependency:get -Dartifact=com.tngtech.archunit:archunit-junit5:1.5.1`
> Expected: the reactor lists 4 modules and ends in `BUILD SUCCESS`, with 96 pl tests and 0 failures (rest-helper resolved from the reactor); ArchUnit 1.5.1 resolves; the measured `FILENAME` is noted in the report.

### Step 2 — Tests: app module skeleton and its cases (red)

Depends on Step 1.

**Changes:**

- `app/pom.xml` (new): `com.accounting:app`, parent the root, depending on `pl` and springdoc (needed in Step 3); test scope gets spring-boot-starter-test, h2 and archunit-junit5; the `in-memory` Maven profile adds runtime h2. Add `app` to the root modules.
- `git mv` the Swagger tests to `app/src/test/java/com/accounting/app/SwaggerEnabledApiTest.java` and `SwaggerDisabledByDefaultApiTest.java`. Only the package line changes; the assertions stay.
- `app/src/test/java/com/accounting/app/LiquibaseChangelogTest.java` (new): asserts AC-6 with the measured filename.
- `app/src/test/java/com/accounting/app/ArchitectureTest.java` (new; ArchUnit, imports `com.accounting`, excludes tests). Its rules:
  - no class in `com.accounting.{pl,gl,fa,iv}..` depends on another of these module packages;
  - no business-module class depends on the package `com.accounting` (exact) or `com.accounting.app..`;
  - no class in `com.accounting.{resthelper,exceptions,utils}..` depends on a business module;
  - no class resides in `com.accounting.rp..` or `com.accounting.security..` (the separate services' roots). In-app JWT validation, when it comes, goes under `com.accounting.app.security..` or a utility root, and the test says so in a comment;
  - the imported classes contain `com.accounting.pl.entity.PositionEntity` (guards against an empty import);
  - every `@Entity` resides in `com.accounting.*.entity..`.

  Rules whose subject is empty today use `allowEmptyShould(true)`.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn clean verify`
> Expected: `pl` green (91), and `app` red for the expected reason. The `@SpringBootTest` cases fail with "Unable to find a @SpringBootConfiguration" because there is no main yet. The ArchUnit cases pass against the real PL classes. A permanent assertion in `ArchitectureTest` checks that the imported classes contain `com.accounting.pl.entity.PositionEntity`, so an empty import can never pass. This is recorded as a passed acceptance check (`--source self`).

### Step 3 — PL: turn pl into a library

Depends on Step 2.

**Changes:**

- `pl/pom.xml`: remove the springdoc dependency.
- Delete `pl/src/main/java/com/accounting/pl/PlApplication.java`. Move `pl/.../configuration/OpenApiConfiguration.java` to `app/src/main/java/com/accounting/app/configuration/OpenApiConfiguration.java`, changing only the package (title stays `PL API`).
- `git mv pl/src/main/resources/schema.sql pl/src/main/resources/db/changelog/pl.sql`. The first line becomes `--liquibase formatted sql logicalFilePath:<measured FILENAME>`; the changesets themselves are not touched.
- `git mv` `pl/src/main/resources/application.yaml` and `application-in-memory.yaml` to `app/src/main/resources/`. Only the Liquibase `change-log` changes, to `classpath:db/changelog/master.yaml`. The `PL_DB_*` variables and the `pl` database default stay exactly as they are.
- `pl/src/test/java/com/accounting/pl/PlTestApplication.java` (new, `@SpringBootApplication`).
- `pl/src/test/resources/application.yaml` copies the app's `ddl-auto: none`, `sql.init.mode: never` and springdoc-free settings, with Liquibase `classpath:db/changelog/pl.sql`. `pl/src/test/resources/application-in-memory.yaml` gets the same H2 datasource as the app's.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -pl pl -am clean verify`
> Expected: `BUILD SUCCESS`, 91 pl tests, 0 failures. `unzip -l pl/target/pl-0.0.1-SNAPSHOT.jar | grep -c BOOT-INF` returns 0. `grep -r SpringBootApplication pl/src/main` finds nothing (AC-3). `diff <(tail -n +2 <old schema.sql from git>) <(tail -n +2 pl/src/main/resources/db/changelog/pl.sql)` is empty (AC-5).

### Step 4 — App: runnable application and master changelog

Depends on Step 3.

**Changes:**

- `app/src/main/java/com/accounting/AccountingApplication.java` (new): `@SpringBootApplication` with `main`.
- `app/src/main/resources/db/changelog/master.yaml` (new): `databaseChangeLog: - include: file: db/changelog/pl.sql`.
- `app/pom.xml`: add `spring-boot-maven-plugin`, with Lombok excluded.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn clean verify` from the root
> Expected: `BUILD SUCCESS`, with 91 pl tests, 5 Swagger tests and the new app cases, 0 failures (AC-1, AC-2, AC-6, AC-7 positive).
>
> Run: `mvn -Pin-memory -DskipTests package`, then `java -jar app/target/app-0.0.1-SNAPSHOT.jar --spring.profiles.active=in-memory`, then `curl -s localhost:8080/api/pl/v1/position` and `curl -s localhost:8080/v3/api-docs | jq '.info.title, (.paths|keys)'`
> Expected: `[]`, `"PL API"`, the ten PL paths and `/api/dummy` (AC-4). Stop the app afterwards.
>
> Run: add the scratch `app/src/main/java/com/accounting/gl/Scratch.java` referencing `PositionEntity`, run `mvn -pl app -am verify -Dtest=ArchitectureTest -Dsurefire.failIfNoSpecifiedTests=false`, then delete it and rerun.
> Expected: the cross-module rule fails with its message, then passes after the revert (AC-7 negative).
