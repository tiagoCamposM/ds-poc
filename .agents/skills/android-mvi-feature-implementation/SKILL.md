---
name: android-mvi-feature-implementation
description: Implement a complete Android feature in a repository that uses MVI, based on an approved specification or explicit user request. Use for feature-level work involving UI state, intents, effects, ViewModels, repositories, navigation, or app integration. Do not impose MVI when the project uses another architecture.
metadata:
  version: "1.0"
  author: "project"
---

# Android MVI Feature Implementation Skill

## Canonical project references

Read the relevant files from the repository root:

- `agentic/agents/android_feature_developer_agent.md`
- `agentic/skills/android_mvi_feature_implementation.md`
- `agentic/rules/engineering/general.md`
- `agentic/rules/engineering/instruction_precedence.md`
- `agentic/rules/android/general.md`
- `agentic/rules/android/viewmodel.md`
- `agentic/rules/android/testing.md`
- `agentic/rules/android/ui.md`, when UI work is included.
- `agentic/project/project_profile.md`, only if it exists and contains verified project facts.

Read the approved specification, its decision register, and relevant source files before coding.

## Workflow

1. Verify that the exact specification revision is approved, or that the user explicitly requested a narrowly scoped implementation.
2. Inspect the repository architecture, modules, navigation, dependency injection, existing state/intent/effect contracts, repositories, libraries, and test conventions.
3. Confirm the requested scope: feature only, feature plus navigation, feature plus app integration, or feature plus Design System changes.
4. Create a requirement-to-task-to-test mapping before implementation.
5. Follow the existing architecture. Use MVI only when the project or approved request calls for it.
6. Keep the ViewModel focused on coordinating UI state, intents, and effects according to project conventions.
7. Place business rules in the layer that owns them. Do not create a `BusinessLogic`, UseCase, Interactor, or Manager merely to wrap a trivial call.
8. Keep DTO-to-domain and domain-to-UI mapping at the appropriate boundary, following the verified project convention.
9. Use sequential or concurrent execution according to actual dependencies between operations.
10. Avoid shared ViewModels or shared mutable state unless the project architecture explicitly requires them.
11. Preserve coroutine cancellation; never swallow `CancellationException`.
12. Implement only the approved scope. Do not add navigation, app wiring, modules, or dependencies unless requested or necessary.
13. Test meaningful state transitions, intents, effects, validation, cancellation, and recovery. Use the existing test stack; add dependencies only when justified.
14. Run the most relevant build, unit, and UI checks available in the environment. Report commands and actual results.

## Done means

- Scope and architecture match the repository.
- Approved requirements are implemented and traceable.
- No speculative business behavior was added.
- Tests cover important state transitions and failure paths.
- Actual validation results, deviations, and remaining risks are reported.
