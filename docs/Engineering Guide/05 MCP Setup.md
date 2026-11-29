---
id: 76ad0482
type: Guide
title: MCP Setup for Developers
description: Setting up the Atlassian MCP server credentials for Jira and Confluence
tags: [mcp, atlassian, setup]
generated: { by: artisyn-harness/4.2, at: 2026-11-29T11:00:00Z }
updated: { by: artisyn-harness/4.2, at: 2026-11-29T11:00:00Z }
---

# MCP Setup for Developers

This project gives Claude Code access to Jira and Confluence on `https://davitabovyan.atlassian.net` through the `atlassian` MCP server declared in the tracked `.mcp.json`. Server declarations are shared; credential values are always local to your machine. Never commit them, paste them into a chat, or copy them into launch answers, reports or manifests.

## Atlassian (Jira / Confluence)

Uses [mcp-atlassian](https://github.com/sooperset/mcp-atlassian), run through `uvx`. Install [uv](https://docs.astral.sh/uv/getting-started/installation/) first:

```bash
pipx install uv
```

This site is Atlassian Cloud, so authentication is your account email plus an API token:

1. Create an API token at https://id.atlassian.com/manage-profile/security/api-tokens. One token covers Jira and Confluence.
2. Store the values in the per-developer settings file, which is gitignored. Merge into what is already there; keep existing permissions, hooks and environment entries.

```jsonc
// .claude/settings.local.json
{
  "env": {
    "JIRA_USERNAME": "<your-atlassian-account-email>",
    "JIRA_API_TOKEN": "<your-api-token>"
  }
}
```

Claude Code loads this at session start and resolves the `${JIRA_USERNAME}` and `${JIRA_API_TOKEN}` references in `.mcp.json`. The same two values serve Confluence. No `.env` file or shell `source` step is needed.

## Start or restart Claude Code

Project MCP configuration is read at session start, so restart after editing it. Claude Code asks you to approve each server on first use; installing the configuration does not grant that approval for you. Inspect configured servers with:

```bash
claude mcp list
```

A listed configuration does not prove a connection: verify the Atlassian tools in the active session. Missing capabilities stay unverified. If the server does not appear, check that the variables are set in the environment Claude Code starts from, then restart.

The Jira project `HT` has a three-state workflow (To Do, In Progress, Done); `@scrum-master` maps states to transition IDs.
