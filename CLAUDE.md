# harness

## Why

Accounting application for small non-retail companies: accounting teams of up to 5 users, up to 1,000 employees (payroll) and up to 1,000 transactions a day (general ledger). It has five modules (GL, PL, IV, FA, RP), each its own codebase and deployment unit. This repo is mostly greenfield: only the PL module (`pl/`) is scaffolded (Spring Boot skeleton), the others are not, and the AI-first engineering harness (skills, agents, docs) is installed to build it ticket by ticket.

Product context: Confluence space HD (https://davitabovyan.atlassian.net/wiki/spaces/HD/overview), starting from "Application overview".

## What

### Conventions

Read `docs/Engineering Guide/01 Conventions.md`. Hard stops:

- Never run guarded commands yourself — present them for the developer: `git push`, any deployment, Liquibase updates against a non-local database.
- Never hardcode secrets, tenant ids or environment-specific values.
- Commits follow Conventional Commits `<type>(<scope>): <what>`; branches `<type>/<ticket>-<slug>`. Ticket prefix: `HT`.
- Build tool is Maven, JDK 17. For `pl/` build and test with `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify` from the repo root. Other modules have no command yet; never invent one.

### Architecture

| Component | Owned paths | Agent | Responsibilities |
| --------- | ----------- | ----- | ---------------- |
| GL, General Ledger | `gl/` | `@gl` | Double-entry ledger, chart of accounts, registers, balance and turnover reports |
| PL, Payroll | `pl/` | `@pl` | Departments, positions, contracts, employees, absences, timesheets, salary, payslips |
| IV, Inventory | `iv/` | `@iv` | Inventory module (scope not yet specified) |
| FA, Fixed Assets | `fa/` | `@fa` | Fixed assets module (scope not yet specified) |
| RP, Reporting | `rp/` | `@rp` | Reporting module (scope not yet specified) |

Stack for every module: Java 17, Spring 6 / Spring Boot 3, Maven, Lombok, Hibernate ORM on MySQL 8, Liquibase, EhCache, Redis (sync between running instances), JUnit and Mockito, Docker and Docker Compose. Security is a JWT with a 1-day TTL carrying per-object read/write bit masks; the tenant id comes from the JWT. Cloud provider, monorepo tooling and cross-module data flows are undecided.

Active HLD: find the version through `docs/Target Architecture (HLD)/README.md`. LLD: `docs/System Architecture (LLD)/` (PL has an overview; `pl/` is the only scaffolded module, the rest are not).

### NFRs

No NFR targets are confirmed yet and no NFR documents exist. Everyday constraint: low cost on rented servers — one server, one tenant for now.

## How

### Lifecycles

| Skill | Purpose |
| ----- | ------- |
| `/dev` | Ticket to code: `/dev context\|ceremony\|plan\|implement\|test\|document\|complete {ticket}`; bare `/dev {ticket}` runs the chain |
| `/design` | Solution design before code: `/design context-gathering\|ceremony\|frame\|research\|evaluate\|solution\|review-gate\|address-feedback\|publish\|complete {ticket}` |
| `/evolve` | Improve the harness itself from observed friction (reflect, triage, validate, adopt) |

Architecture lifecycle skills (`war`, `where-we-are`) are not installed: no WAF framework is selected.

### Agents

| Agent | Role | Tools |
| ----- | ---- | ----- |
| `@gl` `@pl` `@iv` `@fa` `@rp` | Module specialists for the owned paths above | Read, Edit, Write, Glob, Grep |
| `@architect` | Architecture review and authoring against docs and code | read-only review |
| `@docs-writer` | Writes and updates project documentation | docs |
| `@onboarding` | Walks a new developer through setup, never runs commands | read-only |
| `@scrum-master` | All Jira reads, writes and transitions | Atlassian MCP |

Delegate to the owner from the table instead of doing its work yourself.

### Tracker and integrations

Jira project `HT` at https://davitabovyan.atlassian.net. Only `@scrum-master` talks to Jira; skills delegate to it. The workflow has three states: To Do, In Progress, Done. Story folders live under `docs/Stories/` (dev) and `docs/Stories/design/` (design). The `atlassian` MCP server is declared in `.mcp.json`; credentials stay in your local environment — see `docs/Engineering Guide/05 MCP Setup.md`. Never put credentials in tracked files.

### Work outside a ticket

When code lands in plain chat with no lifecycle running (a component, fix or refactor), verify it as usual. Once a logical change is done — not after every edit — spawn `@docs-writer` without asking and have it align the docs with the diff: the module's LLD doc, its README and any Engineering Guide article naming the changed behaviour. Give it the changed files and this session's reasoning. A failed graph index is reported in one line and never blocks. The developer reviews doc changes in the same diff as the code. Typo, formatting and comment edits are exempt. Never use `/dev document` for this; it needs a story that passed Test.
