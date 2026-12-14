# Rule: Android UI, Compose, and Design System

## Design System boundary

- Reusable Design System components should expose focused public state/configuration and interaction contracts.
- Do not place domain-specific business rules, repositories, persistence, networking, or feature ViewModels inside a reusable visual component.
- Generic presentation behavior required to render or interact with a component is allowed. Examples include coordinate transforms, axis scaling, deterministic point sampling, hit-testing, formatting for display, and visual selection mapping.
- Keep deterministic presentation algorithms independently testable where practical.

## Compose state and stability

- Prefer state hoisting for reusable components: consumers own state when the component's behavior requires external control; the component may own purely internal transient presentation state when appropriate.
- Keep public state contracts focused and immutable in behavior.
- Use `@Immutable` or `@Stable` only when the type actually satisfies the annotation's contract. Do not add annotations mechanically or to silence tooling.
- Computed semantic properties are useful when they improve readability or centralize a meaningful condition. Do not create redundant properties for trivial expressions.
- Avoid passing ViewModel instances to child composables or Design System components. Pass the required state and callbacks/intents.

## Component structure

- Keep composables and files cohesive and understandable.
- Keep Composables strictly focused on pure, declarative UI rendering, without pollution from string formatting logic or raw data transformations (delegate those to State, computed properties, or pure helper functions).
- **Avoid Monolithic Conditional Components ("God Components"):** Do not use internal mode enums or flags (`if/when (mode)`) to bundle distinct interaction behaviors into a single reusable UI component. Instead, favor specialized, cohesive components (or slot-based architectures) sharing underlying layout primitives to prevent tight coupling and regressions.
- Split a component when it has distinct responsibilities, reusable subparts, complex state, or independently testable behavior.
- Treat file length as a review signal, not a hard maximum. Do not fragment code solely to satisfy a line-count target.
- Follow the target repository's naming and Screen/Content/Route conventions. Do not ban a naming convention universally.
- **Design System First Policy:** Always prefer using established Design System components, primitives, tokens, and scaffolds (`StandardScreenScaffold`, `FormScreenScaffold`) over creating raw, ad-hoc Material/Compose scaffolds or components in feature modules. Feature modules must reuse Design System components to guarantee visual and architectural consistency across the application.
- Use project scaffolds when they are established and appropriate for the requested screen; do not force a form/list scaffold onto unrelated UI.

## Effects and events

- Use Compose effects only for work tied to composition and their documented lifecycle semantics.
- Do not initialize ViewModel state from a composable effect when initialization belongs in the ViewModel or state owner.
- Keep one-off events distinct from durable UI state when the event must not be replayed as state. Follow the repository's established event delivery pattern.
- Ensure collection respects the app's lifecycle and project conventions.

## Visuals and accessibility

- Prefer Design System tokens for color, typography, spacing, and shapes.
- Resolve theme-dependent defaults at the appropriate UI boundary rather than storing an incorrect fixed theme value in reusable state.
- Provide meaningful semantics for interactive controls and non-textual information.
- Do not convey essential information through color alone.
- Provide previews for representative states and important configuration variants. Do not create exhaustive previews for every combinatorial permutation.
