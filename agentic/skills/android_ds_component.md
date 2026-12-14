# Skill: Android Design System Component

Use this skill only when the user requests a reusable Android Design System component or changes to one.

## 1. Inspect before implementation

- Inspect existing Design System modules, tokens, components, state contracts, interaction patterns, accessibility conventions, previews, and tests.
- Reuse existing APIs and dependencies when suitable.
- Check the approved specification and project profile before deciding the public component contract.

## 2. Component boundary

- Keep the reusable component independent of feature ViewModels, repositories, networking, persistence, and domain-specific business rules.
- Generic presentation behavior required by the component is allowed, including formatting for display, geometry, chart scaling, sampling, hit-testing, and selection mapping.
- Keep data transformations deterministic and independently testable where practical.
- Expose only configuration and events that are justified by the approved requirements or established Design System conventions.
- Do not create a feature module, demo screen, navigation entry, or app integration unless requested.

## 3. State and interaction

- Follow the project's state-hoisting and intent/callback conventions.
- Keep durable consumer-controlled state separate from internal transient interaction state where appropriate.
- Do not expose internal implementation details through the public API.
- Preserve original data identity when the specification requires source values to be returned.

## 4. Visual quality and accessibility

- Use existing Design System tokens.
- Support relevant states and configuration variants.
- Provide meaningful accessibility semantics for interactive and non-textual elements.
- Ensure essential meaning is not communicated by color alone.
- Respect relevant platform preferences such as reduced motion when required.

## 5. Validation

- Test deterministic algorithms independently where practical.
- Test component rendering and interaction using project-supported UI test facilities.
- Provide representative previews for meaningful states, not every combinatorial combination.
- Verify the public contract against the approved requirement and scenario IDs.
