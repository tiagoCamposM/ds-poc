# Technical Specification — [Component or Feature]

**Version:** [1.0]  
**Status:** Draft / In review / Approved for implementation  
**Source:** [BDD, user story, file, or product brief]  
**Last updated:** [YYYY-MM-DD]  
**Approval:** [Not approved / Approved by user on date]

## 1. Purpose and expected outcome

[Describe the problem, expected outcome, and user-visible capability.]

## 2. Scope and terminology

Include only scope boundaries needed to prevent misunderstanding. Define domain terms and abbreviations.

| Term | Definition |
|---|---|
| [Term] | [Meaning] |

## 3. Assumptions and constraints

| ID | Assumption / constraint | Source | Status |
|---|---|---|---|
| ASM-001 | [Statement] | User / source / project | Confirmed / Open |

## 4. Functional requirements

### FR-001 — [Requirement title]

- **Priority:** MUST / SHOULD / MAY
- **Status:** Confirmed — User / Accepted — Recommendation / Open / Deferred / Project convention
- **Source:** [User statement, source section, or decision ID]
- **Requirement:** [Observable behavior.] 
- **Default:** [Default, if configurable; otherwise N/A]
- **Configuration:** [Relevant consumer-controlled options]
- **Constraints:** [Limits, precedence, or dependencies]

## 5. Data concepts and constraints

Describe conceptual inputs and outputs, required/optional fields, identity, uniqueness, nullability, validation, ordering, immutability, and source-data preservation. Avoid prescribing implementation classes unless required.

## 6. Interaction and state transitions

Describe initial state, user interactions, externally triggered updates, event timing, selection persistence, state transitions, and recovery behavior.

## 7. Configuration and consumer contract

| ID | Configuration / event | Meaning | Default / payload | Priority / status |
|---|---|---|---|---|
| CFG-001 | [Name] | [Description] | [Default] | [MUST/SHOULD/MAY; status] |

Define configuration precedence when settings can affect the same behavior.

## 8. Algorithms and deterministic behavior

Describe required calculations, matching, sorting, sampling, hit-testing, formatting, tie-breaking, precision, units, boundaries, and fallback behavior. Include trade-offs where not all preferences can be satisfied simultaneously.

## 9. Errors, edge cases, and recovery

| ID | Condition | Expected behavior | Configurable? | Verification |
|---|---|---|---|---|
| EDGE-001 | [Condition] | [Behavior] | Yes / No | [Scenario/test] |

## 10. Non-functional requirements

Include only relevant accessibility, responsiveness, performance, reliability, security, localization, and compatibility requirements. Define measurable limits when they matter.

## 11. BDD acceptance scenarios

### Feature: [Capability]

#### SC-001 — [Scenario title]

**Covers:** FR-001, FR-002  
**Priority:** MUST / SHOULD / MAY

Given [precondition]  
When [action or trigger]  
Then [observable result]  
And [additional observable result]

## 12. Bidirectional traceability and test coverage

| Requirement | Scenario(s) | Verification method | Status |
|---|---|---|---|
| FR-001 | SC-001 | Unit / integration / UI / accessibility / manual rationale | Covered / Gap |

| Scenario | Requirement(s) covered | Notes |
|---|---|---|
| SC-001 | FR-001, FR-002 | [Optional] |

Identify orphan requirements, orphan scenarios, and MUST requirements without verification evidence.

## 13. Decision register

| ID | Decision | Status | Source/owner | Rationale and impact |
|---|---|---|---|---|
| DEC-001 | [Decision] | Confirmed — User / Accepted — Recommendation / Open / Deferred / Conflict | [Who/source] | [Why and affected IDs] |

## 14. Open questions and deferred items

| ID | Question / item | Impact | Blocks current scope? |
|---|---|---|---|
| OPEN-001 | [Question] | [Impact] | Yes / No |

## 15. Change and impact log

| Revision | Change | Affected requirements/scenarios/contracts | Reason |
|---|---|---|---|
| 1.0 | Initial draft | — | — |

## 16. Implementation handoff

Summarize confirmed implementation constraints, verified project conventions (if a repository was inspected), and any technical choices deliberately left to the implementation agent. Do not prescribe low-level implementation details without need.

## 17. Acceptance checklist

- [ ] User intent and scope are preserved.
- [ ] All MUST requirements are observable and testable.
- [ ] Defaults and configuration precedence are explicit.
- [ ] Data identity and integrity rules are explicit where relevant.
- [ ] Important boundaries, failures, and recovery paths are covered.
- [ ] Every MUST requirement maps to scenarios or has a rationale.
- [ ] Every scenario maps to at least one requirement.
- [ ] No material contradiction or unresolved blocker remains.
- [ ] Decision statuses and provenance are current.
- [ ] User approval is explicitly recorded before implementation.
