# harness

Accounting application for small non-retail companies, split into five independently deployed modules: GL (General Ledger), PL (Payroll), IV (Inventory), FA (Fixed Assets) and RP (Reporting). Only PL (`pl/`) is scaffolded so far.

## Run locally

Build and test PL from the repository root with `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`. The other modules have no build command yet, and no run command is configured. The planned stack is Java 17, Spring Boot 3, Maven, MySQL 8 and Docker Compose.

## Documentation

Start at [docs/README.md](docs/README.md).

## Your AI teammate

Claude Code is set up with this project's skills and agents; see `CLAUDE.md`. Use `/dev` for tickets, `/design` before large changes and `/evolve` to improve the harness. `@onboarding` walks a new developer through setup.
