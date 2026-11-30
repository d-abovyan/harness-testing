---
id: 0e2f3d4c
type: Container
title: FA - Fixed Assets
description: Container for the Fixed Assets module
tags: [hld, container, fa]
generated: { by: artisyn-harness/4.2, at: 2026-11-29T11:00:00Z }
updated: { by: process:dev-document, at: 2026-11-30T11:03:39Z }
---

# FA - Fixed Assets

## Overview

FA is the Fixed Assets module of the accounting application. It has its own codebase and deployment lifecycle, like every module, and serves the accounting team of up to 5 users per company.

## Structure

FA runs as a Spring Boot 3 application on Java 17. It persists through Hibernate ORM in MySQL 8, uses EhCache for entities and synchronizes running instances through Redis. See [System Overview](../System%20Overview.md) for the container view.

## Boundary contracts

Access is authorized by a JWT whose read and write masks carry one bit per FA object type. Its schema is versioned with Liquibase in `schema.sql`.

## Constraints

- Entity ID format, UTC+4 dates and JWT authorization follow the cross-cutting decisions in [System Overview](../System%20Overview.md).
- FA shares no code with other modules and uses no code from them. The one exception is the [utilities libraries](../System%20Overview.md#shared-libraries).
