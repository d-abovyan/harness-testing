---
type: Dev Intent
title: HT-5 Update stale build command references
description: What HT-5 asks for, in the originator's words, before planning
tags: [dev, intent, harness, cleanup]
generated: { by: process:dev-context, at: 2026-11-30T13:05:00Z }
updated: { by: process:dev-context, at: 2026-11-30T13:05:00Z }
---

# HT-5: Update stale build command references — Intent

**Sources:** Jira HT-5 (Task, To Do, labels `cleanup`, `tech-debt`; no Confluence pages, no acceptance criteria), related ticket HT-1 "Init Spring boot app for payroll module" (Done). No approved design exists. Checked against the repo: `.claude/agents/pl.md:14`, `.claude/agents/onboarding.md:31`, `.claude/skills/dev/references/05-test.md:33`, and branch `origin/feat/HT-1-init-pl-spring-boot-app`.

## Problem

Three harness files still say no build or test command is configured: `.claude/agents/pl.md`, `.claude/agents/onboarding.md` and `.claude/skills/dev/references/05-test.md`. The PL module now has one, `JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f pl/pom.xml clean verify`. Stale text misleads agents about how to build and test.

## What better looks like

Those files describe the real state: PL has a build and test command, and agents and the Test stage use it instead of saying none exists.

## Who and what is affected

The `@pl` and `@onboarding` agents and the `/dev test` stage, so every developer and agent building PL. HLD container: PL (`pl/`) only as the subject of the command; no product code changes. This is harness maintenance.

## Out of scope

Nothing stated by the ticket beyond "update those files". Other modules (GL, IV, FA, RP) have no command, so their "no command yet" text stays accurate.

## Constraints

- The command is the one given in the ticket, taken verbatim; none is invented (CLAUDE.md hard stop).
- The ticket suggests doing it by hand, or via `/evolve reflect` once more modules exist.

## Open questions

Resolved by the developer: the PL command is on `main` (HT-1 is merged; local `main` was behind `origin/main` and has been fast-forwarded). The ticket branches from `main`. `CLAUDE.md` and `docs/Engineering Guide/01 Conventions.md` already carry the command, so they are not part of the work.

1. _Answered (developer: go with defaults): include `README.md`._ **Scope beyond the three named files.** Still stale on `main`: `README.md:7` ("No build or run command is configured yet") and the `pl` row of the first-run table in `onboarding.md:39` (plus its lines 31-34). Include `README.md`, or stay strictly to the three files?
2. _Answered (developer: go with defaults): name the PL command in `onboarding.md:31` and the `pl` build cell at line 39; other cells stay as they are._ **Onboarding wording.** `onboarding.md:31` is a generic "install dependencies" step. Should it name the PL command (and say other modules have none yet), and should the `pl` build cell in the table at line 39 get the command too? The PL start and migrate commands are not given anywhere, so those cells stay "not configured yet".
