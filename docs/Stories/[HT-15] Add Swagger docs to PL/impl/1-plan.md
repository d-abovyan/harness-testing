---
type: Implementation Plan
title: HT-15 Add Swagger docs to PL - Plan
description: How PL gets springdoc-openapi Swagger UI and OpenAPI JSON, served only under the in-memory profile, and a README that links to it
tags: [pl, swagger, openapi, plan]
generated: { by: process:dev-plan, at: 2026-12-01T07:43:37Z }
updated: { by: process:dev-plan, at: 2026-12-01T07:43:37Z }
---

# HT-15: Add Swagger docs to PL — Plan

| Field   | Value                           |
| ------- | ------------------------------- |
| Ticket  | HT-15                           |
| Intent  | [0-intent.md](0-intent.md)      |
| Branch  | `feat/HT-15-swagger-docs`       |
| Created | 2026-12-01                      |

## Solution

Add `springdoc-openapi-starter-webmvc-ui` (2.8.17, already in the local Maven repository) as a normal dependency. springdoc reads the controllers (`PositionController`, `DummyController`) and serves the OpenAPI JSON at `/v3/api-docs` and the Swagger UI at `/swagger-ui.html`; no annotations are added to endpoints. Both features are switched off in `application.yaml` (`springdoc.api-docs.enabled` and `springdoc.swagger-ui.enabled` set to `false`) and switched on in `application-in-memory.yaml`, so the docs exist only when the `in-memory` Spring profile is active. One small `OpenAPI` bean gives the API a title ("PL API") and version (`v1`). `pl/README.md` gets the link and the run instruction. PL container only; the default MySQL startup changes by two disabled flags.

```mermaid
flowchart LR
    C["PositionController, DummyController<br/>unchanged"]:::existing --> SD["springdoc-openapi<br/>pom dependency"]:::changed
    OA["OpenApiConfiguration<br/>title PL API, version v1"]:::changed --> SD
    Y1["application.yaml<br/>springdoc switches false"]:::changed --> SD
    Y2["application-in-memory.yaml<br/>springdoc switches true"]:::changed --> SD
    SD -- "in-memory profile only" --> J["/v3/api-docs (JSON)"]:::changed
    SD -- "in-memory profile only" --> U["/swagger-ui.html (UI)"]:::changed
    R["pl/README.md<br/>link and run instructions"]:::changed -.-> U
    classDef changed fill:#176B54,stroke:#104D3C,color:#fff
    classDef existing fill:#2C3E50,stroke:#1A252F,color:#fff
```

Planning decisions:

- **Tests first.** The new tests call URLs through MockMvc and need no new class, so they compile before the code exists. Step 1 writes them; they are red for the expected reason, and Steps 2 and 3 turn them green.
- **The "disabled by default" test** runs the Spring context without the `in-memory` profile and points the datasource at H2 through test properties, so the real `application.yaml` flags decide the result.
- **README is a ticket deliverable**, so it is a step here (and checkable in Test); the PL LLD and Conventions updates go to the Document stage.
- **README command** uses the environment variable as the ticket asks, plus `-Pin-memory` so the H2 jar is on the classpath; the exact command is verified by running it in Step 3.
- **No architecture audit:** documentation tooling inside one module, served only under a local profile; no new contract or boundary.

## Acceptance Criteria

- [ ] `AC-1` — `pl/pom.xml` declares `org.springdoc:springdoc-openapi-starter-webmvc-ui` with the version in a `springdoc.version` property (2.8.17); `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify` ends BUILD SUCCESS with no failing test.
- [ ] `AC-2` — With `SPRING_PROFILES_ACTIVE=in-memory` and `-Pin-memory`, `GET /v3/api-docs` answers 200 with OpenAPI JSON whose `info.title` is "PL API", `info.version` is "v1", and whose `paths` include `/api/pl/v1/position`, `/api/pl/v1/position/{uuid}` and `/api/dummy`.
- [ ] `AC-3` — In the same run, `GET /swagger-ui.html` redirects to `/swagger-ui/index.html`, which answers 200 with HTML.
- [ ] `AC-4` — Without the `in-memory` profile, `application.yaml` leaves both springdoc switches `false`: a test shows `/v3/api-docs` and `/swagger-ui/index.html` answer 404.
- [ ] `AC-5` — `application-in-memory.yaml` sets both switches `true` and keeps the H2 datasource; `git diff main -- pl/src/main/resources/application.yaml` shows only the two added `springdoc` lines.
- [ ] `AC-6` — No endpoint carries a hand-written OpenAPI annotation: `git diff main -- pl/src/main/java/com/accounting/pl/api/controller` is empty, and `grep -rln "io.swagger" pl/src/main` lists only `OpenApiConfiguration`.
- [ ] `AC-7` — `pl/README.md` links `http://localhost:8080/swagger-ui.html` and `/v3/api-docs`, shows `SPRING_PROFILES_ACTIVE=in-memory` and says `-Pin-memory` is needed too; the command written in the README, run as written, starts the app and serves the Swagger page.
- [ ] `AC-8` — The 13 existing tests still pass and the two new test classes (enabled, disabled by default) pass.

