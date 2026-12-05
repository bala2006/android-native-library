---
name: inverse-kinematics
description: inverse kinematics ik limb foot plant joint character
---
# inverse-kinematics
Use analytic two-bone IK for simple legs: clamp target to reachable annulus, derive elbow by cosine rule and choose bend sign. Handle zero distance with stable fallback direction. For multi-leg locomotion separate stance/swing and lock contact points; avoid sliding and singular jumps. Validate lengths, reachability and bend continuity.

## Workflow
Inspect existing project constraints and the design contract. Select the smallest compatible implementation; record any exception and source evidence. Implement in the assigned scope, then execute targeted verification. Do not claim unsupported capability.
