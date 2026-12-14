# Rule: ViewModel & Business Layer Standards
- **ViewModels**: Must be pure Kotlin `ViewModel` (never `AndroidViewModel`). Decouple from Android framework.
- **Testability**: Inject string resolvers via `StringProvider` interfaces to guarantee 100% JVM unit testability.
- **Business Logic**: Isolate validation rules, data processing, and persistence into dedicated `BusinessLogic` classes.
- **MVI Architecture**: Strict unidirectional data flow (`UiState`, `Intent`, `SideEffect`, `@Composable UiMapper`).
- **File Structure & Package Grouping**: Never bundle `UiState`, `Intent`, and `SideEffect` into a single monolithic `Models.kt` file. Inside `presentation/`, group files into clear sub-packages (`state/`, `intent/`, `sideeffect/`, `mapper/`, `viewmodel/`, `ui/`) for clean modularity.
- **Coroutines**: Always use `viewModelScope` for asynchronous operations. Offload I/O work to `Dispatchers.IO` inside repositories or resolvers.
- **Cancellation**: Never swallow `CancellationException`. When catching broad exceptions around suspending operations, rethrow cancellation before mapping other failures to UI state or side effects.
- **Dedicated Mock/Sample Stubs**: Encapsulate all sample, mock, and dummy data into dedicated `Stubs` objects (e.g., `FeatureStubs.kt` in `business/stub/` or `domain/model/`). Do not clutter ViewModels or main `BusinessLogic` classes with raw inline sample datasets.
- **Error Resilience & Side Effects**: Never crash on unexpected failures or network/database exceptions. Handle errors gracefully via reactive error states in `UiState` or emit transient user feedback through one-off `SideEffect` emissions.

## Explicit ViewModel Anti-Patterns to Avoid
- **Monolithic Models Anti-Pattern**: NEVER bundle `UiState`, `Intent`, and `SideEffect` in a single `Models.kt` file. Keep them in dedicated sub-packages.
- **State-Based One-Off Events Anti-Pattern**: NEVER use persistent state fields (`savedSuccessfully = true`, `isSuccess = true`) for transient actions like navigation or toasts. Use `SideEffect` channel emissions.
- **ViewModel Data Creation Anti-Pattern**: NEVER hardcode sample data, mock datasets, or construct initial state data structures inside ViewModels or directly inside main `BusinessLogic` methods. ALWAYS delegate mock data generation to dedicated `Stubs` objects/classes (e.g., `FeatureStubs`).
