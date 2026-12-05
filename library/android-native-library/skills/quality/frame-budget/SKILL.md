---
name: frame-budget
description: frame budget jank macrobenchmark perfetto baseline profiles
---
# frame-budget
Use measured refresh interval (16.67ms at 60Hz, 8.33ms at 120Hz); distinguish CPU, GPU, frame deadlines and startup. Use release/profileable benchmarks, JankStats or Perfetto as appropriate. Record p50/p95/p99 and device/thermal conditions. Fix dominant bottleneck first; no fabricated FPS.

## Workflow
Inspect existing project constraints and the design contract. Select the smallest compatible implementation; record any exception and source evidence. Implement in the assigned scope, then execute targeted verification. Do not claim unsupported capability.
