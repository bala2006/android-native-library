---
name: compose-drawing-performance
description: compose drawWithCache graphicsLayer path shader allocations performance
---
# compose-drawing-performance
Cache stable paths/brushes per size and theme with drawWithCache; read rapidly changing state inside draw or graphicsLayer lambda when appropriate. Layout-affecting changes still need layout. Separate static and animated layers. Avoid creating paths or collections per frame; stop clocks while invisible. Profile release builds before claiming gain.

## Workflow
Inspect existing project constraints and the design contract. Select the smallest compatible implementation; record any exception and source evidence. Implement in the assigned scope, then execute targeted verification. Do not claim unsupported capability.
