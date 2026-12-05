---
name: radius-system
description: radius corner shape geometry concentric
---
# Radius and shape geometry
Choose consistent semantic tiers: indicator 4/6, control 12/16, card 16/20/24, hero 24/28/32 dp. 4/6/8 policy applies to authored dimensions; use derived radii for pills and concentric inset surfaces. Inner radius=max(0, outer-inset) for concentric rounded rectangles. Clamp visual corner geometry to feasible bounds. Do not arbitrarily use different rounding on equivalent controls; align adjacent surfaces and choose border/stroke independent of shape. For custom shapes, inspect clipping, shadows, hit targets and RTL. Test at smallest screen and large text.
Reference: geometry/Geometry.kt.
