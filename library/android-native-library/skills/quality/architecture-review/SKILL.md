---
name: architecture-review
description: architecture review maintainability code health coupling cohesion modular reusable clean code
---
# architecture-review
Review dependency graph, responsibilities, feature-to-core edges, public API surface, repeated widgets/logic, token violations and dead-code candidates. Prioritize findings by risk and evidence; separate observations from safe fixes. Use narrow independent task packets for large audits, not whole repo context. Compare before/after evidence and preserve behavior.

Read orchestration/maintenance.md for investigation and verification workflow when doing a codebase audit. Use findings as evidence, not automatic deletion instructions. Search the target codebase before adding abstractions. Report exact files/symbols, verification scope and unresolved risks.
