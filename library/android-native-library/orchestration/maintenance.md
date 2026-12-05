# Maintain an existing codebase
## Reuse-first gate (every nontrivial implementation)
1. Inspect existing feature and shared module boundaries, source sets, dependencies, theme and component catalog. Read only relevant symbols with references.
2. Search for existing composables, tokens, API clients, data models, state holders, helpers and similar behavior before writing new ones. Record reuse/extend/new decision; explain new shared abstraction only when justified.
3. Preserve the project's architecture where sound; do not force a multi-module rewrite. Update the shared contract only through its owner.
4. Verify behavior, tests and design consistency. Do not leave obsolete copies or compatibility aliases unless still required; document those that must remain.
## Read-only audit
Use scripts/audit-codebase.mjs for bounded lexical leads (raw UI literals, exact file clones, private-symbol candidates); use Android lint, type-resolved IDE/Detekt and dependency analysis for stronger evidence. Discover available Gradle tasks/variants first. Run lint/test/assemble commands for relevant variants, not just debug if release differs. No scanner may automatically delete source.
Trace indirect usage: manifest components and providers, XML/resources and dynamic getIdentifier, navigation/deep links, DI and generated code, reflection/serialization, JNI callbacks, WorkManager, service loaders, tests, public consumer APIs and build variants. R8 shrink output is variant-specific and cannot prove source is safe to remove.
Classify each candidate as confirmed-unused in explicit scope, likely, or unknown. Record path/symbol, evidence, indirect-root checks, affected variants, proposed change and verification. Keep unknowns. Migrate all callers before removing duplicates. Similar syntax alone does not establish semantic equivalence.
## Delegation
Director owns architecture/design contracts and partitions audit by feature. For broad work dispatch fresh maintainability-engineer task packets, one area each, and separate quality review. Audit-only packets own report files rather than source. After accepted findings assign disjoint write scopes for refactors; no cross-feature shared code edits without coordination.
## Validation
Run targeted characterization tests before and after; inspect navigation, theme, accessibility, failure cases and release/variant behavior. Use dependency graph check on explicit module declarations. Compare baseline and after counts of confirmed findings, not guessed lines or tokens saved. No changes outside requested scope. No deletion without evidence.
