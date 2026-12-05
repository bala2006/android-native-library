---
name: centralized-design-system
description: central color tokens theme palette shared widgets reusable composables typography spacing dimensions radius
---
# centralized-design-system
Keep raw app palette, semantic color roles, typography, dimensions and shapes in core design-system; expose theme-aware roles via MaterialTheme or scoped CompositionLocals. Feature screens consume shared buttons, cards, fields, loading/error states, icons and layout primitives. New widget requires existing inventory check. Maintain explicit variants and slots, minimum touch size and 4/6/8 authored dimensions. Local one-off visuals stay local until a shared contract exists. Audit raw literals and verify theme changes.

Read orchestration/maintenance.md for investigation and verification workflow when doing a codebase audit. Use findings as evidence, not automatic deletion instructions. Search the target codebase before adding abstractions. Report exact files/symbols, verification scope and unresolved risks.
