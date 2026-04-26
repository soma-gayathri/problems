# AGENTS.md

This file is the default context for future agent sessions in this repository.

## Mission

Use this repo as a long-term, structured learning workspace.
Primary focus right now: Data Structures and Algorithms (DSA).
Future expansion: web development, system design, AI/ML, and project-based learning.

## Current Learning Assets

- Master DSA roadmap: `DSA_MASTER_PLAN.md`
- Weekly tracker: `PROGRESS_TRACKER_TEMPLATE.md`
- Topic plans: `topics/*/AGENTS.md`
- Dedicated Greedy topic: `topics/10-greedy-algorithms/AGENTS.md`
- Source references: `REFERENCES.md`

## Session Workflow (Default)

For each learning session:
1. Brief concept explanation.
2. Simple warm-up problem(s).
3. One guided problem with hints.
4. Visual explanation (table/diagram/ASCII).
5. Post-session LeetCode recommendations.
6. Update progress tracker.

## Coding Practice Testing Style (Default)

When generating starter code for practice:
1. Provide empty method blocks for algorithm implementation (`TODO`), not full solutions.
2. Provide empty test-case blocks (`TODO`) in `main` so learner fills inputs and expected outputs.
3. Keep code compilable/runnable by default with test toggles or skipped-test guards.
4. Use this as the default for DSA topic practice unless explicitly asked for full solutions.

## Repository Organization Rules

Keep content organized by learning track:
- `learning_tracks/dsa/`
- `learning_tracks/web-development/`
- `learning_tracks/system-design/`
- `learning_tracks/ai-ml/`
- `learning_tracks/projects/`

Use `archives/` for old or deprecated plans.

When adding a new major topic:
1. Create a folder for it in the right track.
2. Add a local `AGENTS.md` with teaching plan and progression.
3. Add practice files or notes in that same folder.

## Naming Conventions

- Roadmaps: `*_PLAN.md`
- Tracking files: `*_TRACKER*.md`
- Teaching guides: `AGENTS.md`
- Topic notes: `NOTES.md`
- Practice logs: `PRACTICE_LOG.md`

## DSA Continuity Note

Until we migrate, the active DSA curriculum remains under:
- `DSA_MASTER_PLAN.md`
- `topics/`
- `topics/10-greedy-algorithms/AGENTS.md` for a focused Greedy track

If we reorganize later, move DSA content into `learning_tracks/dsa/` without changing learning order.
