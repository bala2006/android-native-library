---
name: gpu-resource-lifecycle
description: gpu vulkan egl surface swapchain lifecycle resource synchronization
---
# gpu-resource-lifecycle
Treat surface, context and swapchain as distinct lifetimes. Recreate resources after context loss or resize; keep render work on owner thread. Vulkan use fences/semaphores correctly and wait for affected work before destruction; handle out-of-date/suboptimal results and device loss. Validate layers and profile frame pacing. Never claim a portable full renderer from one shader.

## Workflow
Inspect existing project constraints and the design contract. Select the smallest compatible implementation; record any exception and source evidence. Implement in the assigned scope, then execute targeted verification. Do not claim unsupported capability.
