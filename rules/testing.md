# Rule: Testing Standards

## 1. Test strategy

- Every new feature or component must have automated tests covering its important requirements, deterministic processing rules, state transitions, and event behavior.
- Prefer local JVM tests for pure Kotlin logic, data transformations, validation, and ViewModel behavior.
- Use the project's established UI/component test facilities for rendering, interaction, accessibility semantics, and platform behavior. Do not force UI tests into JVM-only tests when the framework requires a UI test environment.
- Avoid requiring an Android device or emulator for tests that can run as ordinary JVM unit tests.

## 2. Coroutines and Flow

- Use `kotlinx-coroutines-test` for coroutine and dispatcher control.
- Use Turbine for testing asynchronous `Flow` and `StateFlow` emissions where it improves clarity.
- Test transient `SideEffect` events separately from persistent UI state.
- Ensure cancellation is propagated and not accidentally converted into an ordinary error state.

## 3. Isolation and maintainability

- Use fake repositories and deterministic test data where practical.
- Inject or control external dependencies such as dispatchers, clocks, and string resolvers when they affect test determinism.
- Keep test setup focused; avoid broad mocking when a simple fake is sufficient.
- Tests should assert observable behavior rather than private implementation details.

## 4. Requirement coverage

- Map important functional requirement IDs to one or more tests when a specification provides IDs.
- Cover normal paths, boundary cases, invalid input, and important recovery paths.
- Do not require a `BusinessLogic` class or a specific test structure when the feature has no such layer. Test the behavior at the layer where it actually belongs.
