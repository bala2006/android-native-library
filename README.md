# Android Native Library
A file-based, agent-independent knowledge and reference-code library for native Android development, responsive UI, motion, procedural characters and graphics. The host agent does all reasoning, execution and testing. No additional model, server or API key.
## Install
Node.js 22+. Clone the repository, run npm run build, then node scripts/install.mjs --host codex --target /path/to/project (or claude-code, kiro, generic). The installer refuses overwrites. Generic hosts manually load the installed SKILL.md.
## Architecture
One canonical library; generated category registries and host distributions; a root skill, minimal per-decision loading, project contracts, and adaptive specialist delegation. Small tasks stay direct; complex tasks use fresh independent contexts if the host supports them. See docs/ARCHITECTURE.md.
## Evidence
Reference tests and CI validate selected algorithms and the installer. Native Android rendering, real-host activation, subagent isolation, visual quality and comparative token savings require separate evaluation. GPU guides are not complete renderers. See docs/EVIDENCE.md.
## Source provenance
Architecture inspired by GameDNA. Original generalizations of design, layout, illustration and rendering patterns observed in Soma/NeXtStep and Luna Calorie. No private app assets, business logic or user data are included.

## Specialist installation
Use --global instead of --target PROJECT for user scope. Codex, Claude Code and Kiro receive generated anl-* native specialist profiles, plus one discoverable root skill. Generic hosts receive a skill only. See docs/COMPATIBILITY.md. Run npm run build before installing; generated artifacts are intentionally not tracked.
## Reference modules
Geometry (4/6/8), motion, joint rigging, morphology pose recipes, branching onboarding, C++ math, a Compose adaptive-grid sample and AGSL orb source. The latter two require an Android project/device for verification. Use bash scripts/test-reference.sh to compile and test JVM/C++ modules. See docs/EVALUATION.md.

## Research and Android showcase
59 targeted guides and 17 reference modules. Research sources in docs/RESEARCH.md; style selection in docs/DESIGN-PROFILES.md. Run the pure reference suite, then build examples/android-showcase with Android SDK 35 and Gradle 8.10.2. CI compiles the app and instrumentation test APK; device execution and live host evaluation are separate gates. Use node library/android-native-library/scripts/validate-tokens.mjs <contract.json> to enforce intentional 4/6/8 dimensions.

## Maintainability
Reuse before creating. Use the maintenance workflow, dedicated maintainability engineer, read-only audit scanner, explicit module-graph checker and centralized Compose design system. The Android showcase uses shared semantic tokens, theme and components with feature code separated from the application entry point. See docs/CODE-HEALTH.md. Static hints are candidates, not deletion proof.
