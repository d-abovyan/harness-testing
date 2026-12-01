---
type: Dev Intent
title: HT-14 Add in-memory profile to PL - Intent
description: What HT-14 asks for - a Spring profile that runs PL locally on an in-memory database - and what is still open
tags: [pl, profile, in-memory, intent]
generated: { by: process:dev-context, at: 2026-12-01T06:28:41Z }
updated: { by: process:dev-context, at: 2026-12-01T06:28:41Z }
---

# HT-14: Add in-memory profile to PL - Intent

**Ticket:** HT-14 (Task, To Do, Medium, no assignee, no estimate, no Epic, no links). **Date:** 2026-12-01.
**Sources:** Jira HT-14, which has a summary only ("For PL application add profile in-memory to run application locally with in-memory db"): no description, no acceptance criteria, no Confluence links; HLD [PL container](../../../../Target%20Architecture%20%28HLD%29/v1/Containers/PL.md); LLD [PL Overview](../../../../System%20Architecture%20%28LLD%29/PL/00.%20Overview.md); the current `pl/` configuration and README. No approved design exists. The developer gave no words beyond the ticket.

## Problem

PL starts only against a MySQL 8 database named in `PL_DB_URL` (default `jdbc:mysql://localhost:3306/pl`). To run the application locally a developer needs a reachable MySQL instance. An in-memory database (H2) exists only for tests, as a test-scope dependency with its own test `application.yaml`; the running application cannot use it.

## What better looks like

A Spring profile named `in-memory` that, when activated, starts PL locally on an in-memory database, with no MySQL instance needed, and applies the same Liquibase schema as the real database. Without the profile nothing changes.

## Who and what is affected

Developers running PL on their machine. HLD container: PL only. The default, MySQL-backed startup is the thing that must stay unchanged.

## Out of scope

Nothing stated. Not implied by the ticket: other modules, Docker Compose, production or environment profiles.

## Constraints

- Java 17, Spring Boot 3.5.16, Maven; no secrets or environment-specific values hardcoded in tracked files.
- Persistence code stays JPA-only; the database must stay replaceable (HT-7 developer rule).
- `schema.sql` is the Liquibase changelog and uses MySQL types (`UNSIGNED`, `ENUM`) in the position table once HT-7 is merged; it runs on H2 in MySQL mode (HT-7 test evidence).
- Local `main` is still at the commit before the HT-7 merge; the ticket assumes the merged module (Position API is the thing to exercise locally). The developer should `git pull` before the branch is made.

## Decisions from the developer (2026-12-01)

1. **Profile name:** the Spring profile is `in-memory`, activated with `SPRING_PROFILES_ACTIVE=in-memory` or `-Dspring-boot.run.profiles=in-memory`.
2. **H2 on the runtime classpath:** only through a Maven profile, so the default build and jar do not carry H2 at run time.
3. **Where the settings live:** a new `application-in-memory.yaml` in main resources.
4. **Data and console:** no H2 web console and no seed data.
5. **Acceptance:** `/api/dummy` does not need to be checked.

## Open questions

- **Test configuration.** I read "3 yes" as yes to the new `application-in-memory.yaml` and yes to the tests reusing it (the test `application.yaml` would then only activate the profile or be removed). Say if the test configuration should stay as it is.
- **Maven profile.** I assume it is also named `in-memory`, is not active by default, and only adds the H2 dependency at `runtime` scope (the Spring profile is still activated separately). Say if it should also switch the Spring profile on.
- **Acceptance criteria** are not stated beyond your answer 5; the plan will derive them: with both profiles the app starts without MySQL and the Liquibase changesets apply (the Position endpoints answer, once HT-7 is on the branch); without them the default configuration is unchanged; the README says how to run it; `mvn verify` stays green.
