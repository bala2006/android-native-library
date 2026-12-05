# Code health, reuse and modularity
The library teaches reuse-first implementation and safe evidence-based audits. Use:
- `node library/android-native-library/scripts/audit-codebase.mjs /path/to/project` (read-only candidate report)
- `node library/android-native-library/scripts/check-module-graph.mjs graph.json` (explicit dependency policy)
- Android lint, compatible Detekt/IDE checks and dependency analysis tasks available in the target project.
No tool here proves dead code or automatically deletes it. Lexical scan deliberately reports candidates, including possible false positives. Verify Android indirect entry points, variants and public consumers. Use the maintainability engineer for bounded review and independent quality agent for post-change evidence.
Sources: https://developer.android.com/topic/modularization/patterns ; https://developer.android.com/develop/ui/compose/designsystems/custom ; https://developer.android.com/studio/write/lint ; https://developer.android.com/topic/performance/app-optimization/keep-rules-overview ; https://detekt.dev/docs/rules/style/ ; https://github.com/autonomousapps/dependency-analysis-gradle-plugin .
Centralize app-specific colors, typography, spacing, radii, and common widget behavior. Use semantic theme roles rather than raw feature-local colors. Prefer packages until actual need for Gradle modules; avoid speculative abstraction.
