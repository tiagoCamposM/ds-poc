# Rule: General Coding Style & Resources

## Applicability

These rules govern Kotlin/Android implementation work in this repository. Do not project Android-specific constraints into technology-neutral BDDs or specifications. When a target project has canonical conventions that differ from these defaults, inspect the project and surface material conflicts rather than silently overriding them.

- **Language**: 100% English for all variables, methods, properties, classes, and comments.
- **Variables**: **Never** use single-letter variables (e.g., use `val currentState = ...`, never `val s = ...`).
- **Constants**: Zero magic numbers. Extract all limits, thresholds, and delays into descriptive `const val`.
- **Strings**: **Always** put user-facing strings in `res/values/strings.xml`. Never hardcode strings in code. Inside `@Composable` functions, **always** resolve string resources using `stringResource(R.string...)` instead of `context.getString(...)` for reactive locale updates.
- **Colors**: **Always** use semantic tokens from `MaterialTheme.colorScheme` or reference `colors.xml`. Never hardcode raw hex colors (e.g., `Color(0xFF...)`) in UI code or data classes. In state/config data classes, use `Color.Unspecified` as default color values and resolve them dynamically inside `@Composable` functions using `.takeOrElse { MaterialTheme.colorScheme... }` for light/dark theme support.
- **Immutable Collections**: Always use `ImmutableList` (from `kotlinx.collections.immutable`, e.g., `persistentListOf()`) instead of standard Kotlin `List` in all Compose `UiState` contracts to optimize recomposition performance.
- **No Deprecated APIs**: Avoid using deprecated APIs, methods, or annotations. Only use deprecated APIs if there is an unavoidable security requirement or critical bug fix where no non-deprecated alternative exists.
- **App Module Package Grouping**: Keep the root application package clean (containing only `MainActivity.kt`). Group all ViewModel factories into `factory/`, repositories/demo data into `repository/`, screens into `ui/`, themes into `ui/theme/`, and navigation into `navigation/` sub-packages.
