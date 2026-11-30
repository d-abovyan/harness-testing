---
type: Implementation Plan
title: HT-5 Update stale build command references — Plan
description: How the stale "no build command" text in harness files gets replaced with the PL Maven command
tags: [dev, plan, harness, cleanup]
generated: { by: process:dev-plan, at: 2026-11-30T13:40:00Z }
updated: { by: process:dev-plan, at: 2026-11-30T13:40:00Z }
---

# HT-5: Update stale build command references — Plan

| Field   | Value                                                  |
| ------- | ------------------------------------------------------ |
| Ticket  | HT-5                                                   |
| Intent  | [0-intent.md](0-intent.md)                             |
| Branch  | `chore/HT-5-update-stale-build-command-references`     |
| Created | 2026-11-30                                             |

## Solution

Replace the "no build command is configured yet" wording in the three files the ticket names, plus `README.md`, with the command that already exists on `main` and is documented in `CLAUDE.md`, `pl/README.md` and `docs/Engineering Guide/01 Conventions.md`: `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`, run from the repository root. The three `utilities/<project>` libraries have a command too (`mvn -f utilities/<project>/pom.xml clean verify`, same source); the Test stage reference names it because it builds changed scope. The text is copied from those sources, not invented. Text about the other modules (GL, IV, FA, RP), the local database, the start command and lint stays as it is, because no command exists for them. No HLD container changes and no product code is touched; the only subject module is PL (`pl/`).

Planning decisions:

- The first-run table in `onboarding.md` has the columns "Env file example" and "Local URL", not a build command, and `pl/README.md` documents neither (env vars with defaults, no example file, no URL). So the `pl` row stays "not configured yet". This differs from the intent's "pl build cell" wording, which assumed a build column.
- Tests-first (Step 1) is skipped: the change is Markdown only and the repo has no test layer for it. Each step is verified with `grep` instead.

## Acceptance Criteria

- [ ] AC-1 — `.claude/agents/pl.md` toolchain line gives the PL build and test command and no longer says "No build or check command is configured yet (module not scaffolded)". Check: `grep -n "mvn -f pl/pom.xml" .claude/agents/pl.md` matches; `grep -n "not scaffolded" .claude/agents/pl.md` has no match.
- [ ] AC-2 — `.claude/agents/onboarding.md` "Install dependencies" item names the PL command, says the other modules have none yet, and no longer says "no module is scaffolded". Check: `grep -n "mvn -f pl/pom.xml" .claude/agents/onboarding.md` matches; `grep -n "no module is scaffolded" .claude/agents/onboarding.md` has no match.
- [ ] AC-3 — `.claude/skills/dev/references/05-test.md` Build item names the PL and `utilities/<project>` commands and no longer says "No build command is configured yet (no module is scaffolded)". It still says never to invent a command for a module that has none. Check: `grep -n "mvn -f pl/pom.xml" .claude/skills/dev/references/05-test.md` matches; `grep -n "no module is scaffolded" ...` has no match; `grep -n "Never invent one" ...` still matches.
- [ ] AC-4 — `README.md` no longer says "No module is scaffolded yet" or "No build or run command is configured yet"; it gives the PL command and says the other modules have none. Check: `grep -n "scaffolded yet\|configured yet" README.md` shows only statements about modules other than PL; `grep -n "mvn -f pl/pom.xml" README.md` matches.
- [ ] AC-5 — Every command string in the edited files equals the one in `CLAUDE.md` line 18 (and `utilities/<project>` the one in `docs/Engineering Guide/01 Conventions.md` line 41). Check: grep for the exact string `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify` returns the same text in all five files.
- [ ] AC-6 — Boundary: the GL, IV, FA and RP agent files, `CLAUDE.md` and the Conventions article are unchanged, and no files outside the four listed in the steps changed. Check: `git diff --name-only main` lists only the four files plus the `docs/Stories/[HT-5] ...` folder.

## Dependencies

- HT-1 (PL skeleton and command) is already merged to `main`.

## Steps

### Step 1 — Tests: skipped because the change is Markdown only

The repo has no test setup for harness prompt files, and the outcome is a text replacement that `grep` proves directly. Each step below ends with a `grep` check against the acceptance criteria.

### Step 2 — `@pl` agent: state the PL build command

**Changes:**

- `.claude/agents/pl.md` line 14 — in the Toolchain bullet, replace "No build or check command is configured yet (module not scaffolded): do not invent one" with the PL build and test command (run from the repository root) and keep the "do not invent one" rule for any other target (lint, typecheck: none configured).

**Verification:**

> Run: `grep -n "mvn -f pl/pom.xml" .claude/agents/pl.md; grep -c "not scaffolded" .claude/agents/pl.md`
> Expected: one match for the command, then `0`

### Step 3 — `@onboarding` agent: state the build command in the install step

**Changes:**

- `.claude/agents/onboarding.md` line 31 ("Install dependencies") — replace "no command is configured yet (no module is scaffolded)..." with the PL command, and say the other modules have no command yet. Lines 32-42 stay as they are (database, start command, env file and URL table: still nothing configured for PL).

**Verification:**

> Run: `grep -n "mvn -f pl/pom.xml" .claude/agents/onboarding.md; grep -c "no module is scaffolded" .claude/agents/onboarding.md`
> Expected: one match for the command at the "Install dependencies" item, then `0`

### Step 4 — `/dev test` reference: state the build command

**Changes:**

- `.claude/skills/dev/references/05-test.md` line 33 (Build item) — replace "No build command is configured yet (no module is scaffolded); once a module exists, use its own Maven build..." with the PL command and the `utilities/<project>` command, keep "say which command ran" and "Never invent one" for modules with no command. Line 35 (Liquibase migrations, no command configured) stays: no migrate command is documented.

**Verification:**

> Run: `grep -n "mvn -f pl/pom.xml\|mvn -f utilities" .claude/skills/dev/references/05-test.md; grep -c "no module is scaffolded" .claude/skills/dev/references/05-test.md; grep -n "Never invent one" .claude/skills/dev/references/05-test.md`
> Expected: matches for both commands, `0`, and one match for "Never invent one"

### Step 5 — `README.md`: state the run and build command

**Changes:**

- `README.md` line 3 — replace "No module is scaffolded yet." with "Only PL (`pl/`) is scaffolded so far."
- `README.md` line 7 ("Run locally") — replace "No build or run command is configured yet." with the PL build and test command, say the other modules have none yet, and keep the planned-stack sentence. No run (start) command is documented for PL, so none is added.

**Verification:**

> Run: `grep -n "scaffolded\|configured yet\|mvn -f pl/pom.xml" README.md`
> Expected: "scaffolded" and "configured yet" appear only about modules other than PL; the PL command matches once

### Step 6 — Cross-check all edited files

**Changes:**

- None. Verification only.

**Verification:**

> Run: `grep -rn "JAVA_HOME=\$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify" CLAUDE.md README.md .claude/agents/pl.md .claude/agents/onboarding.md .claude/skills/dev/references/05-test.md`
> Expected: five matches with the identical command string
>
> Run: `git diff --name-only main`
> Expected: only the four edited files and the `docs/Stories/[HT-5] ...` folder (AC-6)
