---
id: d7913c9f
type: Container
title: PL - Payroll
description: Container for employee registers, absences, timesheets, salary calculation and payslip delivery
tags: [hld, container, pl, payroll]
generated: { by: artisyn-harness/4.2, at: 2026-11-29T11:00:00Z }
updated: { by: process:dev-document, at: 2026-12-08T06:20:00Z }
---

# PL - Payroll

## Overview

PL manages a company's workforce records and calculates monthly salaries. It serves the accounting team and is sized for up to 1,000 employees. PL is a module of the one Spring Boot 3 application (Java 17), the app, and is not deployed on its own: its code is a library jar that the app runs together with GL, IV and FA (see [System Overview](../System%20Overview.md)).

## Structure

```mermaid
flowchart LR
    U["Accounting user"]:::context
    EM["Employee"]:::context
    subgraph APP["app"]
        PL["PL module<br/>registers, timesheets, salary"]:::required
    end
    DB[("MySQL 8")]:::store
    RD[("Redis")]:::store
    U -->|"JWT"| PL
    PL -->|"Hibernate ORM"| DB
    PL <-->|"instance sync"| RD
    PL -->|"payslip: email, or SMS at extra charge"| EM
    classDef context fill:#e2e8f0,stroke:#475569,color:#0f172a
    classDef required fill:#dbeafe,stroke:#1d4ed8,color:#172554
    classDef store fill:#fef3c7,stroke:#b45309,color:#451a03
```

- **Registers:** departments, positions, contracts and employees.
- **Absences:** recorded per employee as vacation, sick leave or unpaid leave.

## Primary flows

```mermaid
flowchart LR
    A["Registers and contracts"]:::required --> T["Monthly timesheet per department"]:::required
    B["Current month calendar"]:::context --> T
    C["Recorded absences"]:::context --> T
    T --> S["Salary calculation"]:::required --> P["Payslip to employee"]:::required
    classDef context fill:#e2e8f0,stroke:#475569,color:#0f172a
    classDef required fill:#dbeafe,stroke:#1d4ed8,color:#172554
```

1. PL generates a timesheet per department per month, prefilled from the current month's calendar, each employee's daily work time per contract and the recorded absences.
2. The user fills in the timesheet.
3. PL calculates the current month's salary from contracts and filled timesheets.
4. PL sends each employee a payslip by email, or by SMS at an additional charge.

## Boundary contracts

- **Input:** register changes, absences and timesheet entries, authorized by the JWT's read and write masks for PL object types.
- **Output:** timesheets, salary results and payslips to employees.
- **Persistence:** schema, keys and indexes are in the Liquibase changelog `db/changelog/pl.sql` in PL's main resources, included from the app's master changelog.

## Constraints

- Entity ID format, UTC+4 dates and JWT authorization follow the cross-cutting decisions in [System Overview](../System%20Overview.md).
- PL shares no code with other modules and uses no code from them or from the app. The one exception is the [utilities libraries](../System%20Overview.md#shared-libraries). The [module boundaries](../System%20Overview.md#module-boundaries) are enforced by ArchUnit.
