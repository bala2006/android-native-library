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
