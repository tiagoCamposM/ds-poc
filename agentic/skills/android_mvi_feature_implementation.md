# Skill: Android MVI Feature Implementation

Use this skill when the user requests a complete Android feature and the target project uses MVI or explicitly requires it. Do not impose MVI on a project that uses another coherent architecture.

## 1. Inspect the project

- Read `project_profile.md` if present.
- Inspect existing feature modules, navigation, dependency injection, state/event contracts, repository conventions, and tests.
- Reuse established patterns and dependencies.

## 2. Select the required scope

Choose only the requested work:

- Feature module only.
- Feature plus navigation.
- Feature plus app integration.
- Feature plus Design System changes.

Do not create surrounding infrastructure unless requested or necessary for the stated result.

## 3. Domain and data responsibilities

- Add domain models and repositories only when the feature has meaningful domain/data responsibilities.
- Keep business rules in the appropriate layer.
- Do not create a `BusinessLogic`, UseCase, Interactor, or Manager solely to wrap a trivial operation.
- Keep DTO-to-domain and domain-to-UI transformations at the boundary that owns their meaning, following the project convention.
- Do not swallow coroutine cancellation.

## 4. Presentation

- Follow the project's MVI contract and package structure.
- Keep the ViewModel focused on coordinating state and user intents.
- Keep persistent UI state distinct from transient effects where the project uses that distinction.
- Use sequential or parallel execution based on actual dependency between operations, not a blanket rule.
- Avoid shared ViewModels or shared mutable state unless the project architecture explicitly requires them.

## 5. Integration

- Wire navigation and app entry points only when included in the requested scope.
- Keep demo/sample data separate from production business behavior.
- Do not duplicate Design System rendering or business logic in the consumer.

## 6. Validation

- Map approved requirement IDs to implementation tasks and tests.
- Test state transitions, events, validation, cancellation, and recovery where relevant.
- Use the project's established test stack; do not add Turbine, mocking frameworks, or other dependencies when unnecessary.
- Report actual build and test results.
