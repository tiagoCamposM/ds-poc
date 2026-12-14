---
name: android-ds-component
description: Create, implement, or modify a reusable Android Design System component. Use when the requested deliverable is a UI component or design-system primitive, including its public API, visual states, interactions, accessibility, previews, and tests. Do not use for a complete business feature unless requested.
metadata:
  version: "1.0"
  author: "project"
---

# Android Design System Component Skill

## Canonical project references

Read the relevant files from the repository root:

- `agentic/agents/android_feature_developer_agent.md`
- `agentic/skills/android_ds_component.md`
- `agentic/rules/engineering/general.md`
- `agentic/rules/engineering/instruction_precedence.md`
- `agentic/rules/android/general.md`
- `agentic/rules/android/ui.md`
- `agentic/rules/android/testing.md`
- `agentic/project/project_profile.md`, only if it exists and contains verified project facts.

Read the approved specification and its referenced decisions before coding.

## Workflow

1. Confirm the exact approved specification revision and requested scope.
2. Inspect the existing Design System module, component conventions, tokens, public APIs, state contracts, accessibility patterns, previews, and tests.
3. Identify reusable components and dependencies before designing new ones.
4. Propose a concise implementation plan mapped to requirement IDs. Do not add a feature module, navigation, repository, demo screen, or app integration unless requested or needed for the accepted scope.
5. Keep the reusable component independent of feature ViewModels, repositories, networking, persistence, and domain-specific business rules.
6. Implement generic presentation behavior that belongs to the component. Examples include layout, formatting for display, geometry, chart scaling, deterministic sampling, hit-testing, and mapping selection to original source data.
7. Follow existing state-hoisting, event, token, theme, localization, naming, and accessibility conventions.
8. Expose only public configuration and events justified by the approved requirements or established project conventions.
9. Test pure deterministic processing separately where practical; test rendering and interactions using the project's existing UI test approach.
10. Validate requirement coverage and report the actual build/test commands and results.

## Design System boundaries

- No business-specific calculations or domain policies inside the reusable component.
- No repository, API, persistence, or navigation responsibility inside the component.
- Do not mistake generic visualization algorithms for business logic.
- Preserve source-data identity when interactions must return original items.
- Do not expose internal rendering structures through the public API.
- Do not create demo or consumer integration unless included in the task.

## Done means

- Required behavior is implemented and mapped to requirement IDs.
- Public API and configuration are usable by a consumer.
- Relevant states and accessibility behavior are covered.
- Tests and validation are reported accurately.
- Deviations and deferred requirements are explicit.
