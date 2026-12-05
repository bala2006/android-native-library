---
name: dead-code-audit
description: dead code unused unreachable orphan obsolete resource imports methods symbols detection cleanup
---
# dead-code-audit
Gather evidence from Android lint across relevant variants, Kotlin IDE or type-resolved Detekt, compiler warnings and references; include manifest, XML, navigation, WorkManager, DI, reflection, serialization, JNI, tests, source sets, public APIs and resource name lookup. Classify candidates as confirmed unused in verified scope, likely, or unknown; a text-search miss or R8 report alone is not proof. Do not delete public or indirect entry points without a contract check. Remove in small batches, rerun builds/tests/lint including minified release paths when relevant.

Read orchestration/maintenance.md for investigation and verification workflow when doing a codebase audit. Use findings as evidence, not automatic deletion instructions. Search the target codebase before adding abstractions. Report exact files/symbols, verification scope and unresolved risks.
