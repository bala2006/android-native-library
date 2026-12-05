# Research notes — 2026-12-05
Primary sources reviewed:
- Android official skills: https://developer.android.com/tools/agents/android-skills — complement official engineering skills with original design and rendering recipes; do not duplicate their installation.
- Window size classes and canonical layouts: https://developer.android.com/develop/adaptive-apps/guides/use-window-size-classes — app window classification plus local constraints, not device model.
- Compose drawing modifiers: https://developer.android.com/develop/ui/compose/graphics/draw/modifiers — cache static paths and defer animation reads to later phases.
- AGSL: https://developer.android.com/develop/ui/views/graphics/agsl — API 33+, Canvas fallback.
- Vulkan: https://developer.android.com/ndk/guides/graphics/getting-started and https://developer.android.com/ndk/guides/graphics/validation-layer — use proven sample, validate GPU lifecycle.
- Compose accessibility: https://developer.android.com/develop/ui/compose/accessibility/semantics — semantic controls, touch target and testability.
- Screenshot testing: https://developer.android.com/training/testing/ui-tests/screenshot — regression baselines plus real device checks.
Private source observations previously inspected: Soma modular artwork, cached painter, goal-dependent onboarding; Luna local constraint checks, normalized cat paths, typography and cached surfaces. Generalized original rules only; no private app assets shipped.
