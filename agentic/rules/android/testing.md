# Rule: Android Testing Standards

## Test strategy

- Add automated tests for important behavior and meaningful risk introduced by the change.
- Prefer local JVM tests for deterministic Kotlin logic, data transformations, validation, and ViewModel behavior when the code can be tested without Android runtime dependencies.
- Use the repository's UI/component test facilities for rendering, interaction, accessibility semantics, and platform behavior.
- Do not force UI behavior into JVM-only tests when the framework requires a UI test environment.
- Do not require a device/emulator for work that can be verified reliably with local unit tests.

## Coroutines and Flow

- Use `kotlinx-coroutines-test` when coroutine scheduling or virtual time needs control.
- Use Turbine when it improves clarity for Flow/StateFlow assertions and is already available or justified.
- Test transient events separately from durable state when their delivery semantics differ.
- Verify cancellation is propagated where cancellation is part of the behavior.

## Test design

- Test observable behavior and stable contracts, not private implementation details.
- Use fakes and deterministic data where practical. Use mocks when interaction verification or boundary isolation makes them clearer.
- Control clocks, dispatchers, random sources, and external dependencies when they affect determinism.
- Avoid brittle snapshots as the sole evidence of correctness.
- Do not create tests for every trivial getter or implementation line.

## Requirement coverage

- When a specification has requirement IDs, map important requirements to tests.
- Every MUST requirement should have verification evidence, normally an automated test, or a documented reason why automation is not appropriate.
- Cover boundary, invalid-input, and recovery behavior when relevant to the feature's risk.
- Do not require a `BusinessLogic` class or any specific test structure when the feature has no such layer.
