---
name: vulkan
description: vulkan spir-v gpu compute swapchain
---
# Vulkan decision and integration guide
Use Vulkan only for workloads with measured GPU or CPU submission needs. Check supported Vulkan API and required device features/extensions before creating renderer; use fallback when unsupported. Start from Khronos/Android working sample, not imaginary wrappers. Sequence instance, physical device/queue selection, logical device, surface/swapchain, image views and resources, pipelines/descriptors, command buffers, synchronization and presentation. Track ownership and destroy in reverse order after work completes. Recreate swapchain on resize/out-of-date; handle suboptimal and device loss. Never call deviceWaitIdle every frame. Validate with VK_LAYER_KHRONOS_validation in debug builds; verify lifecycle and frame pacing on target devices. Source: https://developer.android.com/ndk/guides/graphics/getting-started and https://developer.android.com/ndk/guides/graphics/validation-layer. This guide is not a full renderer.
