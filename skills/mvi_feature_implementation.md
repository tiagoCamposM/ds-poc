# Skill: Implementing Android Design System Components and MVI Features

Use only the implementation path that matches the user's request. Do not assume every Design System component requires a consumer feature module or app integration.

## 1. Choose the implementation path

### Path A — Design System component only

Use when the user asks to create or modify a reusable component in `:designsystem`.

1. Inspect existing Design System components and conventions.
2. Implement the component and its public state/configuration/intent contracts using the project's established patterns.
3. Keep domain-specific rules, repositories, networking, persistence, and ViewModels out of the Design System.
4. Generic presentation behavior required by the component is allowed in the Design System. Examples include formatting for display, coordinate mapping, chart scaling, point sampling, hit-testing, and visual selection.
5. Add component previews for meaningful states and configurations.
6. Add tests for deterministic presentation logic and state/interaction contracts where practical.
7. Do not create a feature module, navigation route, or app integration unless requested.

### Path B — Design System component plus consumer example

Use only when the user asks for a demonstration or consumer integration.

1. Complete Path A.
2. Create or update a consumer feature/example as requested.
3. Keep business logic and external data access in the consumer layer.
4. Connect consumer data and events to the Design System contract.
5. Keep the example focused on demonstrating the component, not duplicating its rendering logic.

### Path C — Standard MVI feature

Use when the user requests a complete feature module.

1. Create or update the feature module according to the existing project structure.
2. Implement domain and data layers only when the feature requires them.
3. Keep validation and business rules in the appropriate business/domain layer.
4. Implement presentation using the project's MVI conventions.
5. Integrate navigation and the app module only when requested or necessary for the stated deliverable.

## 2. Design System implementation requirements

- Keep reusable components free of domain-specific business logic and ViewModel references.
- Follow the project's state-hoisting and intent conventions.
- Keep public contracts focused and immutable according to project rules.
- Prefer semantic sub-packages and focused files.
- Avoid hardcoded visual values; use the project's Design System tokens.
- Provide previews for important visual states and configuration variants.
- Ensure accessibility semantics are present for interactive elements.

## 3. Standard MVI feature implementation

When Path C applies:

1. **Module setup:** Create a feature module only if requested and consistent with the repository.
2. **Domain and data:** Add domain models and repositories when required by actual feature responsibilities.
3. **Business logic:** Place validation and domain rules in the appropriate business/domain layer. Do not add a `BusinessLogic` class mechanically when there is no business behavior.
4. **Presentation:** Use the project's established `state/`, `intent/`, `sideeffect/`, `mapper/`, `viewmodel/`, and `ui/` organization where applicable.
5. **UI:** Follow the existing Screen and Content pattern when it is the project convention.
6. **Integration:** Wire navigation and app entry points only when included in the requested scope.

## 4. Approved specification workflow

When an approved BDD or technical specification is supplied:

1. Extract mandatory requirements and acceptance scenario IDs.
2. Build a requirement-to-file/test implementation checklist.
3. Identify assumptions or conflicts with repository rules before coding.
4. Implement in small, verifiable steps.
5. Add tests for each deterministic behavior and important state transition.
6. Validate against the acceptance scenarios.
7. Report incomplete requirements and deviations explicitly.
