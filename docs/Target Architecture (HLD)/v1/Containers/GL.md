---
id: 984c3d09
type: Container
title: GL - General Ledger
description: Container for double-entry accounting records, chart of accounts, registers and ledger reports
tags: [hld, container, gl, ledger]
generated: { by: artisyn-harness/4.2, at: 2026-11-29T11:00:00Z }
updated: { by: process:dev-document, at: 2026-12-08T06:20:00Z }
---

# GL - General Ledger

## Overview

GL records a company's accounting transactions as double entries and reports its balances. It serves the accounting team (up to 5 users per company) and is sized for up to 1,000 transactions a day. GL is a module of the one Spring Boot 3 application (Java 17), the app, and is not deployed on its own: its code lives in its own Maven module and package, and the app runs it together with PL, IV and FA (see [System Overview](../System%20Overview.md)).

## Structure

```mermaid
flowchart LR
    U["Accounting user"]:::context
    subgraph APP["app"]
        GL["GL module<br/>ledger, registers, reports"]:::required
    end
    DB[("MySQL 8")]:::store
    RD[("Redis")]:::store
    U -->|"JWT"| GL
    GL -->|"Hibernate ORM"| DB
    GL <-->|"instance sync"| RD
    classDef context fill:#e2e8f0,stroke:#475569,color:#0f172a
    classDef required fill:#dbeafe,stroke:#1d4ed8,color:#172554
    classDef store fill:#fef3c7,stroke:#b45309,color:#451a03
```

- **Chart of accounts:** each tenant starts with a standard chart. An account has a name and a 4-level, 4-digit code. The tenant can update it, including adding nested levels. Ledger records are made only on the lowest level.
- **Registers:** the user manages counterparty and group registers. A group is a revenue or cost center.
- **Currencies:** one pre-populated list of currency codes, identical for all tenants and not updatable. Amounts carry two decimal places.

## Primary flows

A document is a set of ledger records with an effective date.

1. The user creates a document of debit (Dt) and credit (Cr) records. One Dt record may have several Cr records.
2. Each side may carry an optional counterparty and group.
3. GL accepts the document only if total Dt equals total Cr.
4. The user can edit or delete the document while its period is not audited.

Example: purchasing inventory with later payment under VAT, price 100.00: Dt Inventory 80.00 and Dt VAT Refundable 20.00 against Cr Payable 100.00.

## Boundary contracts

- **Input:** documents, register changes and account changes, authorized by the JWT's read and write masks for GL object types.
- **Output:** balance sheet state at any moment, turnover for any selected period, and T-account views. Reports can be filtered by any account level.
- **Persistence:** schema, keys and indexes are in the Liquibase changelog `db/changelog/gl.sql` in GL's main resources, included from the app's master changelog.

## Constraints

- Entity IDs are pre-generated: 1 digit server number (1 to 9; currently 1), 5 digits tenant id from the JWT `SecurityContext` (currently 10000), 5 digits epoch day, then a random part, so the value fits `BIGINT` / `Long`.
- Dates: `ZonedDateTime` at UTC+4 for fields recording when a record was added, updated or approved; `LocalDate` for fields giving the calendar day an object belongs to (for example a vacation start date or an invoice date). See the Time rule in [System Overview](../System%20Overview.md).
- GL shares no code with other modules and uses no code from them or from the app. The one exception is the [utilities libraries](../System%20Overview.md#shared-libraries). The [module boundaries](../System%20Overview.md#module-boundaries) are enforced by ArchUnit.
