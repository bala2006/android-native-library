---
name: screenshot-regression
description: screenshot preview regression visual testing compose device
---
# screenshot-regression
Use stable deterministic data and motion clock, capture compact/medium/expanded widths, font scales, locales, themes and short windows. Baselines must be reviewed, not automatically overwritten. Use same renderer/environment for comparisons, then real device for GPU and lifecycle checks. Save artifacts and report unsupported checks.

## Workflow
Inspect existing project constraints and the design contract. Select the smallest compatible implementation; record any exception and source evidence. Implement in the assigned scope, then execute targeted verification. Do not claim unsupported capability.
