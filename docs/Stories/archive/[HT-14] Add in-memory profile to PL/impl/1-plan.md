---
type: Implementation Plan
title: HT-14 Add in-memory profile to PL - Plan
description: How PL gets an in-memory Spring profile plus a Maven profile that puts H2 on the runtime classpath
tags: [pl, profile, in-memory, plan]
generated: { by: process:dev-plan, at: 2026-12-01T06:39:59Z }
updated: { by: process:dev-plan, at: 2026-12-01T06:39:59Z }
---

# HT-14: Add in-memory profile to PL — Plan

| Field   | Value                                |
| ------- | ------------------------------------ |
| Ticket  | HT-14                                |
| Intent  | [0-intent.md](0-intent.md)           |
| Branch  | `feat/HT-14-in-memory-profile`       |
| Created | 2026-12-01                           |

## Solution

Two switches, both named `in-memory` and both off by default. A **Maven profile** adds `com.h2database:h2` at `runtime` scope, so the default build and jar carry no H2. A **Spring profile**, defined by `application-in-memory.yaml` in main resources, overrides only the datasource (H2 in memory, MySQL mode, user `sa`, empty password); everything else (JPA, Liquibase, `sql.init.mode`) still comes from the existing `application.yaml`. The tests then use the same Spring profile instead of their own copy of the settings. Touches the PL container only; the default MySQL startup is not edited.

```mermaid
flowchart LR
    M["Maven profile in-memory<br/>pl/pom.xml: h2 at runtime scope"]:::changed --> CP["runtime classpath"]:::existing
    S["Spring profile in-memory<br/>application-in-memory.yaml"]:::changed --> DS["datasource: H2 in memory, MySQL mode"]:::changed
    B["application.yaml<br/>JPA, Liquibase, MySQL default"]:::existing --> DS
    DS --> L["Liquibase schema.sql<br/>pl:1, pl:2"]:::existing
    T["tests: application.properties<br/>spring.profiles.active=in-memory"]:::changed --> S
    classDef changed fill:#176B54,stroke:#104D3C,color:#fff
    classDef existing fill:#2C3E50,stroke:#1A252F,color:#fff
```

Planning decisions:

- **Step 1 (standalone tests-first) is skipped.** This is a build and configuration change, proven by live checks and by the existing 13-test suite; there is no new behaviour for a unit test to express.
- **Tests use `src/test/resources/application.properties`** (`spring.profiles.active=in-memory`), and the test `application.yaml` is deleted. A test `application.yaml` would shadow the main one on the classpath, so the profile file alone would lose JPA and Liquibase settings; a `.properties` file with a different name does not shadow. Tests now run on the real application settings plus the profile.
- **The Maven profile only adds the dependency.** It does not switch the Spring profile on; both are passed explicitly, as agreed.
- **Same H2 URL as today:** `jdbc:h2:mem:pl;MODE=MySQL;DB_CLOSE_DELAY=-1`. No H2 console, no seed data, no secrets (H2 in memory, user `sa`, empty password).
- **No architecture audit:** one module, a configuration change, no new contract or boundary.
- **Docs** (`pl/README.md`, the PL LLD configuration section) are written in the Document stage, as for HT-7; the acceptance criteria below cover behaviour only.

## Acceptance Criteria

- [ ] `AC-1` — `pl/src/main/resources/application-in-memory.yaml` exists and sets only the H2 datasource (url `jdbc:h2:mem:pl;MODE=MySQL;DB_CLOSE_DELAY=-1`, driver, user `sa`, empty password); `git diff main -- pl/src/main/resources/application.yaml` is empty.
- [ ] `AC-2` — `pl/pom.xml` has a Maven profile `in-memory`, not active by default, adding `h2` at `runtime` scope; a jar built without it has no `h2-*.jar` under `BOOT-INF/lib`, a jar built with `-Pin-memory` has one.
- [ ] `AC-3` — With `-Pin-memory` and the Spring profile active and no MySQL reachable, `spring-boot:run` starts: the log shows profile `in-memory` active and Liquibase changesets `pl::1` and `pl::2` run on H2, and `POST /api/pl/v1/position` followed by `GET /api/pl/v1/position` returns the created position.
- [ ] `AC-4` — Without the profiles, the default configuration is unchanged: `spring-boot:run` with no profile still tries MySQL at `localhost:3306` and fails on the connection, with no silent fall back to H2.
- [ ] `AC-5` — The tests run on the `in-memory` profile: `src/test/resources/application.yaml` is gone, the test log shows profile `in-memory` active, and `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify` ends BUILD SUCCESS with 13 tests, 0 failures.
- [ ] `AC-6` — No H2 console and no seed data: `grep -rn "h2-console\|h2.console" pl/src` finds nothing and no `data.sql` exists under `pl/src`.

## Steps

### Step 1 — Build: Maven profile `in-memory`

**Changes:**

- `pl/pom.xml` — add `<profiles>` with profile id `in-memory` (not active by default) holding dependency `com.h2database:h2` with `runtime` scope. The existing `test`-scoped H2 stays.
- Tests: none (see the planning decision).

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean package -DskipTests` then `unzip -l pl/target/pl-0.0.1-SNAPSHOT.jar | grep h2`
> Expected: BUILD SUCCESS, no `h2` line
>
> Run: the same with `-Pin-memory`
> Expected: BUILD SUCCESS, a `BOOT-INF/lib/h2-*.jar` line; the build shows no duplicate-dependency warning

### Step 2 — Config: Spring profile `in-memory`

**Depends on:** Step 1.

**Changes:**

- `pl/src/main/resources/application-in-memory.yaml` — `spring.datasource` url, driver-class-name, username, password for H2 in memory. Nothing else.

**Verification:**

> Run (background, local only): `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml spring-boot:run -Pin-memory -Dspring-boot.run.profiles=in-memory`
> Expected: the log shows `The following 1 profile is active: "in-memory"`, Liquibase running `pl::1` and `pl::2`, and "Started PlApplication"
>
> Run: `curl -s -X POST localhost:8080/api/pl/v1/position -H 'Content-Type: application/json' -d '{"name":"Accountant","description":"Keeps the books"}'` then `curl -s localhost:8080/api/pl/v1/position`
> Expected: the POST returns `seqNum` 1 and a `uuid`; the GET lists that position. Stop the process afterwards.
>
> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml spring-boot:run` (no profiles)
> Expected: startup fails on a connection error to `localhost:3306`; no H2 is used

### Step 3 — Tests: reuse the profile

**Depends on:** Step 2.

**Changes:**

- `pl/src/test/resources/application.yaml` — deleted.
- `pl/src/test/resources/application.properties` — new, one line: `spring.profiles.active=in-memory`.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS, 13 tests, 0 failures; the test log shows profile `in-memory` active
>
> Run: `grep -rn "h2-console\|h2.console" pl/src; find pl/src -name "data*.sql"`
> Expected: no output
