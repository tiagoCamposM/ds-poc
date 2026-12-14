# Rule: UI, UX & Design System Standards
- **Design System (`:designsystem`)**: Reusable UI components and state/intent contracts only; no domain-specific business rules, repositories, persistence, networking, or ViewModel references. Generic presentation logic required to render and interact with a component is allowed (for example, chart coordinate transforms, axis scaling, visual sampling, hit-testing, and selection mapping). Keep such logic deterministic and independently testable where practical.
- **Modularity & Component Size**: Keep UI components small, modular, and focused on a single responsibility (max ~150 lines per file). Break down complex forms, fields, cards, dialogs, and shimmers into dedicated single-purpose Composable files within semantic sub-packages (`fields/`, `preview/`, `dialog/`, `shimmer/`, `state/`, `intent/`).
- **Semantic State Properties**: Avoid raw nullity or string checks inside UI components. Encapsulate validation and display conditions into semantic computed properties inside the `UiState` / state contract (e.g., `val hasCepError: Boolean get() = cepError != null`).
- **Immutability & State Hoisting**: All UI state classes must be annotated with `@Immutable`. Use strict state hoisting (stateless composables taking state + intent callbacks).
- **Side Effects & LaunchedEffect**: Use `LaunchedEffect(Unit)` strictly for collecting one-off `SideEffect` events (toasts, navigation). Never initialize or populate ViewModel state from inside UI `LaunchedEffect` hooks.
- **Component Previews**: Every created UI component must include comprehensive Compose `@Preview` annotations covering all state variations (empty, populated, loading, error).
- **Screen Pattern**: Follow the **Screen and Content** pattern (`AddressScreen` + `AddressContent`, `ErrorScreen` + `ErrorContent`, `UploadScreen` + `UploadContent`). Never use `*Route` suffixes. The `*Screen` composable handles ViewModel state collection and side effects, while `*Content` handles layout and UI rendering.
- **Scaffolds**: Use `FormScreenScaffold` (for forms) or `StandardScreenScaffold` (for lists).
- **UI Polish & Accessibility**: Red validation errors (`MaterialTheme.colorScheme.error`), focus-aware clear icons, and descriptive `contentDescription` for actionable elements.

## Explicit UI Anti-Patterns to Avoid
- **State-Based Navigation Anti-Pattern**: NEVER trigger navigation or one-off events using boolean flags in `UiState` (e.g., `if (uiState.savedSuccessfully) onBack()`). ALWAYS emit a transient `SideEffect` event from the ViewModel and collect it in `LaunchedEffect(Unit)`.
- **UI State Initialization Anti-Pattern**: NEVER call ViewModel initialization methods (`viewModel.setInitialData(...)`) inside UI `LaunchedEffect` hooks.
- **Child ViewModel Anti-Pattern**: NEVER pass ViewModel instances down to child composables or design system components. Pass only immutable state contracts and intent callbacks.
- **Non-Reactive Resource Anti-Pattern**: NEVER use `context.getString(R.string...)` inside `@Composable` functions. Use `stringResource(R.string...)` for reactive locale updates.
- **Hardcoded Color Anti-Pattern**: NEVER hardcode raw hex colors (e.g. `Color(0xFF...)`) in default values of state or config data classes. Use `Color.Unspecified` as default and resolve with `.takeOrElse { MaterialTheme.colorScheme... }` inside `@Composable` functions.
