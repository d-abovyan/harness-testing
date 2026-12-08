---
id: 7914ab7f
type: Registry
title: Terminology
description: Approved project terms and forbidden synonyms
tags: [terminology, glossary]
generated: { by: artisyn-harness/4.2, at: 2026-11-29T11:00:00Z }
updated: { by: process:dev-document, at: 2026-12-08T06:20:00Z }
---

# Terminology

_The approved term for each project concept that has more than one plausible name._

---

## Why

A concept named three different ways across three documents reads as three concepts until a reader checks. This registry fixes one approved term per concept so `docs-writer` and every design artifact use the same word every time.

See `01 Principles.md`'s "One term per concept" rule in Manner — this file is that rule's data.

---

## How this fills up

- **At launch**, if this file has no rows yet, the orchestrator scans existing code identifiers, README/doc nouns, and confirmed Q&A domain language for recurring project-specific terms and seeds an initial set. Skipped if rows already exist — launch never overwrites an established registry.
- **During `/design`**, Solution Step 2 proposes a row for any domain term the solution coins that isn't here yet; `docs-writer` appends it as part of writing `solution/Architecture.md`.
- **Anywhere else**, add a row by hand the moment two documents start using different words for the same thing.

A term stays out of this table if it's standard English, a well-known industry term (HTTP, Lambda, CDK), or used exactly once — the registry is for project-specific concepts at risk of drifting, not a full glossary.

---

## Registry

| Term | Approved form | Forbidden synonyms | Definition | Introduced in |
| ---- | ------------- | ------------------ | ---------- | ------------- |
| Module | module | microservice | One business part of the accounting application, with its own Maven module and package: GL, PL, IV, FA or RP. GL, PL, IV and FA run inside the app; RP runs as a separate service. Each has an HLD container document. "Service" is not a synonym: it names a separately deployed unit (RP, security), never a module as such | launch; updated in HT-20 |
| Service | service | — | A separately deployed unit outside the app: RP and security. Not the Spring `@Service` layer (`api.service` classes), which keeps its code name | HT-20 |
| App | app | monolith, main module, launcher, platform | The one runnable Spring Boot application in `app/` that boots GL, PL, IV and FA together; the composition root owning the entry point, configuration, master Liquibase changelog and module-boundary tests. Not a business module | HT-20 |
| Tenant | tenant | company account, client | One company using the system; its id is part of every entity ID and comes from the JWT | launch |
| Document | document | voucher, journal entry | A set of debit and credit ledger records with one effective date; total debit equals total credit | launch |
| Counterparty | counterparty | partner, third party | Optional party on one side of a ledger record, managed in its own register | launch |
| Group | group | dimension, tag | Optional revenue or cost center on one side of a ledger record, managed in its own register | launch |
| Debit / Credit | Dt / Cr | left/right side | The two sides of a double-entry ledger record | launch |
| Utilities library | utilities library | shared module, common module, commons, shared code | One of the build-time Maven libraries under `utilities/` (`rest-helper`, `exceptions`, `utils`) that modules import as a pom dependency. The only allowed code share between modules; not a module or container | docs/System Architecture (LLD)/utilities/00. Overview.md |
