---
id: 79bf09c2
type: SystemSizing
title: System Sizing
description: Capacity assumptions and derived demand for the target workload of up to 5 users, 1,000 employees and 1,000 daily transactions
tags: [hld, sizing, capacity]
generated: { by: artisyn-harness/4.2, at: 2026-11-29T11:00:00Z }
updated: { by: artisyn-harness/4.2, at: 2026-11-29T11:00:00Z }
---

# System Sizing

Sizing covers the maximum load the product targets. All inputs are confirmed planning assumptions from the product definition; none is a measurement, and no load test has been run.

## Inputs

| Input                        | Value | Unit         | Scenario           | Source                      |
| ---------------------------- | ----- | ------------ | ------------------ | --------------------------- |
| System users per company     | 5     | users        | Maximum            | Confluence HD: Product overview |
| Employees per company        | 1,000 | employees    | Payroll maximum    | Confluence HD: Product overview |
| Transactions per company-day | 1,000 | transactions | GL maximum         | Confluence HD: Product overview |
| Deployment                   | 1     | server       | Current            | Confluence HD: Architecture decisions |

## Derived demand

| Quantity                      | Equation                                   | Result                      |
| ----------------------------- | ------------------------------------------ | --------------------------- |
| Mean GL transaction rate      | 1,000 transactions / 86,400 s              | about 0.012 transactions/s  |
| Concurrent users              | upper bound is the user count              | at most 5                   |
| Payroll records per run       | one per employee                           | at most 1,000 per month     |

At these inputs the work is bounded by a handful of users, so request volume is not the limiting resource. The likely limiting factor is the single server, whose size is not yet decided.

## Identifier space

IDs are built per tenant and day: 1 digit server, 5 digits tenant, 5 digits epoch day, then a random part. If the random part has `R` possible values and `n` IDs are generated in one tenant-day, the probability of at least one collision is about `n^2 / (2R)`.

| Random range `R` | `n` | Collision probability per tenant-day |
| ---------------- | --- | ------------------------------------ |
| 10^7 (7 digits)  | 1,000 | about 5 %                          |
| 10^8 (`nextInt(10^8)`) | 1,000 | about 0.5 %                  |

`n` is a lower bound: it counts one ID per transaction, while a ledger document has several entries. The two rows differ because the decision text names both a 7-digit part and `nextInt(10^8)`.

## Next validation

Measure the first module under a load test at 1,000 transactions per day and confirm how many IDs each transaction consumes.
