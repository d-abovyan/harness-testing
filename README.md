# harness

Accounting application for small non-retail companies. GL (General Ledger), PL (Payroll), IV (Inventory) and FA (Fixed Assets) are modules of one Spring Boot application, `app/`, each with its own code; RP (Reporting) and security are separate services. Only PL (`pl/`) and the app are scaffolded so far.

## Run locally

The root `pom.xml` builds everything in one Maven reactor: the utilities libraries, `pl` and `app`. Build and test from the repository root:

```bash
JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn clean verify
```

To run the app, see [app/README.md](app/README.md). The planned stack is Java 17, Spring Boot 3, Maven, MySQL 8 and Docker Compose; no Docker setup exists yet.

## Documentation

Start at [docs/README.md](docs/README.md).

## Your AI teammate

Claude Code is set up with this project's skills and agents; see `CLAUDE.md`. Use `/dev` for tickets, `/design` before large changes and `/evolve` to improve the harness. `@onboarding` walks a new developer through setup.
