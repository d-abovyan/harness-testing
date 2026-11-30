---
type: Implementation Plan
title: HT-4 Create rest-helper utility module - Plan
description: How HT-4 builds the utilities folder with rest-helper, exceptions and utils modules and the payroll v1 DTO records
tags: [dev, ht-4, plan, rest-helper, utilities]
generated: { by: process:dev-plan, at: 2026-11-30T13:00:00Z }
updated: { by: process:dev-plan, at: 2026-11-30T13:00:00Z }
---

# HT-4: Create rest-helper utility module — Plan

| Field   | Value                                                  |
| ------- | ------------------------------------------------------ |
| Ticket  | HT-4                                                   |
| Intent  | [0-intent.md](0-intent.md)                             |
| Branch  | `feat/HT-4-create-rest-helper-utility-module`          |
| Created | 2026-11-30                                             |

## Solution

Create `utilities/` at the repo root with three standalone Maven projects, each with its own `pom.xml` and version (`com.accounting:<artifactId>:0.0.1-SNAPSHOT`, no parent aggregator): `rest-helper`, `exceptions`, `utils`. All three use `spring-boot-starter-parent` 3.5.16 as the pom parent, as `pl/` does, for Java 17 and dependency management, with plain `jar` packaging and no Spring dependencies yet. `exceptions` and `utils` are pom-only. `rest-helper` holds `com.accounting.resthelper.{application}.v1.{base,enums,dto,rest}` for all five applications; non-payroll applications and the `base` and `rest` packages carry only a `package-info.java` so Git keeps them. Payroll gets four enums and fourteen records. The module is a build-time library; it adds no container to the HLD, and PL and the other modules are not touched. The one HLD change it needs, an amendment allowing `utilities` as the single exception to "modules share no code", is made by the Document stage (RF-001).

```mermaid
flowchart LR
    subgraph UT["utilities/ (new, standalone poms)"]
        RH["rest-helper<br/>payroll/v1 enums + DTO records<br/>other apps: empty packages"]:::changed
        EX["exceptions<br/>empty skeleton"]:::changed
        UU["utils<br/>empty skeleton"]:::changed
    end
    PL["pl/ (unchanged)"]:::existing
    GL["gl, iv, fa, rp (not built yet)"]:::existing
    PL -. "future pom dependency" .-> RH
    GL -. "future pom dependency" .-> RH
    classDef changed fill:#176B54,stroke:#104D3C,color:#fff
    classDef existing fill:#2C3E50,stroke:#1A252F,color:#fff
```

Planning decisions:

