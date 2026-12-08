---
type: Dev Intent
title: HT-20 Update codebase to match architecture changes - Intent
description: What HT-20 asks for - restructure the code so GL, PL, FA and IV run as one Spring Boot application with separate modules and enforced boundaries - and what is still open
tags: [architecture, maven, multi-module, intent]
generated: { by: process:dev-context, at: 2026-12-07T18:26:00Z }
updated: { by: process:dev-context, at: 2026-12-07T18:40:00Z }
---

# HT-20: Update codebase to match architecture changes - Intent

**Ticket:** HT-20 (Task, To Do, Medium, unassigned, no estimate, no labels, no Epic, no links, no acceptance criteria). **Date:** 2026-12-07.
**Sources:** [Jira HT-20](https://davitabovyan.atlassian.net/browse/HT-20) ("Update existing codebase to match changes in architecture at … Addition/Update #1"); the Confluence page [Architecture decisions](https://davitabovyan.atlassian.net/wiki/spaces/HD/pages/2997682212/Architecture+decisions), section "Additions/updated #1" (version 6, 2026-12-07); the developer's scope choice in this session (2026-12-07); the approved session plan (`~/.claude/plans/lively-coalescing-dragon-…md`); [HLD v1 System Overview](../../../../Target%20Architecture%20%28HLD%29/v1/System%20Overview.md). No approved design exists.

## What the architecture decision says

"Additions/updated #1" on the Confluence page has five bullets: (1) security and reporting are separate microservices, and "the rest (GL, PL, FA, IN) are all in one - with code separated in different modules"; (2) each module has its own schema in one DB instance, with one DataSource, and Flyway per schema; (3) "enforce the boundaries in code" (details are in a claude.ai chat that can't be read from here); (4) a new id format `tenantKey(4) | epochDay(5) | millisOfDay(8) | random(2)`; (5) caching rules (Hibernate first level, L2 only where required, statistics on).

**Developer's scope for HT-20:** only the multi-module app layout, which is bullets (1) and (3). Bullets (2), (4) and (5) are out of scope.

## Problem

The code is laid out for five independently deployed modules. `pl/` is a standalone Spring Boot application with its own `spring-boot-starter-parent` pom. The utilities libraries are standalone projects, and `rest-helper` has to be `mvn install`ed by hand before `pl/` builds. The architecture now says GL, PL, FA and IV ship as one application whose code is split into modules. The repo has no place for that application and no rule that keeps the modules apart.

## What better looks like

- One runnable Spring Boot application that contains the business modules (today only PL) as separate code modules.
- A single build from the repository root builds and tests everything, with no manual install step.
- The module boundaries are checked by the build, so a module cannot quietly use another module's code.
- PL behaves exactly as it does today: same REST paths, same DTOs, same database changesets, same tests passing.

## Who and what is affected

- Developers and agents who build and run PL. The build and run commands change, and so do the docs, agent definitions and skills that name them.
- HLD containers: PL now, and GL, IV and FA as they arrive. Security and RP stay separate services and are not touched.
- `utilities/*` (their build wiring only).

## Out of scope

- Schema per module, Flyway, and one-DataSource pool sizing (bullet 2).
- The new id format (bullet 4). The last-id+1 rule (HT-11) and Address's AUTO_INCREMENT stay.
- Caching rules (bullet 5). HT-9 stays as is.
- Scaffolding empty GL, FA or IV modules.
- Any change to PL behaviour, REST contract or SQL changesets.

## Constraints

- Liquibase stays the migration tool (CLAUDE.md, Conventions). Databases that already ran `pl:1..pl:6` must not re-run them.
- Java 17, Spring Boot 3.5.16, Maven. No guarded commands are run by the agent.
- Existing conventions hold: JPA-only annotations, constructor injection, MapStruct config, the `in-memory` profile, and docs off by default.

## Open questions

1. **Layout (default taken from the session plan, not yet confirmed):** a root parent/aggregator `pom.xml`, plus a new `app/` module holding the Boot main and config, with `pl/` becoming a plain library jar. Is that right?
2. **Utilities in the reactor (default: yes):** should `utilities/*` become modules of the root build, which removes the manual `mvn install` step?
3. **Boundary enforcement (default: Maven dependencies + an ArchUnit test):** the Confluence bullet points to a chat that can't be read here. Are there rules from it that the plan must include?
4. **HLD conflict:** HLD v1 says the five modules are "deployed separately" and that "a module never uses code from another module". The first part is now wrong for GL, PL, FA and IV. Should HT-20 update HLD v1, or is the HLD change a separate design task?
5. **Tracker readiness:** HT-20 has no labels, acceptance criteria or Epic. Should `@scrum-master` start it anyway, as was done for HT-18?

### Answers from the developer (2026-12-07): "1 yes, 2 yes, 3 yes, 4 update v1, 5 override"

1. Yes. Root parent/aggregator `pom.xml` and an `app/` module with the Boot main; `pl/` becomes a library jar.
2. Yes. `utilities/*` join the root build.
3. Yes. Maven dependencies plus an ArchUnit test.
4. Update HLD v1 in this ticket, so it says GL, PL, FA and IV ship as one application with separate code modules, and security and RP stay separate services.
5. Override the tracker readiness gaps when starting HT-20.
