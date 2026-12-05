---
name: reuse-first
description: reuse reusability redundancy duplicate widgets helpers components existing code
---
# reuse-first
Before creating a class, composable, resource, helper or service, search existing declarations and callers, inspect public contracts and variants. Prefer existing implementation, then extend with a semantic parameter or small composition, then introduce a new abstraction only if behavior is genuinely shared. Do not merge coincidentally similar business rules. Remove redundant implementation after migrating all callers and tests. Preserve API compatibility and behavior.

Read orchestration/maintenance.md for investigation and verification workflow when doing a codebase audit. Use findings as evidence, not automatic deletion instructions. Search the target codebase before adding abstractions. Report exact files/symbols, verification scope and unresolved risks.
