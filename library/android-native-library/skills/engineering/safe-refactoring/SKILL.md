---
name: safe-refactoring
description: refactor refactoring restructure cleanup migration modular codebase
---
# safe-refactoring
Inventory affected interfaces and callers; establish characterization tests and baseline build. Change one concern per commit, preserve behavior, migrate callers in small steps, remove old aliases only after all supported consumers migrate. Separate semantic changes from mechanical cleanup. Keep a rollback path. Never reorganize the entire app for one local request.

Read orchestration/maintenance.md for investigation and verification workflow when doing a codebase audit. Use findings as evidence, not automatic deletion instructions. Search the target codebase before adding abstractions. Report exact files/symbols, verification scope and unresolved risks.
