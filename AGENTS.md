# Project instructions for Gemini in Android Studio

This repository uses a two-stage development workflow: refine requirements first, implement only after approval.

## Shared engineering principles

@./agentic/rules/engineering/general.md
@./agentic/rules/engineering/instruction_precedence.md

## Task routing

Select the relevant skill based on the actual request. Do not load every skill for every task.

- **Creating, reviewing, or refining BDDs, user stories, requirements, acceptance criteria, or technical specifications:** use the `bdd-refinement` skill (`.agents/skills/bdd-refinement`). Do not implement code during refinement.
- **Creating or modifying core Design System primitives and tokens (`DsButton`, `DsText`, `DsOutlinedTextField`, `DsIcon`, `DsShimmer`, `DsCheckBox`, tokens):** use the `ds-core-component` skill (`.agents/skills/ds-core-component`).
- **Creating or modifying composite reusable Android Design System components:** use the `android-ds-component` skill (`.agents/skills/android-ds-component`).
- **Implementing a complete Android feature that follows MVI:** use the `android-mvi-feature-implementation` skill (`.agents/skills/android-mvi-feature-implementation`).
- **Other Android development tasks:** inspect the repository and read only the Android rules relevant to the files being changed.

## Approval boundary

A draft or generated specification is not approved automatically. Implement product behavior only when the user explicitly approves the exact specification revision or explicitly asks for a narrowly scoped implementation. If a requested change conflicts with an approved specification, identify the impact and update the specification baseline before changing affected behavior.

## Repository-first behavior

Before implementation, inspect the actual repository structure, dependencies, versions, and existing patterns. Use `agentic/project/project_profile.md` only if it exists and has been populated with verified facts. Otherwise, derive context from the repository and mark unknowns as unknown; do not invent project conventions.

## Scope and quality

- Preserve the user's intent and confirmed decisions.
- Do not invent business behavior or silently turn recommendations into requirements.
- Prefer the smallest maintainable solution that satisfies the approved requirements.
- Reuse existing project components and dependencies when appropriate.
- Do not add architecture layers, abstractions, modules, dependencies, or configuration options without a concrete reason.
- Run relevant validation and report actual commands and results. Never claim tests or builds passed unless they were run successfully.

## Skill discovery

Skills are stored in `.agents/skills/`. Let the relevant skill load when its description matches the task. The user can also invoke a skill explicitly using `@skill-name` in the Agent chat, when supported by their Android Studio version.
