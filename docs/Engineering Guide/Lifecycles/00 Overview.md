---
id: ae3ceb7b
type: Guide
title: Implementation Harness — Lifecycle Overview
description: The Dev, Design and Evolve lifecycles and when to use each
tags: [lifecycle, overview]
generated: { by: artisyn-harness/4.2, at: 2026-11-29T11:00:00Z }
updated: { by: artisyn-harness/4.2, at: 2026-11-29T11:00:00Z }
---

# Implementation Harness — Lifecycle Overview

_The four lifecycles, how they interact, and when to use each one._

Commands are written with a leading `/` — your provider's skill-invocation
prefix. See `04 AI Coding Tool Compatibility.md` for the full provider mapping.

---

## The four lifecycles

| Lifecycle        | Orchestrator             | Phases                                                                                               |
| ---------------- | ------------------------ | ---------------------------------------------------------------------------------------------------- |
| **Dev**          | `/dev`    | Context → Ceremony → Plan → Implement → Test → Document → Completion                                 |
| **Design**       | `/design` | Frame → Research → Evaluate → Solution → Review Gate → Address Feedback → Publish                    |
| **Skill**        | — (no orchestrator)      | Reflect → Triage → Draft → Validate → Adopt                                                          |

Each orchestrator runs its phases in order. Dev stops once per phase, at its end, for a sign-off; inside a phase it runs its own checks and keeps going. Other lifecycles retain their own review gates. Individual phase commands (`/dev plan`, `/design frame`, etc.) run the requested stage or support resuming mid-flow.

---

## When to use which lifecycle

| Situation                                     | Use                                                           |
| --------------------------------------------- | ------------------------------------------------------------- |
| Any ticket — feature, bug fix, chore          | Dev lifecycle always                                          |
| Ticket is large, novel, or crosses containers | Design lifecycle first, then Dev                              |
| Something surprised you during a ticket       | Evolve lifecycle (Reflect)                                    |
| Observed harness friction                     | Evolve lifecycle (Triage)                                     |

**Design is optional.** Small, well-understood changes within a single container that introduce no new integrations or architecture decisions — skip Design, go straight to Dev.

---

## Cross-lifecycle invariants

- Follow each lifecycle's approval contract. Dev reuses existing authorization across routine phase transitions; unresolved material decisions still require human input.
- No code is written until the plan is approved and the architecture audit passes.
- Documentation is mandatory, and a ticket is complete only when `/dev complete` has archived the story and said so.
- Architecture deviations approved at plan time are tracked through to the Document phase.
- Reflections are not optional ceremony — they are how conventions accumulate.

→ See `Engineering Guide/03 Engineer Role.md` for how engineers and AI divide responsibility within these lifecycles.

---

## Lifecycle interactions

```mermaid
flowchart TB
    TICKET(["🎫 Ticket"]):::ticket

    subgraph DESIGN ["  🎨 Design lifecycle (optional)  "]
        direction LR
        D1["Frame\nproblem + ECs"]:::design --> D2["Research\noptions via @architect"]:::design --> D3["Evaluate\nmatrix + recommend"]:::design --> D4["Solution\ncertainty artifacts"]:::design --> D5["Publish\nMR → docs → tickets"]:::design
    end

    subgraph DEV ["  🔨 Dev lifecycle  "]
        direction LR
        V1["Plan\n+ arch audit"]:::dev --> V2["Implement\nstep-by-step"]:::dev --> V3["Test\n+ PR review"]:::dev --> V4["Document\n+ deviations"]:::dev --> V5["Completion\narchive + PR"]:::dev
    end

    subgraph SKILL ["  💡 Evolve lifecycle  "]
        direction TB
        S1["Reflect"]:::skill --> S2["Triage"]:::skill --> S3["Promote"]:::skill
    end


    TICKET -->|"large / novel"| DESIGN
    DESIGN -->|"Publish creates\nimpl tickets"| DEV
    TICKET -->|"routine"| DEV
    DEV -->|"surprises"| S1
    S3 -->|"updated skills"| DEV

    classDef ticket  fill:#2C3E50,stroke:#1A252F,color:#fff
    classDef design  fill:#8E44AD,stroke:#6C3483,color:#fff
    classDef dev     fill:#1A6B3C,stroke:#14532d,color:#fff
    classDef skill   fill:#D97706,stroke:#B45309,color:#fff
```

---

→ `01 Dev Lifecycle.md` — Context → Ceremony → Plan → Implement → Test → Document → Completion  
→ `02 Design Lifecycle.md` — Frame → Research → Evaluate → Solution → Review Gate → Address Feedback → Publish  
→ `03 Evolve Lifecycle.md` — Reflect → Triage → Draft → Validate → Adopt
→ `05 Documents Flow.md` — how docs are born, graduate, and reach their permanent home
