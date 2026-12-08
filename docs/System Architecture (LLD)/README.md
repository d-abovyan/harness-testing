---
id: 21927675
type: Router
title: System Architecture (LLD)
description: Container folder index for low-level design documents
tags: [lld, router]
generated: { by: artisyn-harness/4.2, at: 2026-11-29T11:00:00Z }
updated: { by: process:dev-document, at: 2026-12-08T06:05:00Z }
---

# System Architecture (LLD)

One folder per HLD container, plus `app/`, the composition root that runs GL, PL, IV and FA, and `utilities/`, a shared library. Neither has an HLD container document of its own; both are described in the System Overview. Component documents are added by `/dev document` as modules are built; PL, app and utilities have one so far.

| Container | Folder | HLD |
| --------- | ------ | --- |
| GL | [GL/](GL/) | [GL](../Target%20Architecture%20%28HLD%29/v1/Containers/GL.md) |
| PL | [PL/](PL/00.%20Overview.md) | [PL](../Target%20Architecture%20%28HLD%29/v1/Containers/PL.md) |
| IV | [IV/](IV/) | [IV](../Target%20Architecture%20%28HLD%29/v1/Containers/IV.md) |
| FA | [FA/](FA/) | [FA](../Target%20Architecture%20%28HLD%29/v1/Containers/FA.md) |
| RP | [RP/](RP/) | [RP](../Target%20Architecture%20%28HLD%29/v1/Containers/RP.md) |
| app (composition root, no container doc of its own) | [app/](app/00.%20Overview.md) | [System Overview](../Target%20Architecture%20%28HLD%29/v1/System%20Overview.md) |
| utilities (shared library, not a container) | [utilities/](utilities/00.%20Overview.md) | [Shared libraries](../Target%20Architecture%20%28HLD%29/v1/System%20Overview.md#shared-libraries) |
