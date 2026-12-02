---
type: Dev Intent
title: HT-18 Implement API pl/v1/address and city CRUD - Intent
description: What HT-18 asks for after the developer dropped the city endpoint - an Address CRUD API in the PL module that carries name and country code and a company id - and what is still open
tags: [pl, address, crud, intent]
generated: { by: process:dev-context, at: 2026-12-02T14:20:00Z }
updated: { by: process:dev-context, at: 2026-12-02T14:20:00Z }
---

# HT-18: Implement API pl/v1/address and city CRUD - Intent

**Ticket:** HT-18 (Task, To Do, Medium, unassigned, no estimate, no Epic, no links). **Date:** 2026-12-02.
**Sources:** [Jira HT-18](https://davitabovyan.atlassian.net/browse/HT-18) (no acceptance criteria, no Confluence links); the archived intents and reports of [HT-7](../../%5BHT-7%5D%20Implement%20API%20pl-v1-position%20CRUD/impl/0-intent.md), [HT-8](../../%5BHT-8%5D%20Implement%20API%20pl-v1-department%20CRUD/impl/0-intent.md), [HT-16](../../%5BHT-16%5D%20Implement%20API%20pl-v1-contract%20CRUD/impl/0-intent.md) and [HT-17](../../%5BHT-17%5D%20Implement%20API%20pl-v1-employee%20CRUD/impl/0-intent.md), the pattern this ticket repeats; the `Address` and `City` DTOs in `utilities/rest-helper`; `pl/src/main/resources/schema.sql`; the Conventions guide. No approved design exists. The developer changed the design after the first intent (2026-12-02, see below).

The ticket text, as first written: `CityEntity` and `AddressEntity` ("no base") for two tables, repositories, services and controllers at `pl/v1/address/city` and `pl/v1/address`, no custom error handling. The two tables were `city(id AUTO_INCREMENT, name VARCHAR(100) NOT NULL, country_code CHAR(3) NOT NULL)` and `address(id AUTO_INCREMENT, city BIGINT UNSIGNED NOT NULL, postal_code VARCHAR(6), address_details VARCHAR(255) NOT NULL)`.

## Design change from the developer (2026-12-02)

"Ignore the city endpoint together with its service/repository and entity, moved name country code fields to address entity and add company_id to address entity, do this changes on sql schema too, address pagination same like other existing endpoints."

So the ticket now covers one register, Address: `AddressEntity`, `AddressRepository`, `AddressService`, `AddressController` at `/api/pl/v1/address`. There is no `city` table and no city API. `name` and `country_code` (from the old city table) become columns of `address`, and `address` gets a `company_id`. The ticket's SQL is to be changed accordingly (this is `schema.sql`, the changeset for the new table). The list endpoint works like the existing ones.

The rest-helper `Address` DTO is `Address(uuid, city, postalCode, addressDetails)`.

## Problem

Employees (HT-17) carry `registration_address` and `current_address` ids, but PL has no address register to point at, and no way to create one.

## What better looks like

PL stores addresses in an `address` table and exposes CRUD for them at `/api/pl/v1/address`, carried as the rest-helper `Address` DTO, built the same way as the other four APIs.

## Who and what is affected

The PL container (`pl/`) and, through the API, the accounting team. Other modules are not touched. The rest-helper DTO may need to change (see open question 1).

## Out of scope

Stated: the city endpoint, service, repository and entity; custom error handling. Not stated: linking employees to addresses (a foreign key or a check that the address exists), country lookups, postal-code validation.

## Constraints

- Everything decided for HT-7, HT-8, HT-16 and HT-17 carries over unless the developer says otherwise: lowercase packages, Lombok, constructor injection with `@Autowired`, JPA annotations only, `application.yaml` only, MapStruct with the shared `@MapperConfig`, DTO `uuid` is the hex of the `Long` id, tests on the `in-memory` profile, Swagger generated with no hand-written annotations, a copy of the existing service pattern.
- `company_id` comes from `PlConstants.COMPANY_ID` until JWT (HT-10); reads and writes are scoped to it, as in the other registers.
- Constraint names are schema-wide on H2 (the lesson from HT-8).

## Decisions from the developer (2026-12-02)

1. **DTO.** Update the rest-helper `Address` DTO and drop the `City` DTO. I read this as: `Address` gains `name` and `countryCode` (the old city fields) and loses `city`, because the `city` column pointed at the table that is gone. `address.name` is then the city name. The `city` field is the one thing the developer did not name; flagged for confirmation in the sign-off.
2. **Base columns.** "Keep as it is for now": the ticket's shape stays. No `BaseEntity`, no `seq_num`, no `record_state`, no audit columns; `company_id` is the only addition; the id is database `AUTO_INCREMENT`; delete is a hard delete (row removed, 204, 404 if missing).
3. **Paging.** Address lists all rows of the company, unpaged, like the other registers. A follow-up ticket adds paging to all registers ([HT-19](https://davitabovyan.atlassian.net/browse/HT-19), created through `@scrum-master`).
4. **Path.** `/api/pl/v1/address`.
5. **Tracker.** HT-18's title and description stay as they are.

## Open questions

None left. Decision 1 confirmed by the developer with "go": drop `city`, add `name` and `countryCode` to the DTO.
