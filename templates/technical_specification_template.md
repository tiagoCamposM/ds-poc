# Technical Specification — [Component or Feature]

**Version:** [x.y]  
**Status:** Draft / In review / Approved for implementation  
**Source:** [BDD, user story, or product brief]

## 1. Purpose

Describe the problem, expected outcome, and intended users of the component or feature.

## 2. Terminology

| Term | Definition |
|---|---|
| [Term] | [Meaning] |

## 3. Functional requirements

### FR-001 — [Requirement title]

**Priority:** MUST / SHOULD / MAY  
**Description:** [Observable requirement.]  
**Default:** [Default behavior, if configurable.]  
**Configuration:** [Relevant consumer-controlled options.]  
**Notes:** [Constraints or clarifications.]

## 4. Data concepts and constraints

Describe conceptual inputs, outputs, fields, types, identity, nullability, validation, ordering, and data-integrity rules. Do not prescribe implementation classes unless explicitly required.

## 5. Interaction and state transitions

Describe initial state, user interactions, externally triggered updates, selection behavior, state transitions, event timing, and recovery behavior.

## 6. Configuration and consumer contract

| Configuration or event | Meaning | Default / payload | Status |
|---|---|---|---|
| [Name] | [Description] | [Value] | Confirmed / Open |

## 7. Algorithms and deterministic behavior

Describe any required calculations, matching, sorting, sampling, hit-testing, formatting, or tie-breaking rules. Include boundary behavior and precision expectations where material.

## 8. Error and edge-case behavior

| Condition | Expected behavior | Configurable? |
|---|---|---|
| [Condition] | [Behavior] | Yes / No |

## 9. Accessibility, responsiveness, and performance

Include only requirements relevant to this component. Define measurable expectations where possible.

## 10. BDD acceptance scenarios

### Feature: [Capability]

#### Scenario: [Observable behavior]

**Covers:** FR-001, FR-002

Given [precondition]  
When [action or trigger]  
Then [observable result]  
And [additional result]

## 11. Traceability and test coverage

| Requirement | Acceptance scenario(s) | Additional test type | Status |
|---|---|---|---|
| FR-001 | SC-001 | Unit / integration / visual / accessibility | Covered / Gap |

## 12. Decision register

| ID | Decision | Status | Rationale / owner |
|---|---|---|---|
| DEC-001 | [Decision] | Confirmed / Recommended / Open / Deferred | [Rationale] |

## 13. Implementation handoff

Summarize implementation constraints that are confirmed, project-specific conventions (if a project was inspected), and unresolved blockers. Do not prescribe low-level implementation details unless necessary.

## 14. Acceptance checklist

- [ ] All MUST requirements are covered by acceptance scenarios.
- [ ] Important edge cases are covered.
- [ ] Data integrity rules are explicit.
- [ ] Defaults and configuration precedence are explicit.
- [ ] No unresolved blocker remains.
- [ ] User approval has been recorded.
