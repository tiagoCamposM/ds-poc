# Rule: Android ViewModel, State, and Business Responsibilities

## ViewModel & Business Logic Architecture

- Prefer a regular `ViewModel` over `AndroidViewModel` unless direct application-context access is genuinely required and justified.
- Keep the `ViewModel` focused on presentation state coordination, intent handling (`onIntent`), and side-effect dispatch (`_sideEffect`).
- **Feature Business Logic Layer (`<Feature>BusinessLogic`):**
  - Extract domain policy, validation algorithms (e.g. Luhn algorithm, expiry date, form validity), and calculation rules into a dedicated `<Feature>BusinessLogic` class in `com.example.feature.<feature>.business`.
  - The `ViewModel` must delegate business calculations and validations to its `<Feature>BusinessLogic` collaborator rather than embedding heavy business rules inline.

## StateFlow Updates & `:core` Extensions

- All ViewModels across the project must use state update extensions from the `:core` module (`com.example.core.extensions.*`):
  - **`updateState { currentState -> ... }`**: Use for updating flat ViewModel states cleanly without verbose boilerplate.
  - **`updateNested(getter, setter, transform)`**: Use for updating nested state objects (such as `state.screenState.formState`) immutably without deep nested `.copy()` calls.
- Feature-specific extensions (e.g., `CreditCardStateExtensions.kt`) should encapsulate domain-specific state mutations by delegating to `:core` extensions.
- Follow the repository's established MVI/MVVM pattern. Keep durable UI state separate from transient one-off side effects (`Channel`/`Flow`).

## Coroutines and cancellation

- Use `viewModelScope` for asynchronous work whose lifetime belongs to the ViewModel.
- Use another scope only when the work has a different, explicit owner/lifetime.
- Put blocking work on an appropriate dispatcher at the layer that owns that work. Follow repository conventions; inject dispatchers when needed for deterministic testing or runtime control.
- Never swallow `CancellationException`. When catching broad exceptions around suspending work, rethrow cancellation before mapping other failures.

## Errors and resilience

- Handle expected operational failures and expose meaningful states/events.
- Do not blanket-catch all failures and silently convert programming defects into generic UI errors.
- Unexpected failures should remain observable through the project's error-reporting/logging strategy and should not be hidden.

## Strings and sample data

- Introduce a string/resource abstraction only when it solves a real testability, localization, or platform boundary problem.
- Keep test fixtures, preview data, and demo datasets out of production orchestration code. Use dedicated fixtures or providers when they improve clarity.
