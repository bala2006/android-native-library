---
name: modular-architecture
description: modular architecture module dependency core feature package layers maintainability
---
# modular-architecture
Design around high cohesion and explicit ownership. Start with packages in a small app; promote to Gradle modules when build isolation, ownership or dependency boundaries justify it. App composes features; features use domain/data contracts and core UI; core must never import features. Keep implementations internal, use API dependencies only when exposed, avoid cycles and shared dumping grounds. Record dependencies, check graph, build affected variants.

Read orchestration/maintenance.md for investigation and verification workflow when doing a codebase audit. Use findings as evidence, not automatic deletion instructions. Search the target codebase before adding abstractions. Report exact files/symbols, verification scope and unresolved risks.
