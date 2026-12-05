---
name: dependency-hygiene
description: unused dependency gradle version catalog dependency analysis r8 shrink library redundant
---
# dependency-hygiene
Inspect Gradle dependency graph and variant-specific usage; prefer version catalog for repeated versions, avoid redundant libraries. Use compatible dependency analysis plugin if already configured; advice may miss runtime, resources, annotation processing and generated usage. Verify runtimeOnly, tests, flavors, manifest/DI and packaging. Shrinking with R8 is not source deletion. Check release keep rules and tests before removals.

Read orchestration/maintenance.md for investigation and verification workflow when doing a codebase audit. Use findings as evidence, not automatic deletion instructions. Search the target codebase before adding abstractions. Report exact files/symbols, verification scope and unresolved risks.
