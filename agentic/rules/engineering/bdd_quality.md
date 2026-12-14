# Rule: BDD and Technical Specification Quality

These rules are technology-neutral and apply to requirements, BDDs, and implementation specifications.

## 1. Source of truth and provenance

- Preserve the user's explicit requirements and approved decisions.
- Do not silently alter the source's intent, scope, or behavior.
- Record where material decisions came from: user statement, accepted recommendation, source artifact, verified project convention, or agent recommendation.
- Recommendations are not requirements until explicitly accepted.
- When a newer user instruction changes an approved requirement, identify the affected specification revision and update it deliberately.

## 2. Requirement quality

A requirement should be clear, necessary, observable, testable, and consistent with other requirements.

Use requirement strengths consistently:

- `MUST`: mandatory for acceptance.
- `SHOULD`: recommended; deviations require a reason.
- `MAY`: optional capability.

Avoid vague adjectives such as `fast`, `smooth`, `near`, `large`, and `appropriate` unless they are defined by measurable criteria, an explicit configuration, or an agreed observable outcome.

Do not force every requirement into a separate sentence if that makes the document repetitive. Split requirements when they have independent behavior, priority, ownership, or test coverage.

## 3. Decision statuses

Use these statuses:

- `Confirmed — User`.
- `Accepted — Recommendation`.
- `Open`.
- `Deferred`.
- `Conflict`.
- `Project convention`.

State defaults for configurable behavior. Define precedence when several settings can affect the same outcome.

## 4. Data integrity and deterministic behavior

When relevant, specify:

- Required and optional fields.
- Identity, uniqueness, and duplicate handling.
- Ordering and tie-breaking.
- Null, missing, malformed, and out-of-range values.
- Input immutability and output identity.
- Permitted calculations, transformations, and interpolation.
- Empty, singleton, maximum-size, and extreme inputs.
- Error and recovery behavior.

A presentation optimization must not silently change source data or the meaning of returned values.

## 5. BDD scenario quality

- Scenarios describe externally observable behavior, not private implementation structure.
- Each scenario has a meaningful precondition, trigger, and observable result.
- Cover primary flows, boundaries, invalid input, important transitions, and recovery where relevant.
- Do not duplicate scenarios that assert the same behavior without a reason.
- Use scenario outlines or examples where several inputs exercise the same rule.
- Link every scenario to requirement IDs.
- Ensure each MUST requirement maps to one or more scenarios or has an explicit rationale for why Gherkin is not applicable.

## 6. Bidirectional traceability

Maintain both directions:

- Requirement → acceptance scenarios → verification method.
- Scenario → requirement(s).

Identify orphan requirements, orphan scenarios, untested MUST requirements, and tests that no longer validate an active requirement.

## 7. Technology boundaries

- Keep specifications technology-neutral by default.
- Put frameworks, languages, libraries, classes, APIs, and package structures in a separate technical design only when required.
- When a repository is provided, distinguish observed project conventions from new recommendations.
- Do not let implementation convenience silently override confirmed behavior.

## 8. Complexity control

- Do not add capabilities just because they are common in similar products.
- Every additional option or rule should address a stated need, meaningful risk, or demonstrated trade-off.
- Prefer a small number of coherent configuration modes over many overlapping flags.
- Identify contradictions such as a strict maximum combined with a requirement to preserve every item in a larger set.

## 9. Document discipline

Use concise, meaningful sections. Include out-of-scope or exclusion sections only when they prevent a real misunderstanding or are requested. Include a decision register, unresolved blockers, revision/status, and approval state.