- Package name `enums` instead of `enum` (reserved Java keyword); developer-confirmed in the intent.
- `uuid` is the hex string of the entity's database `Long` id, a pseudo UUID (RF-003). The `dto` package Javadoc says so; records carry no conversion logic.
- A record never holds another DTO. A reference to another DTO is that DTO's `uuid` as a `String`, under the same field name (`Department.head` holds the Employee's uuid); a set of references is `Set<String>`. This removes the Department/Employee/Contract cycle and keeps nested personal data out of payloads (RF-006). Enum-typed fields stay enums.
- Boolean components carry no `is` prefix (`documented`, `closed`), so accessors and JSON names stay plain (RF-009). `documented` is the only one affected.
- Records cannot extend, so `Vacation`, `SickLeave` and `UnpaidLeave` repeat the `Absence` fields, and every record that extended `NamedDto` repeats `seqNum`, `name`, `description`. Every record starts with `String uuid`.
- Money fields use `Long` (last two digits are cents): `Contract.salary` and all `Payslip` amounts. Hours, days, counts and `Timesheet.dayN` stay `Integer`.
- `Period.code` is a plain field; deriving "year+month" is left to the caller, since a record with no logic follows the Conventions.
- No tests in this ticket (developer: "test will be added later"), so verification is compile, `javap` of the compiled records, and the jar contents.
- How consumers resolve `rest-helper` (local `.m2`, a registry or build order) is not decided and is out of scope; the plan stops at `verify` (RF-005).
- Dates are `ZonedDateTime` as in Conventions; the UTC+4 serialisation zone is left to the later `base` implementation (RF-007).
- Build command for the new projects mirrors `pl/`: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f utilities/<module>/pom.xml clean verify`. It is documented in the Document stage once proven here.

## Acceptance Criteria

- [ ] `AC-1` — `utilities/` contains exactly three projects, `rest-helper`, `exceptions`, `utils`, each with its own `pom.xml` (artifactId equal to the folder name, group `com.accounting`, version `0.0.1-SNAPSHOT`) and no parent or aggregator pom.
- [ ] `AC-2` — `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f utilities/<module>/pom.xml clean verify` ends `BUILD SUCCESS` for each of the three modules.
- [ ] `AC-3` — `exceptions` and `utils` contain only a `pom.xml` (and the build output folder, which Git ignores); their jars hold no classes.
- [ ] `AC-4` — `rest-helper`'s compiled jar has the packages `com.accounting.resthelper.{payroll,generalLedger,inventory,fixedAssets,report}.v1.{base,enums,dto,rest}`, all 20.
- [ ] `AC-5` — No `enum` package exists anywhere; `base` and `rest` contain only `package-info`.
- [ ] `AC-6` — `payroll.v1.enums` holds `State`, `VacationType`, `SickLeaveType`, `PaymentMethod` with exactly the ticket's constants.
- [ ] `AC-7` — `payroll.v1.dto` holds exactly 14 types, all Java records: Department, Position, Contract, City, Address, Payment, Employee, Absence, Vacation, SickLeave, UnpaidLeave, Period, Timesheet, Payslip. No `BaseDto`, `NamedDto` or other class, and no record implements or extends anything.
- [ ] `AC-8` — Every record has `String uuid` as its first component.
- [ ] `AC-9` — Department, Position, Contract, Absence, Vacation, SickLeave, UnpaidLeave have `seqNum`, `name`, `description` right after `uuid`.
- [ ] `AC-10` — Vacation, SickLeave and UnpaidLeave also have `Absence`'s `startAt`, `endAt`, `workingDays`.
- [ ] `AC-11` — Component names and types match the ticket with the typos fixed (`Position`, `positions`, `revenueCenter`, `SickLeave continueFor`); the unnamed Vacation component is `type`; the Boolean in SickLeave is `documented`, and no component name starts with `is`.
- [ ] `AC-12` — `Contract.salary` and `Payslip`'s eight amount components (`grossWage`, `bonus`, `vacation`, `otherPayment`, `incomeTax`, `socialPay`, `otherStateDeductions`, `otherDeductions`) are `Long`; `Payslip.workedHours` and `totalHours` are `Integer`.
- [ ] `AC-13` — No record has a component of another record type. References are `String` uuids under the original field name (`Department.head`, `Contract.department`, `Address.city`, `Employee.payment`/`registrationAddress`/`currentAddress`/`contract`, `Vacation.approvedBy`, `UnpaidLeave.approvedBy`, `SickLeave.continueFor`, `Timesheet.department`/`period`/`approvedBy`, `Payslip.period`/`employee`); `Contract.positions` is `Set<String>`.
- [ ] `AC-14` — No file outside `utilities/` and the story folder is changed (`git status` after Implement shows nothing in `pl/` or elsewhere).
- [ ] `AC-15` — The three module poms have no dependencies beyond what `spring-boot-starter-parent` brings (empty `<dependencies>`).

## Dependencies

- HT-1 is merged, so `pl/` is the reference for pom form (`spring-boot-starter-parent` 3.5.16, `com.accounting`).
- Maven 3.9 and JDK 17 are installed locally.

## Steps

### Step 1 — Tests: skipped

Skipped because the developer deferred tests to a later ticket ("test will be added later", intent). No other test setup applies to a new project. Each step below is verified by a build and by inspecting the compiled output instead.

### Step 2 — exceptions: empty skeleton module

**Changes:**

- `utilities/exceptions/pom.xml` — `com.accounting:exceptions:0.0.1-SNAPSHOT`, parent `spring-boot-starter-parent` 3.5.16, `java.version` 17, `jar` packaging, empty `<dependencies>`.
- `utilities/.gitignore` — `target/`, so build output stays out of Git.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f utilities/exceptions/pom.xml clean verify`
> Expected: `BUILD SUCCESS`; `target/exceptions-0.0.1-SNAPSHOT.jar` exists and `unzip -l` lists only `META-INF` entries (no classes)
>
> Run: `git status --short`
> Expected: no `target/` entries

### Step 3 — utils: empty skeleton module

**Changes:**

- `utilities/utils/pom.xml` — same shape as Step 2 with artifactId `utils`.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f utilities/utils/pom.xml clean verify`
> Expected: `BUILD SUCCESS`; jar holds only `META-INF` entries

### Step 4 — rest-helper: module and package skeleton

**Changes:**

- `utilities/rest-helper/pom.xml` — artifactId `rest-helper`, same shape as Step 2.
- `utilities/rest-helper/src/main/java/com/accounting/resthelper/{payroll,generalLedger,inventory,fixedAssets,report}/v1/{base,enums,dto,rest}/package-info.java` — 20 files, one-line Javadoc each stating the package's purpose. `base` and `rest` say that the implementation follows once the payroll controller exists; each `dto` one says that `uuid` is the hex string of the entity's `Long` id and that references to other DTOs are their uuids.

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f utilities/rest-helper/pom.xml clean verify`
> Expected: `BUILD SUCCESS`
>
> Run: `find utilities/rest-helper/src -name package-info.java | wc -l` and `find utilities -type d -name enum`
> Expected: `20`, and no output from the second command

### Step 5 — rest-helper: payroll enums

**Changes:**

- `.../payroll/v1/enums/State.java` (CREATED, APPROVED), `VacationType.java` (REGULAR, DAY_OFF), `SickLeaveType.java` (ILLNESS, MATERNITY_LEAVE), `PaymentMethod.java` (CASH, BANK).

