---
name: git-push-and-update-rules
description: Commit and push changes to Git with clear semantic messages, while ensuring project agents and rules reflect the latest architecture (Feature BusinessLogic, :core StateFlow extensions, MVI). Always notify and request user approval before pushing.
metadata:
  version: "1.1"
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

3. **Git Workflow & Push Confirmation Rule:**
   - **Step 1 - Status:** Run `git status` to inspect modified and untracked files.
   - **Step 2 - Stage:** Stage files carefully with `git add <files>`.
   - **Step 3 - Commit:** Create a clear semantic commit message (e.g., `feat(creditcard): extract business logic and add :core state extensions`).
   - **Step 4 - MANDATORY USER NOTIFICATION & APPROVAL:** Always notify the user about the staged commit and explicitly ask for confirmation before executing `git push`.
   - **Step 5 - Push:** Run `git push` ONLY AFTER the user explicitly approves.

## Done means

- All files compile and pass Gradle builds (`assembleDebug`).
- Business logic is isolated in `<Feature>BusinessLogic`.
- ViewModels use `:core` state extensions (`updateState`, `updateNested`).
- Agent rules in `agentic/rules/android/viewmodel.md` are up to date.
- User was notified and approved the push before `git push` was executed.
