---
name: git-push-and-update-rules
description: Commit and push changes to Git with clear semantic messages, while ensuring project agents and rules reflect the latest architecture (Feature BusinessLogic, :core StateFlow extensions, MVI).
metadata:
  version: "1.0"
  author: "project"
---

# Git Push and Agent Architecture Rules Update Skill

Use this skill when preparing to commit and push changes to Git, and when updating project agents/rules with newly established architectural conventions.

## Canonical project references

- `agentic/rules/android/viewmodel.md`
- `agentic/rules/android/general.md`
- `agentic/agents/android_feature_developer_agent.md`
- `core/src/main/java/com/example/core/extensions/StateFlowExtensions.kt`

## Key Architectural Rules

1. **Business Logic Extraction (`<Feature>BusinessLogic`):**
   - Place all domain validation rules (Luhn algorithm, expiry validation, form checks) and calculations inside `<Feature>BusinessLogic` in `com.example.feature.<feature>.business`.
   - ViewModels must remain lean and delegate business logic to this class.

2. **StateFlow Updates via `:core`:**
   - All ViewModels must use `com.example.core.extensions.*`:
     - `updateState { currentState -> ... }`: for flat state updates.
     - `updateNested(getter, setter, transform)`: for nested state updates (e.g. `screenState.formState`) without deep `.copy()` nesting.
   - Use feature-level extensions (e.g., `CreditCardStateExtensions.kt`) to wrap domain-specific state mutations.

3. **Git Workflow:**
   - Check status: inspect changed and untracked files.
   - Stage files: stage modified and created files carefully.
   - Commit: write descriptive semantic commit messages (e.g. `feat(creditcard): extract business logic and add :core state extensions`).
   - Push: push to the remote git branch.

## Done means

- All files compile and pass Gradle builds (`assembleDebug`).
- Business logic is isolated in `<Feature>BusinessLogic`.
- ViewModels use `:core` state extensions (`updateState`, `updateNested`).
- Agent rules in `agentic/rules/android/viewmodel.md` are up to date.
- Git commit and push have been executed successfully.
