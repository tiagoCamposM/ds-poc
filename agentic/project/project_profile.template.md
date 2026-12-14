# Project Profile

> Copy this template into the target repository as `project_profile.md`. Fill it with verified facts. Use `Unknown` when information has not been confirmed. Do not keep generic examples as if they were project facts.

## 1. Project identity

- **Project name:** [Name]
- **Purpose:** [What the product/application does]
- **Primary platforms:** [Android / iOS / Web / Backend / other]
- **Repository/module scope:** [Relevant modules or paths]
- **Maintainers/owners:** [Optional]

## 2. Technology baseline

- **Languages:** [Verified versions]
- **Frameworks/UI toolkit:** [Verified versions]
- **Build system:** [Verified versions]
- **Minimum supported platform:** [If relevant]
- **Important constraints:** [Compatibility, build, runtime, or deployment constraints]

## 3. Architecture and boundaries

- **Architecture patterns in use:** [Observed patterns]
- **Module organization:** [Observed structure]
- **Dependency injection:** [Tool and conventions]
- **Data access:** [Repositories, clients, persistence, etc.]
- **Navigation/integration:** [Observed conventions]
- **Layer ownership:** [Which layer owns business rules, mapping, presentation, etc.]

## 4. UI and Design System

- **Design System location:** [Path/module]
- **State and interaction conventions:** [Observed contracts]
- **Theme and token sources:** [Colors, typography, spacing, shapes]
- **Component conventions:** [Naming, previews, accessibility]
- **Localization:** [Resource and formatting approach]

## 5. Concurrency and lifecycle

- **Async primitives:** [Coroutines, Flow, callbacks, other]
- **Dispatcher ownership:** [Observed convention]
- **Cancellation rules:** [Observed convention]
- **Lifecycle/event collection:** [Observed convention]

## 6. Testing and quality

- **Unit test framework:** [Name/version]
- **UI/integration test framework:** [Name/version]
- **Flow/coroutine testing:** [Tools, if any]
- **Static analysis/formatting:** [Tools]
- **Build/test commands:** [Verified commands]
- **Known test constraints:** [Environment, emulator, CI]

## 7. Dependencies and reusable capabilities

- **Relevant existing libraries:** [Only those verified]
- **Existing reusable components/services:** [Names and paths]
- **Dependencies to avoid or constraints:** [If known]

## 8. Project-specific rules

List only conventions that are actually used or explicitly approved by the project owner.

- [Rule 1]
- [Rule 2]

## 9. Unknowns and verification notes

| Topic | Status | How to verify / owner |
|---|---|---|
| [Topic] | Unknown / Verified | [Path, command, or person] |

## 10. Profile maintenance

- **Last verified:** [YYYY-MM-DD]
- **Verified against revision/branch:** [Reference]
- **Maintainer:** [Optional]

Update this profile when the technology baseline, architecture, testing approach, or major conventions change. Agents must not assume this profile is current without checking obvious repository changes.
