# Rule: Android ViewModel, State, and Business Responsibilities

## ViewModel

- Prefer a regular `ViewModel` over `AndroidViewModel` unless direct application-context access is genuinely required and justified.
- Keep the ViewModel focused on presentation state, coordination, and user intents according to the repository architecture.
- Do not place substantial domain policy, persistence, or data-source implementation in the ViewModel.
- Do not introduce a separate `BusinessLogic`, UseCase, Interactor, or Manager class merely to wrap a trivial call. Introduce a collaborator when it owns meaningful business behavior, reuse, complexity, or an independent testing boundary.

## State and events

- Follow the repository's established MVI/MVVM pattern rather than imposing a new one.
- Keep durable UI state separate from transient one-off events when replaying the event as state would be incorrect.
- Keep state, intent, event, mapper, and ViewModel files organized according to project conventions and actual complexity. Do not create empty packages or split tiny declarations mechanically.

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

- Introduce a string/resource abstraction only when it solves a real testability, localization, or platform boundary problem. Do not require a `StringProvider` in every ViewModel.
- Keep test fixtures, preview data, and demo datasets out of production orchestration code. Use dedicated fixtures or providers when they improve clarity; do not create a `Stubs` class for a single trivial value without benefit.