## Steps

### Step 1 — Tests: Swagger enabled under in-memory, off by default

**Changes:**

- `pl/src/test/java/com/accounting/pl/api/SwaggerEnabledApiTest.java` — `@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("in-memory")`: `/v3/api-docs` answers 200 with title "PL API", version "v1" and the three paths; `/swagger-ui.html` redirects to `/swagger-ui/index.html`, which answers 200. Covers AC-2, AC-3.
- `pl/src/test/java/com/accounting/pl/api/SwaggerDisabledByDefaultApiTest.java` — `@SpringBootTest @AutoConfigureMockMvc` without the profile, with test `properties` for an H2 datasource (`jdbc:h2:mem:plswagger;MODE=MySQL;DB_CLOSE_DELAY=-1`, driver, `sa`, empty password): `/v3/api-docs` and `/swagger-ui/index.html` answer 404. Covers AC-4.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: the enabled tests fail with 404 (springdoc is not on the classpath yet); the disabled-by-default test passes; the 13 existing tests pass

### Step 2 — Build: springdoc dependency

**Depends on:** Step 1.

**Changes:**

- `pl/pom.xml` — add property `springdoc.version` (2.8.17) and dependency `org.springdoc:springdoc-openapi-starter-webmvc-ui`.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: the app and the enabled tests work (springdoc is on by default), but `SwaggerDisabledByDefaultApiTest` now fails (docs answer 200 without the profile): red for the expected reason; the 13 existing tests and the enabled tests pass

### Step 3 — Config: switches, title and version

**Depends on:** Step 2.

**Changes:**

- `pl/src/main/resources/application.yaml` — add `springdoc.api-docs.enabled: false` and `springdoc.swagger-ui.enabled: false`; nothing else.
- `pl/src/main/resources/application-in-memory.yaml` — add `springdoc` with both switches `true`; datasource stays.
- `pl/src/main/java/com/accounting/pl/configuration/OpenApiConfiguration.java` — `@Configuration` with an `OpenAPI` bean: title "PL API", version `v1`.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`
> Expected: BUILD SUCCESS, all tests pass (13 existing plus the two new classes)
>
> Run (background, local only): `SPRING_PROFILES_ACTIVE=in-memory JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml spring-boot:run -Pin-memory`, then `curl -s localhost:8080/v3/api-docs` and `curl -s -o /dev/null -w "%{http_code} %{redirect_url}" localhost:8080/swagger-ui.html` and `curl -s -o /dev/null -w "%{http_code}" localhost:8080/swagger-ui/index.html`
> Expected: JSON with title "PL API", version "v1" and the three paths; `302` to `/swagger-ui/index.html`; `200`. Stop the process afterwards.

### Step 4 — Docs: README

**Depends on:** Step 3.

**Changes:**

- `pl/README.md` — in "Run locally without MySQL" show `SPRING_PROFILES_ACTIVE=in-memory` with `-Pin-memory` (the command verified in Step 3), add the Swagger UI link `http://localhost:8080/swagger-ui.html` and the JSON `http://localhost:8080/v3/api-docs`, and say they exist only under the `in-memory` profile.

**Verification:**

> Run: `grep -n "swagger-ui.html\|v3/api-docs\|SPRING_PROFILES_ACTIVE\|-Pin-memory" pl/README.md`
> Expected: all four present; the command text is identical to the one run in Step 3
