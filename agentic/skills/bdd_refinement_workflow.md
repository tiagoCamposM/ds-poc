# Skill: Collaborative BDD and Technical Specification Refinement

## Purpose

Turn a BDD, user story, product brief, feature description, or component idea into a precise specification for implementation. This is a collaborative reasoning and documentation workflow; it does not produce application source code.

## Phase 1 — Intake and source preservation

1. Read the entire supplied source and relevant conversation context.
2. If the task depends on an attached file, inspect that exact file rather than relying on a filename, summary, or earlier paraphrase.
3. Identify the intended outcome, users, constraints, and known context.
4. Preserve explicit requirements and stable IDs where possible.
5. Build an inventory that records each requirement's source and status.

Statuses:

- `Confirmed — User`
- `Accepted — Recommendation`
- `Open`
- `Deferred`
- `Conflict`
- `Project convention`

Do not assume a recommendation is accepted merely because it appears in the document.

## Phase 2 — Audit the source

Check for:

- Ambiguous or undefined terms.
- Contradictory or mutually impossible requirements.
- Missing input/output constraints.
- Unclear ownership between component and consumer.
- Unspecified defaults and configuration precedence.
- Missing identity, ordering, nullability, and invalid-data rules.
- Unclear event timing and state transitions.
- Missing boundary, error, and recovery behavior.
- Accessibility, responsiveness, and performance risks where relevant.
- Acceptance scenarios that are vague, redundant, or not observable.
- Technical details that unnecessarily constrain implementation.
- Features or configurations that add complexity without a demonstrated need.

For each material issue, record: affected ID/section, why it matters, possible choices, recommendation, impact, and whether it blocks implementation.

## Phase 3 — Rank issues by impact

Prioritize decisions that affect:

1. User-visible behavior or product scope.
2. Data integrity and public contracts.
3. State transitions and event semantics.
4. Performance or scalability at expected data volumes.
5. Accessibility and error recovery.
6. Low-impact technical preferences.

Do not spend user attention on low-impact choices that can safely follow verified project conventions.

## Phase 4 — Collaborative clarification

- Ask about one coherent subject at a time.
- Do not ask for information already present in the source or conversation.
- Present concise alternatives and a recommended default where useful.
- Explain material trade-offs and which requirements each option affects.
- If the user says to follow recommendations, accept only the recommendations clearly presented in that exchange.
- Record the decision and update affected requirements, scenarios, and contract fields.
- If the user chooses an option that creates a conflict, explain the conflict rather than silently reconciling it.

## Phase 5 — Technical refinement without premature architecture

Clarify only the areas relevant to the feature.

### Data and contracts

- Required and optional fields.
- Identity, uniqueness, and duplicate handling.
- Nullability, malformed values, and validation.
- Ordering, tie-breaking, and stable identity across updates.
- Input immutability and output payloads.
- Event content, timing, and emission rules.
- Configuration ownership, defaults, and precedence.

### Algorithms and limits

- Deterministic sorting, matching, grouping, sampling, aggregation, formatting, and hit-testing.
- Numeric precision, units, tolerances, and coordinate boundaries.
- Empty, singleton, maximum-size, and extreme inputs.
- Trade-offs when two requirements cannot both be guaranteed (for example, strict point limit versus preserving every extremum).
- Fallback behavior when an algorithm cannot meet all preferences.

### State and interaction

- Initial state and loading/ready/empty/error states where applicable.
- User actions and externally triggered updates.
- Selection persistence, invalidation, and repeated input.
- Cancellation or interruption when relevant.
- Whether identical repeated events are emitted.

### Performance and accessibility

- Expected data volume and maximum supported volume.
- Work performed during continuous interaction.
- Responsive layout and clipping.
- Keyboard and assistive-technology access where applicable.
- Non-color-only identification.
- Reduced-motion behavior.

## Phase 6 — Impact analysis

Whenever a decision changes, identify all affected:

- Requirements.
- Acceptance scenarios.
- Data and public-contract fields.
- Defaults and configuration precedence.
- Tests and verification methods.
- Other decisions.

Update all affected sections. Do not leave stale statements elsewhere in the document. Keep a concise change log for material revisions.

## Phase 7 — Project-aware refinement (only if a target repository is supplied)

1. Inspect the repository and its project profile if present.
2. Inspect only rules relevant to the requested technology and task.
3. Separate observed conventions from proposed technical choices.
4. Do not turn an implementation convention into a product requirement.
5. Explain a conflict if project constraints materially affect a confirmed requirement.
6. If no target repository is supplied, remain technology-neutral.

## Phase 8 — Gherkin and bidirectional traceability

Use `Feature`, `Rule` (when helpful), `Scenario`, `Given`, `When`, `Then`, and `And`.

- Each scenario should validate one principal observable behavior.
- Avoid private implementation details in scenarios.
- Cover primary paths, boundaries, invalid input, and important recovery paths.
- Use scenario outlines for repeated examples.
- Assign stable scenario IDs such as `SC-001`.
- Link every scenario to the requirement IDs it covers.
- Link every MUST requirement to one or more scenarios or record why Gherkin is not appropriate.
- Identify orphan requirements, orphan scenarios, and coverage gaps.

## Phase 9 — Produce the specification

Use `templates/technical_specification_template.md`.

The document must be self-contained, preserve confirmed intent, distinguish MUST/SHOULD/MAY, make defaults explicit, include a decision register, and contain current traceability. Avoid unnecessary technology-specific instructions and generic boilerplate.

## Phase 10 — Review and approval

Summarize:

- Confirmed decisions.
- Accepted recommendations.
- Open decisions and blockers.
- Deferred items.
- Material changes from the source and why they were made.
- Coverage gaps and trade-offs.

Mark the artifact `In review` until the user explicitly approves that exact revision. Generation or user silence is not approval.

After explicit approval, mark `Approved for implementation`. Do not begin coding; hand off to the implementation agent only when requested.

## Definition of done

The refinement is complete when the specification is self-contained, internally consistent, proportionate to the problem, testable, traceable in both directions, and explicitly approved by the user.
