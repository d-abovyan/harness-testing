---
id: 333ff490
type: Dev Intent
title: HT-1 Init Spring Boot app for Payroll module - Intent
description: What HT-1 asks for, for whom, its edges and the open questions, captured before planning
tags: [dev, ht-1, pl, payroll, intent]
generated: { by: process:dev-context, at: 2026-11-29T13:30:00Z }
updated: { by: process:dev-context, at: 2026-11-29T14:30:00Z }
---

# HT-1: Init Spring Boot app for Payroll module

**Ticket:** HT-1 (Story, To Do, assigned to Davit Abovyan, labels implementation, payroll, spring-boot) · **Sub-task:** HT-3 "Initial setup", part of this work · **Date:** 2026-11-29

**Sources:** Jira HT-1 and HT-3 (the detail of what to build is in HT-3) via `@scrum-master`; Confluence HD [Application overview](https://davitabovyan.atlassian.net/wiki/spaces/HD/pages/2997551166/Application+overview), Technical stack, Architecture decisions, Codding conventions; [PL container](../../../../Target%20Architecture%20%28HLD%29/v1/Containers/PL.md); the developer's answers of 2026-11-29. No approved design exists.

## Problem

The Payroll module (PL) has no code. HT-1 asks for an empty Spring Boot 3 application for it, and HT-3 spells out what that means. Nothing can be built on PL until its application exists.

## What better looks like

An empty Spring Boot 3 application for PL exists in `pl/`, with Rest API and Hibernate dependencies. HT-3, in its own words, asks for:

- one dummy controller class calling a dummy service class, which calls a repository class for an entity `Dummy` with one field `id` of type `Long`;
- the three classes in an `api` package, each in its own package: `controller`, `service`, `repository`;
- a `schema.sql` in resources so Liquibase generates the table on the fly;
- a Spring test class that adds a record to the `Dummy` table through an API call, to show everything works. No unit tests.

## Who and what is affected

The developers who will build PL features next, and the PL container (`pl/`, owned by `@pl`). Other modules are not touched; each is its own independent codebase.

## Out of scope

- Security and Redis: "nothing for now".
- Caching beyond the build file: only an EhCache dependency goes into the `pom.xml`, with no cache configuration.
- The `rest-helper` module: separate ticket HT-4, done later.
- Unit tests, and any payroll feature (registers, absences, timesheets, salary, payslips).

## Constraints

- Location: `pl/` at the repo root. The `artifactId` is `pl`. The `groupId` and base package use the reverse-domain form of `accounting.com`: `com.accounting`, so classes live under `com.accounting.pl` (for example `com.accounting.pl.api.controller`).
- Java 17, Spring 6 and Spring Boot 3, Maven, Lombok, YAML configuration (`application.yaml`, not `.properties`), JUnit and Mockito.
- Persistence is Hibernate ORM on MySQL 8 with Liquibase; schemas go into `schema.sql` under the module's main resources.
- The module shares no code with other modules. Conventions: constructor injection through `private final` fields, records for plain DTOs, Lombok `@Getter`/`@Setter` otherwise.
- The Spring test runs against an in-memory database, so it needs no running MySQL.
- The project uses Kanban: no sprint, and estimates are ignored.

## Open questions

None. The developer settled the Maven coordinates and package form and the test database on 2026-11-29.
