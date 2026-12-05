# Architecture contract
Declare module/package ownership, dependency edges, API surface and central shared components. Example for an established multi-module app:
- app: composition root, navigation wiring, dependency injection
- feature/<name>: feature screen/state and use cases specific to that feature
- core/designsystem: palette, semantic typography, spacing, shapes, shared component APIs
- core/ui: cross-feature presentation primitives, not business logic
- core/model: domain types; core/data: shared repositories/data source contracts as appropriate
- core/network, core/database: implementation boundaries when justified
Features may depend on stable shared APIs; core never imports app or feature. Avoid cycles. Features should not depend on other feature implementations by default; explicitly approve narrow API module edges if needed. Small apps can use packages rather than Gradle modules. Do not make a module per widget.
Use scripts/check-module-graph.mjs on an explicit module graph derived from actual Gradle dependencies or reviewed package boundaries. It checks graph rules, not implicit source imports or undeclared dependencies.
