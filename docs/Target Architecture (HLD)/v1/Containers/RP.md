---
id: 3eae3eee
type: Container
title: RP - Reporting
description: Container for the Reporting module, a separate service outside the app
tags: [hld, container, rp]
generated: { by: artisyn-harness/4.2, at: 2026-11-29T11:00:00Z }
updated: { by: process:dev-document, at: 2026-12-08T05:47:32Z }
---

# RP - Reporting

## Overview

RP is the Reporting module of the accounting application and serves the accounting team of up to 5 users per company. RP is a separate service with its own deployment: it is not part of the app that runs GL, PL, IV and FA, and its code (`com.accounting.rp`) is never on the app classpath.

## Structure

RP runs as a Spring Boot 3 application on Java 17. It persists through Hibernate ORM in MySQL 8, uses EhCache for entities and synchronizes running instances through Redis. See [System Overview](../System%20Overview.md) for the container view.

## Boundary contracts

Access is authorized by a JWT whose read and write masks carry one bit per RP object type. Its schema is versioned with Liquibase in `db/changelog/rp.sql` in RP's main resources.

## Constraints

- Entity ID format, UTC+4 dates and JWT authorization follow the cross-cutting decisions in [System Overview](../System%20Overview.md).
- RP shares no code with other modules and uses no code from them. The one exception is the [utilities libraries](../System%20Overview.md#shared-libraries).
