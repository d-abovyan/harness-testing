---
id: 808445d5
type: Container
title: IV - Inventory
description: Container for the Inventory module
tags: [hld, container, iv]
generated: { by: artisyn-harness/4.2, at: 2026-11-29T11:00:00Z }
updated: { by: process:dev-document, at: 2026-12-08T06:20:00Z }
---

# IV - Inventory

## Overview

IV is the Inventory module of the accounting application and serves the accounting team of up to 5 users per company. It is a module of the one Spring Boot application, the app, and is not deployed on its own: its code lives in its own Maven module and package `com.accounting.iv`.

## Structure

The app runs IV together with GL, PL and FA as a Spring Boot 3 application on Java 17. IV persists through Hibernate ORM in MySQL 8, uses EhCache for entities and synchronizes running instances through Redis. See [System Overview](../System%20Overview.md) for the container view.

## Boundary contracts

Access is authorized by a JWT whose read and write masks carry one bit per IV object type. Its schema is versioned with Liquibase in `db/changelog/iv.sql` in IV's main resources, included from the app's master changelog.

## Constraints

- Entity ID format, UTC+4 dates and JWT authorization follow the cross-cutting decisions in [System Overview](../System%20Overview.md).
- IV shares no code with other modules and uses no code from them or from the app. The one exception is the [utilities libraries](../System%20Overview.md#shared-libraries). The [module boundaries](../System%20Overview.md#module-boundaries) are enforced by ArchUnit.
