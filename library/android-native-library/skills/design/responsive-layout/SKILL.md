---
name: responsive-layout
description: responsive adaptive constraints layout tablet foldable
---
# Responsive layout decision guide
## Procedure
1. Inspect local constraints and window size class. At app level choose single-pane, list-detail or supporting pane; component-level layout uses the actual container width. Respect cutouts, hinge and keyboard insets. Never use the physical display width for a nested card.
2. Choose semantic gutters, gaps and minimum heights from 4/6/8 tokens. Compute columns=floor((available+gap)/(minimumCell+gap)); clamp to [1,max]. For small width or large font scale, prefer content reflow over shrinking text. The minimum cell estimate must be validated by actual text measurement.
3. Allow scrolling when height is constrained, preserve focus and state through resize. Use bounded width for long text and do not stretch illustration geometry nonuniformly.
4. Use the project's installed Material Adaptive APIs, not undocumented version assumptions.
## Verification
Test 320/360/393/600/840/1200dp, short windows, 200% font, RTL, IME and fold/unfold. Inspect no overlaps, hidden controls, or unreadable text.
Reference modules: geometry and adaptive-layout. Source: https://developer.android.com/develop/adaptive-apps/guides/use-window-size-classes
