---
name: ds-core-component
description: Create, implement, or modify primitive Android Design System core components and Design System tokens (Color, Typography, Spacing, Shape, Elevation). Use when building primitive UI elements like DsButton, DsText, DsShimmer, DsCheckBox, and token systems.
metadata:
  version: "1.0"
  author: "project"
---

# DS Core Component & Tokens Skill

## Purpose
Guide the creation and maintenance of primitive Design System (DS) tokens and core base components (e.g., `DsButton`, `DsText`, `DsShimmer`, `DsCheckBox`, `DsCard`, `DsTextField`) within the `:designsystem` module (or `:designsystem:core` submodule).

## Guidelines
1. **Token Definition**:
   - Define centralized tokens for colors (`DsColor`), animation (`DsAnimation`), typography (`DsTypography`), spacing (`DsSpacing`), shape (`DsShape`), and elevation (`DsElevation`).
   - Ground tokens on Material 3 foundations while enforcing custom brand or design system constraints.
   - **No Magic Numbers or Hardcoded Colors**: Never use hardcoded colors or magic numbers inside core components. Color tokens must define resource identifiers (`@ColorRes` referencing `colors.xml`), and components consume them via `colorResource()`.
2. **Primitive Component Design**:
   - Keep core components highly reusable, headless or minimally styled around primitives, accepting tokens and standard modifiers.
   - Avoid business logic, feature-specific states, or domain data models.
   - **No Internal Boolean Branching (`if/else` on variant flags)**: Never use internal boolean flags like `isOutlined`, `isSecondary`, or `hasIcon` with `if/else` inside core components. Instead, create distinct explicit composables (e.g., `DsButton`, `DsOutlinedButton`, `DsTextButton`) for different visual variants.
   - **Pure Callbacks/Lambdas over MVI Intents**: Core primitives (`:designsystem:core`) must use pure lambdas (`onClick: () -> Unit`, `onValueChange: (String) -> Unit`) instead of feature-specific MVI intents. Decoupling core components from MVI ensures they remain completely agnostic and reusable across any module or feature. MVI intents and event models belong in composite or feature-level components (`:designsystem:components`).
3. **API Consistency**:
   - Follow standard Compose parameter ordering (`modifier`, state/value, styling/tokens, onClick/callbacks).
   - Provide comprehensive `@Preview` annotations covering multiple states (default, disabled, loading, error, checked/unchecked).
4. **Accessibility & Testing**:
   - Ensure semantic properties (`contentDescription`, touch target sizes >= 48.dp, proper semantics) are correctly propagated.
