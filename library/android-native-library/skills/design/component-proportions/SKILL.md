---
name: component-proportions
description: component proportions layout size card button icon radius
---
# component-proportions
Use semantic dimension roles rather than global scaling. Start at 48dp interactive area, 52/56dp control min height, 16/20/24dp padding, 16/20/24dp card radius. Use concentric inner radii only for aligned nested geometry. Maintain touch area when visible glyph is smaller. At large text allow height to grow. Verify 320dp and 200% text without clipping.

## Workflow
Inspect existing project constraints and the design contract. Select the smallest compatible implementation; record any exception and source evidence. Implement in the assigned scope, then execute targeted verification. Do not claim unsupported capability.
