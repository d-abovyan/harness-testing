# harness

Accounting application for small non-retail companies, split into five independently deployed modules: GL (General Ledger), PL (Payroll), IV (Inventory), FA (Fixed Assets) and RP (Reporting). Only PL is scaffolded, with the Position CRUD API; the other modules are not.

## Run locally

No build or run command is configured yet. The planned stack is Java 17, Spring Boot 3, Maven, MySQL 8 and Docker Compose.

## Documentation

Start at [docs/README.md](docs/README.md).

## Your AI teammate

Claude Code is set up with this project's skills and agents; see `CLAUDE.md`. Use `/dev` for tickets, `/design` before large changes and `/evolve` to improve the harness. `@onboarding` walks a new developer through setup.
