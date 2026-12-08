---
id: 77376e1f
type: SystemOverview
title: System Overview
description: Container view of the accounting application - GL, PL, IV and FA as modules of one Spring Boot app, RP and security as separate services, plus shared MySQL and Redis
tags: [hld, overview, containers, accounting, modules, app]
generated: { by: artisyn-harness/4.2, at: 2026-11-29T11:00:00Z }
updated: { by: process:dev-document, at: 2026-12-08T06:20:00Z }
---

# System Overview

The system is an accounting application for small non-retail companies, used by an accounting team of up to 5 system users. GL, PL, IV and FA run together as one Spring Boot application, the app, with each module's code kept apart in its own Maven module and package. RP (reporting) and security are separate services. Source: Confluence HD "Architecture decisions → Additions/updated #1". PL is the only module built so far ([LLD](../../System%20Architecture%20%28LLD%29/README.md)).

## Containers

```mermaid
flowchart LR
    U["Accounting team<br/>up to 5 users"]:::context
    E["Employees<br/>payslip recipients"]:::context
    subgraph SYS["Accounting application"]
        SEC["Security service<br/>separate service"]:::required
        subgraph APP["app - one Spring Boot 3 application, Java 17"]
            GL["GL - General Ledger"]:::required
            PL["PL - Payroll"]:::required
            IV["IV - Inventory"]:::required
            FA["FA - Fixed Assets"]:::required
        end
        RP["RP - Reporting<br/>separate service<br/>Spring Boot 3, Java 17"]:::required
        DB[("MySQL 8<br/>Liquibase-managed schema")]:::store
        RD[("Redis<br/>sync between running instances")]:::store
    end
    U -->|"sign in"| SEC
    SEC -->|"JWT, 1-day TTL"| U
    U -->|"JWT"| APP
    U -->|"JWT"| RP
    PL -->|"payslip by email, or SMS at extra charge"| E
    APP --> DB
    RP --> DB
    APP <--> RD
    RP <--> RD
    classDef context fill:#e2e8f0,stroke:#475569,color:#0f172a
    classDef required fill:#dbeafe,stroke:#1d4ed8,color:#172554
    classDef store fill:#fef3c7,stroke:#b45309,color:#451a03
    style APP fill:#eff6ff,stroke:#1d4ed8
```

## Responsibilities

| Container                                                  | Responsibility                                                                    |
| ---------------------------------------------------------- | --------------------------------------------------------------------------------- |
| app                                                        | The one runnable application for GL, PL, IV and FA: runtime wiring, configuration, the master Liquibase changelog and API docs. Built detail in the [app LLD](../../System%20Architecture%20%28LLD%29/app/00.%20Overview.md) |
| [GL](Containers/GL.md)                                     | Module of the app: double-entry ledger, chart of accounts, registers, balance sheet and turnover |
| [PL](Containers/PL.md)                                     | Module of the app: employee registers, absences, timesheets, salary calculation, payslip delivery |
| [IV](Containers/IV.md), [FA](Containers/FA.md)             | Modules of the app: Inventory and Fixed Assets                                     |
| [RP](Containers/RP.md)                                     | Reporting, a separate service with its own deployment                              |
| Security service                                           | Separate service that issues the JWT the app and RP authorize against              |
| MySQL 8                                                    | Persistence through Hibernate ORM; chosen for its clustered indexes               |
| Redis                                                      | Synchronization between running application instances                             |

## Shared libraries

GL, PL, IV and FA share one build and one runtime, but no code. The root `pom.xml` is parent and aggregator for the utilities libraries, the business modules and the app; the app is the only runnable jar. The utilities libraries under `utilities/` are the one code share: a module imports them as pom dependencies, and they have no deployment and no container of their own. A module never uses code from another module, and never uses app code.

```mermaid
flowchart LR
    ROOT["root pom.xml<br/>parent + aggregator"]:::context
    subgraph APPJ["app - runnable jar"]
        MAIN["AccountingApplication"]:::context
    end
    subgraph MODS["Business modules - library jars"]
        GL["GL"]:::context
        PL["PL"]:::context
        IV["IV"]:::context
        FA["FA"]:::context
    end
    subgraph UT["utilities/ - library jars"]
        RH["rest-helper"]:::required
        EX["exceptions"]:::required
        UU["utils"]:::required
    end
    RP["RP - separate service"]:::context
    ROOT -. "modules" .-> APPJ & MODS & UT
    APPJ -->|"pom dependency"| MODS
    MODS -->|"pom dependency"| UT
    RP -.->|"pom dependency"| UT
    classDef context fill:#e2e8f0,stroke:#475569,color:#0f172a
    classDef required fill:#dbeafe,stroke:#1d4ed8,color:#172554
```

The DTOs in `rest-helper` are the contract between modules. Calls that cross a service boundary, between the app and RP, are REST calls over these DTOs. Design detail is in the [LLD utilities overview](../../System%20Architecture%20%28LLD%29/utilities/00.%20Overview.md).

## Module boundaries

ArchUnit enforces every boundary below and fails the build; the Maven graph also blocks what its column notes.

| Rule | Maven | ArchUnit |
| ---- | ----- | -------- |
| A business module (`com.accounting.{pl,gl,fa,iv}..`) never depends on another business module | by declaration only: Maven would accept a new dependency | yes |
| A business module never depends on the app (`com.accounting.app..` or `AccountingApplication`) | yes | yes |
| A utilities library never depends on a business module | `rest-helper` only, as a dependency on `pl` would be a cycle; `exceptions` and `utils` by declaration only | yes |
| RP (`com.accounting.rp..`) and security (`com.accounting.security..`) are never on the app classpath | — | yes |
| Every class lives in a known root: a business module, a utilities library, `com.accounting.app..`, or is exactly `AccountingApplication` | — | yes |
| `@Entity`, `@Embeddable` and `@MappedSuperclass` classes live in `com.accounting.{pl,gl,fa,iv}.entity..` | — | yes |

No in-process integration path exists between GL, PL, IV and FA. ArchUnit sees compile-time references only, so coupling through Spring dependency injection (a `rest-helper` interface implemented in one module and injected into another) is not checked.

## Cross-cutting decisions

- **Deployment:** Docker and Docker Compose, with a later migration to Kubernetes in mind. The deployables are the app, RP and the security service. One rented server for now, chosen to keep cost low at low usage.
- **Identity:** every entity ID is pre-generated by custom logic carrying server number, tenant id and epoch day (see [GL](Containers/GL.md)).
- **Security:** the security service issues a JWT with a 1-day TTL. It carries read and write authorization per object as 64-bit `Long` masks, one bit per object type of a module. The tenant id is taken from the JWT `SecurityContext`.
- **Schema:** Liquibase owns the schema. Each module keeps its changelog at `db/changelog/<module>.sql` in its main resources. The app's master changelog includes the changelogs of GL, PL, IV and FA; RP runs its own.
- **Time:** `ZonedDateTime` at UTC+4 for fields that record when a record was added or updated (created at, updated at, approved at), in code and in DB tables. `LocalDate` for fields that say which calendar day an object belongs to (vacation start or end date, invoice date).
- **Money:** a `Long` whose last two digits are cents; the cents are applied at calculation and in the UI.
- **Caching:** EhCache is the application-level entity cache.
- **Tenancy:** the model is multi-tenant; one tenant (id 10000) exists for now.
