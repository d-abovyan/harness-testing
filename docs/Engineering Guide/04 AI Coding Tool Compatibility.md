---
id: 48960fc2
type: Guide
title: AI Coding Tool Compatibility
description: Where the harness installs its files for Claude Code and how runtime procedures work
tags: [claude, tooling]
generated: { by: artisyn-harness/4.2, at: 2026-11-29T11:00:00Z }
updated: { by: artisyn-harness/4.2, at: 2026-11-29T11:00:00Z }
---

# AI Coding Tool Compatibility

This project installs the harness for Claude Code only. Its canonical manifest maps the source skills and role definitions to native files. Installed files are editable project artifacts; harvest/apply reconciles later changes. There is no intermediate project `.harness/skills` source or continuous generator.

| Artifact     | Claude Code                    |
| ------------ | ------------------------------ |
| Instructions | CLAUDE.md                      |
| Skills       | .claude/skills/<name>/SKILL.md |
| Agents       | .claude/agents/<name>.md       |
| Settings     | .claude/settings.json          |
| MCP          | .mcp.json                      |

Commands in shared docs use the leading `/` skill-invocation prefix. Skill companions (patterns, references, runtime procedures) are referenced by their path inside the installed skill bundle.

Existing configuration is reconciled rather than overwritten, and local credentials stay local (`.claude/settings.local.json` is gitignored). Role instructions do not create enforced tool allowlists.

## Workflow contract and runtime procedures

Skills carry selected runtime procedures for planning, tracking, interaction, delegation, context recovery, browser inspection and credential setup, under `.claude/harness-runtime/`. The procedures inspect actual session capabilities; installing a skill does not enable every native feature.

- Tasks: workflow reports own durable progress; native tracking mirrors them when available.
- Planning: explicit proposal and persisted-plan sign-offs survive either native Plan mode or the documented planning-only fallback.
- Delegation: preserve role scope and independent review. If nested delegation is unavailable, the orchestrator dispatches the reviewer. Self-review is never labelled independent review.
- Context: persist a checkpoint and re-read artifacts on resume.
- Browser: check navigation, console, network and DOM capabilities separately.

Bootstrap installation state lives in `.harness/state/launch/`. Story and design reports remain the workflow state. Other coding tools need a separately implemented and verified adapter; none is installed here.
