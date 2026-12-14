# Skill: Collaborative BDD and Technical Specification Refinement

## Purpose

Use this skill when the user provides a BDD, user story, product brief, feature description, or component idea and wants to make it precise enough for implementation by a developer or coding agent.

The output is an approved specification, not source code.

## Phase 1 — Intake and source preservation

1. Read the entire supplied artifact and relevant conversation context.
2. Identify the intended component or feature, its users, and the expected outcome.
3. Preserve all explicit requirements and stable identifiers where possible.
4. If the source has no identifiers, assign stable requirement IDs such as `FR-001` and scenario IDs such as `SC-001`.
5. Do not rewrite the artifact immediately. First assess its completeness.

Create an internal requirement inventory with these classifications:

- **Confirmed:** explicitly stated by the user or explicitly approved.
- **Recommended:** a suggested behavior awaiting user approval.
- **Open:** a decision that materially affects behavior or implementation.
- **Deferred:** useful but not required to resolve the current specification.
- **Conflict:** two requirements cannot both be true as written.

## Phase 2 — Specification audit

Inspect the source for:

- Undefined terms and ambiguous wording.
- Contradictory rules.
- Missing input constraints and output expectations.
- Missing default values and configuration precedence.
- Unspecified behavior at boundaries and for invalid data.
- Unclear ownership between component and consumer.
- Missing interaction, cancellation, and state-transition behavior.
- Missing accessibility requirements.
- Performance or scalability risks.
- Acceptance scenarios that cannot be objectively tested.
- Technical details that unnecessarily constrain the implementation.

For each issue, record:

1. The affected requirement or section.
2. Why it is ambiguous or risky.
3. The decision needed.
4. A recommended default, when appropriate.
5. Whether it blocks implementation.

Do not manufacture issues simply to make the specification longer.

## Phase 3 — Collaborative clarification

Discuss the most important unresolved decisions with the user.

### Conversation rules

- Ask about one coherent topic at a time (for example, data semantics, selection, animation, or state handling).
- Prefer a small number of meaningful questions over a long questionnaire.
- Do not ask questions already answered in the conversation or source artifact.
- When there are reasonable alternatives, explain the trade-off briefly and recommend one.
- If the user says to follow the recommendations, treat the recommendations presented in that exchange as confirmed.
- If the user gives a partial answer, update only the affected decisions and retain the others.
- Do not repeatedly ask for approval of low-impact technical details that can safely follow project conventions.
- Do ask when a decision changes observable behavior, public contract, data integrity, or compatibility.

Prioritize clarification in this order:

1. Purpose, scope, and core user outcomes.
2. Inputs, data model, and data validity.
3. Main rendering or processing behavior.
4. User interactions and selection rules.
5. State transitions and lifecycle behavior.
6. Configuration defaults and precedence.
7. Errors, empty states, and recovery.
8. Accessibility and performance.
9. Events and the boundary between component and consumer.
10. Testability and acceptance criteria.

## Phase 4 — Technical refinement

After the observable behavior is sufficiently clear, refine the specification's technical semantics without prematurely choosing implementation classes or frameworks.

Consider the following areas when relevant:

### Data and contracts

- Required and optional fields.
- Identity and uniqueness rules.
- Nullability and invalid values.
- Ordering and deduplication.
- Input immutability and output identity.
- Event payloads and event timing.
- Configuration ownership and defaults.

### Algorithms and boundaries

- Deterministic processing rules.
- Selection and hit-testing criteria.
- Matching or grouping rules.
- Sampling, aggregation, or truncation behavior.
- Numeric edge cases and precision.
- Empty, singleton, and maximum-size inputs.
- Stable behavior when input changes.

### State and interaction

- Initial state.
- Loading, ready, empty, and error states where applicable.
- User-driven transitions.
- External updates.
- Selection persistence and invalidation.
- Cancellation, interruption, and repeated input.
- Event emission rules, including whether repeated identical values emit again.

### Presentation and accessibility

- Configurable visual properties.
- Responsive behavior and clipping.
- Keyboard and assistive-technology access where applicable.
- Non-color-only identification.
- Reduced-motion behavior.
- Text and number formatting responsibilities.

### Performance and reliability

- Expected and maximum data volume.
- Work that must remain responsive during interaction.
- Avoiding unbounded work on every pointer movement.
- Deterministic fallbacks when an optimization cannot be applied.
- Safe handling of malformed or extreme input.

Only include areas that matter to the feature. Do not turn the specification into a generic checklist of irrelevant requirements.

## Phase 5 — Project-aware refinement (only when a target project is supplied)

If the user provides a repository or identifies a concrete codebase:

1. Inspect its architecture, existing components, dependencies, naming, testing approach, and relevant rules.
2. Identify reusable project capabilities before proposing new dependencies or abstractions.
3. Separate requirements from project-specific implementation recommendations.
4. Label project-specific recommendations as such; do not present them as universal behavior requirements.
5. Respect applicable `agentic/rules/` files.
6. If project rules conflict with the requested behavior, explain the conflict and ask for a decision when it materially changes the result.

If no target project is supplied, remain technology-neutral. Do not assume Android simply because Android rules exist in this workspace.

## Phase 6 — Gherkin and traceability

Write acceptance scenarios in clear Gherkin-style language:

- `Feature` describes a cohesive capability.
- `Rule` groups scenarios governed by the same business or functional rule when useful.
- `Scenario` describes one observable outcome.
- `Given` establishes preconditions.
- `When` describes the action or trigger.
- `Then` describes observable results.
- `And` adds conditions or results.

Guidelines:

- Each scenario should validate one principal behavior.
- Avoid implementation details in Gherkin.
- Avoid vague outcomes that cannot be tested.
- Include happy paths, boundary conditions, invalid input, and important transitions.
- Avoid duplicating the same assertion across many scenarios without a reason.
- Link scenarios to requirement IDs, for example `Covers: FR-004, FR-007`.
- Use examples or scenario outlines when multiple inputs exercise the same rule.

## Phase 7 — Produce the refined artifact

Use `agentic/templates/technical_specification_template.md` as the structure.

The final document should:

1. Be self-contained and understandable without the chat history.
2. Preserve all confirmed requirements.
3. Make defaults and configurable behavior explicit.
4. Separate mandatory requirements from optional recommendations.
5. Use stable IDs for requirements and scenarios.
6. Include a decision register.
7. Include a test coverage matrix linking requirements to scenarios.
8. Avoid unnecessary technology-specific implementation instructions.
9. Avoid adding generic sections such as "Out of scope" unless they prevent a real scope misunderstanding or the user requests them.

## Phase 8 — Review and approval

Present the refined specification for user review.

Clearly summarize:

- Important decisions made.
- Recommendations accepted.
- Remaining open decisions.
- Any behavior that changed from the original BDD, with the reason.

Do not mark it approved merely because the document has been generated.

Once the user approves it, mark the artifact `Approved for implementation` and hand it off to the implementation agent when requested.

## Definition of done

The refinement is complete when the artifact is self-contained, internally consistent, testable, traceable, and approved by the user.
