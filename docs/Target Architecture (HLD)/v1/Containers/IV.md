---
id: 808445d5
type: Container
title: IV - Inventory
description: Container for the Inventory module
tags: [hld, container, iv]
generated: { by: artisyn-harness/4.2, at: 2026-11-29T11:00:00Z }
updated: { by: process:dev-document, at: 2026-11-30T11:03:39Z }
---

# IV - Inventory

## Overview

IV is the Inventory module of the accounting application. It has its own codebase and deployment lifecycle, like every module, and serves the accounting team of up to 5 users per company.

## Structure

IV runs as a Spring Boot 3 application on Java 17. It persists through Hibernate ORM in MySQL 8, uses EhCache for entities and synchronizes running instances through Redis. See [System Overview](../System%20Overview.md) for the container view.

## Boundary contracts

Access is authorized by a JWT whose read and write masks carry one bit per IV object type. Its schema is versioned with Liquibase in `schema.sql`.

## Constraints

- Entity ID format, UTC+4 dates and JWT authorization follow the cross-cutting decisions in [System Overview](../System%20Overview.md).
- IV shares no code with other modules and uses no code from them. The one exception is the [utilities libraries](../System%20Overview.md#shared-libraries).
