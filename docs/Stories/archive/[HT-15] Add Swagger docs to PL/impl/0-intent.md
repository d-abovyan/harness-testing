---
type: Dev Intent
title: HT-15 Add Swagger docs to PL - Intent
description: What HT-15 asks for - Swagger documentation for the PL API and a README that links to it - and what is still open
tags: [pl, swagger, openapi, intent]
generated: { by: process:dev-context, at: 2026-12-01T07:33:47Z }
updated: { by: process:dev-context, at: 2026-12-01T07:33:47Z }
---

# HT-15: Add Swagger docs to PL - Intent

**Ticket:** HT-15 (Task, To Do, Medium, no assignee, no estimate, no Epic, no links). **Date:** 2026-12-01.
**Sources:** Jira HT-15, two free-text lines (verbatim): "Add swagger to PL api. Update README with link to swagger and mention about env var SPRING_PROFILES_ACTIVE=in-memory to run the application locally with in memory db". No acceptance criteria, no Confluence links. HLD [PL container](../../../../Target%20Architecture%20%28HLD%29/v1/Containers/PL.md); LLD [PL Overview](../../../../System%20Architecture%20%28LLD%29/PL/00.%20Overview.md); the current `pl/README.md` (the in-memory profile from HT-14) and `pl/pom.xml`. No approved design exists. The developer gave no words beyond the ticket.

## Problem

PL has a Position CRUD API (`/api/pl/v1/position`) and a dummy endpoint, but nothing describes them for a client or a new developer: no API documentation page and no machine-readable API description. A developer has to read the controllers to learn the endpoints, bodies and status codes.

## What better looks like

Swagger documentation of the PL API that a developer can open in a browser once the app runs, and a README that links to it and tells a developer how to run PL locally on the in-memory database.

## Who and what is affected

Developers and API consumers of PL. HLD container: PL only. The README (`pl/README.md`) changes.

## Out of scope

Nothing stated. Not implied: other modules, authentication for the docs page (PL has no security yet), publishing the docs anywhere.

## Constraints

- Java 17, Spring Boot 3.5.16 (Spring Boot 3 needs a library built for Jakarta and OpenAPI 3; the old Springfox does not work with it).
- Persistence and other conventions as in the Conventions guide: `application.yaml` only (never `application.properties`), lowercase packages, Lombok and constructor injection style.
- The default MySQL startup and the `in-memory` profile must keep working; the 13 existing tests must stay green.
- No secrets or environment-specific values in tracked files.

## Decisions from the developer (2026-12-01)

1. **Library:** `springdoc-openapi` with Swagger UI (UI page plus the OpenAPI JSON).
2. **Where it is served:** only under the `in-memory` profile for now; not in the default MySQL startup.
3. **How much to describe:** no hand-written annotations on endpoints; the description is generated from the controllers. Endpoints added later are documented the same way.
4. **README:** show `SPRING_PROFILES_ACTIVE=in-memory` as the ticket asks and say the Maven profile `-Pin-memory` is needed too; the exact command is verified by running it.
5. **Links:** `http://localhost:8080/swagger-ui.html` for the UI and `/v3/api-docs` for the JSON.
6. **Dummy endpoint:** `POST /api/dummy` appears in the docs like any other controller.
7. **Acceptance criteria:** the ones proposed in the intent were accepted: the UI page opens and lists the Position endpoints, `/v3/api-docs` returns the OpenAPI JSON, the README has the link and run instructions, existing tests stay green.

## Open questions

- **How "only under in-memory" is done.** I assume the springdoc dependency is a normal dependency, and the two switches (`springdoc.api-docs.enabled` and `springdoc.swagger-ui.enabled`) are set to false in `application.yaml` and to true in `application-in-memory.yaml`. That adds two lines to `application.yaml`; the default startup stays on MySQL with no docs page. The other way is to add the springdoc jars only through the Maven profile `-Pin-memory`, which keeps them out of the default jar but means any API title or version code could not compile without the profile. Say if you prefer the Maven-profile way.
- **Title and version.** Your answer 3 settled annotations only; I assume a small `OpenAPI` bean in code (title "PL API", version `v1`) is wanted, and no other customisation. Say if even that should be skipped.
