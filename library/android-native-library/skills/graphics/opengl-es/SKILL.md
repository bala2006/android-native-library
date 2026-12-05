---
name: opengl-es
description: opengl es egl glsl gpu renderer
---
# OpenGL ES integration
Use Canvas or AGSL when enough; use GLES for custom GPU pipelines where supported. Select EGL config and GLES version based on actual needs; choose GLSurfaceView or explicit EGL lifecycle. Compile/link shaders with log checks, cache program and uniform locations, batch draws, avoid synchronous readback and per-frame resource allocations. All GL operations occur on owning render thread. Recreate resources on onSurfaceCreated/context loss and update viewport on resize. Release resources safely; stop rendering when hidden, use dirty mode for static content. Check GL errors in debug and profile real devices. Reference example: gles-sample. No claim of universal support.