**Verification:**

> Run: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f utilities/rest-helper/pom.xml clean verify`, then `javap -cp utilities/rest-helper/target/classes com.accounting.resthelper.payroll.v1.enums.State` (and the other three)
> Expected: `BUILD SUCCESS`; each enum lists exactly its constants

### Step 6 — rest-helper: payroll leaf records

**Changes:**

- `.../payroll/v1/dto/` — `Position(uuid, seqNum, name, description)`, `City(uuid, name, country)`, `Address(uuid, String city, postalCode, addressDetails)`, `Payment(uuid, PaymentMethod method, accountNumber, bankName)`, `Period(uuid, code, year, month, closed, closedAt)`. Types per the ticket: `Integer` for numbers, `Boolean` for `closed`, `ZonedDateTime` for `closedAt`.

**Verification:**

> Run: `mvn -f utilities/rest-helper/pom.xml clean verify` (with `JAVA_HOME` as above), then `javap -cp utilities/rest-helper/target/classes -p com.accounting.resthelper.payroll.v1.dto.Period` (and the other four)
> Expected: `BUILD SUCCESS`; each is a `final class ... extends java.lang.Record` with the listed components in order

### Step 7 — rest-helper: payroll Employee, Department, Contract

**Changes:**

- `.../payroll/v1/dto/Department.java` — `(uuid, seqNum, name, description, String head, costCenter, revenueCenter, desiredSize)`.
- `.../payroll/v1/dto/Contract.java` — `(uuid, seqNum, name, description, Long salary, Integer weeklyHours, Integer vacationPerYear, String department, Set<String> positions)`.
- `.../payroll/v1/dto/Employee.java` — `(uuid, Integer seqNum, firstName, lastName, middleName, phoneNumber, email, String payment, String registrationAddress, String currentAddress, String contract, LocalDate startDate, LocalDate endDate)`.
- No dependency on other steps: references are `String` uuids.

**Verification:**

> Run: `mvn -f utilities/rest-helper/pom.xml clean verify`, then `javap -cp utilities/rest-helper/target/classes -p` on the three
> Expected: `BUILD SUCCESS`; components match; `Department.head`, `Employee.contract` and `Contract.department` are `String`, and `Contract.positions` is `Set<String>`

### Step 8 — rest-helper: payroll absence records

**Changes:**

- `.../payroll/v1/dto/Absence.java` — `(uuid, seqNum, name, description, LocalDate startAt, LocalDate endAt, Integer workingDays)`.
- `Vacation.java` — Absence fields, then `State state, VacationType type, LocalDate requestedAt, String approvedBy, ZonedDateTime approvedAt`.
- `SickLeave.java` — Absence fields, then `SickLeaveType type, Boolean documented, String continueFor`.
- `UnpaidLeave.java` — Absence fields, then `State state, String approvedBy, ZonedDateTime approvedAt`.
- Depends on Step 5.

**Verification:**

> Run: `mvn -f utilities/rest-helper/pom.xml clean verify`, then `javap -cp utilities/rest-helper/target/classes -p` on the four
> Expected: `BUILD SUCCESS`; components match the list in order

### Step 9 — rest-helper: Timesheet and Payslip

**Changes:**

- `.../payroll/v1/dto/Timesheet.java` — `(uuid, String department, String period, Integer day1 ... Integer day31, State state, String approvedBy, ZonedDateTime approvedAt)`.
- `.../payroll/v1/dto/Payslip.java` — `(uuid, String period, String employee, Long grossWage, Long bonus, Long vacation, Long otherPayment, Long incomeTax, Long socialPay, Long otherStateDeductions, Long otherDeductions, Integer workedHours, Integer totalHours)`.
- Depends on Step 5.

**Verification:**

> Run: `mvn -f utilities/rest-helper/pom.xml clean verify`, then `javap -cp utilities/rest-helper/target/classes -p` on both
> Expected: `BUILD SUCCESS`; `Timesheet` has 31 `Integer dayN` components; `Payslip` money components are `Long`
>
> Run (final sweep): `ls utilities/rest-helper/target/classes/com/accounting/resthelper/payroll/v1/dto | wc -l`, then `unzip -l utilities/rest-helper/target/rest-helper-0.0.1-SNAPSHOT.jar | grep -c 'v1/dto/.*class'`, then `git status --short`
> Expected: 14, then 14, then only files under `utilities/` and the story folder (`AC-14`)

## Addendum 1 — lowercase package names (2026-11-30)

Added after approval, on the developer's instruction at Test sign-off: Java package names are all lowercase in every module, whatever the ticket says. In this plan the application packages `generalLedger` and `fixedAssets` (Solution, AC-4, Step 4) are therefore `generalledger` and `fixedassets`; `payroll`, `inventory` and `report` are unchanged. Class, record and field names keep normal Java casing. The original text above is unchanged.

- [ ] `AC-16` — No directory under `utilities/*/src` and no `package` declaration contains an uppercase letter.
