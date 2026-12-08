---
id: 0e2f3d4c
type: Container
title: FA - Fixed Assets
description: Container for the Fixed Assets module
tags: [hld, container, fa]
generated: { by: artisyn-harness/4.2, at: 2026-11-29T11:00:00Z }
updated: { by: process:dev-document, at: 2026-12-08T06:20:00Z }
---

# FA - Fixed Assets

## Overview

FA is the Fixed Assets module of the accounting application and serves the accounting team of up to 5 users per company. It is a module of the one Spring Boot application, the app, and is not deployed on its own: its code lives in its own Maven module and package `com.accounting.fa`.

## Structure

The app runs FA together with GL, PL and IV as a Spring Boot 3 application on Java 17. FA persists through Hibernate ORM in MySQL 8, uses EhCache for entities and synchronizes running instances through Redis. See [System Overview](../System%20Overview.md) for the container view.

## Boundary contracts

Access is authorized by a JWT whose read and write masks carry one bit per FA object type. Its schema is versioned with Liquibase in `db/changelog/fa.sql` in FA's main resources, included from the app's master changelog.

## Constraints

- Entity ID format, UTC+4 dates and JWT authorization follow the cross-cutting decisions in [System Overview](../System%20Overview.md).
- FA shares no code with other modules and uses no code from them or from the app. The one exception is the [utilities libraries](../System%20Overview.md#shared-libraries). The [module boundaries](../System%20Overview.md#module-boundaries) are enforced by ArchUnit.
