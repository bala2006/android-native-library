---
name: design-token-audit
description: design tokens spacing radius lint audit geometry
---
# design-token-audit
Define per-project semantic tokens and use them consistently. Every intentional constant dp size uses a 4/6/8 multiple; allow zero, measured constraints, system insets, proportional geometry, optical stroke and accessibility exceptions with reasons. Static checks are advisory when source expressions cannot be resolved; do not rewrite framework measurements. Review raw constants, aliases and repeated magic values.

## Workflow
Inspect existing project constraints and the design contract. Select the smallest compatible implementation; record any exception and source evidence. Implement in the assigned scope, then execute targeted verification. Do not claim unsupported capability.
