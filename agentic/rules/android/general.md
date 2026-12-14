# Rule: Android and Kotlin Engineering Conventions

## Applicability

Apply these conventions only to Android/Kotlin work. Before implementation, inspect the target repository and `project_profile.md`. Existing, coherent project conventions take precedence over these defaults unless they conflict with explicit requirements, correctness, or safety.

## Kotlin and naming

- Use the repository's configured Kotlin and Android Gradle Plugin versions; do not upgrade them without an explicit need.
- Prefer descriptive names. Conventional short names are acceptable for indexes, mathematical notation, and short lambdas.
- Use constants for meaningful policies, shared limits, and reusable configuration. Do not extract every literal mechanically.
- **Strictly avoid deprecated APIs, symbols, or icons** (e.g., directional Material icons without AutoMirrored variants, deprecated Kotlin/Android SDK methods) when a supported alternative exists and is compatible with the project. Always favor modern, non-deprecated equivalents.

## Resources and styling

- **Never hardcode user-facing UI strings in code;** always extract them into Android resources (`strings.xml`) and access them via `stringResource` in Compose or `getString` in Views.
- Put user-facing Android UI strings in Android resources when the app's localization conventions require it.
- In Compose, prefer `stringResource` for composable UI text that should react to configuration/locale changes.
- Use existing Design System tokens and theme abstractions for colors, typography, and dimensions.
- Do not introduce raw visual values when an appropriate project token exists. A value may be explicit when it is a documented component-specific default or the project has no suitable token.

## Collections and immutability

- Prefer immutable state and unidirectional data flow.
- Use `kotlinx.collections.immutable` when it is already part of the project or provides a demonstrated benefit for Compose stability/API contracts.
- Do not add the dependency or convert every `List` mechanically. Follow compiler stability behavior and project conventions.

## Project organization

- Follow the existing module and package organization.
- **Multi-Module Separation & Feature Consumers:** Reusable Design System primitives (`:designsystem`) must remain pure, independent, and free of feature screens, demo wiring, or application navigation logic. Consumers and feature-level integration/demos must be encapsulated in dedicated feature modules (`:feature-*`), keeping the Design System strictly decoupled.
- Keep the application entry package focused when that is the repository convention.
- Do not move files or impose package trees solely to match this document when the repository uses a different coherent structure.
