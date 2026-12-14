# Rule: BDD and Technical Specification Quality

These rules apply to requirements, BDDs, and implementation specifications. They are technology-neutral unless a target project is explicitly part of the task.

## 1. Source of truth

- The user's explicit requirements and approved decisions are authoritative.
- Preserve the intent and behavior of the source BDD.
- Do not silently convert recommendations into requirements.
- Record unresolved decisions instead of inventing answers.
- Keep requirement identifiers stable when revising an existing specification.

## 2. Requirement quality

Every requirement should be:

- **Clear:** one reasonable interpretation.
- **Observable:** its result can be seen or measured.
- **Testable:** a test can establish whether it passes.
- **Necessary:** it contributes to the requested outcome.
- **Consistent:** it does not contradict another requirement.

Prefer precise language such as `must`, `must not`, `should`, and `may`. Use them consistently:

- `MUST`: mandatory acceptance requirement.
- `SHOULD`: recommended behavior that may be changed with an explicit reason.
- `MAY`: optional capability.

Avoid unqualified terms such as "fast", "smooth", "intuitive", "near", "large", and "appropriate". Define a measurable threshold, configurable parameter, or observable rule.

## 3. Decisions and defaults

- Every behavior that materially affects the user or data must have an explicit rule or an open decision.
- State the default when a setting is configurable.
- Define precedence when multiple settings can affect the same behavior.
- Distinguish user-confirmed decisions from agent recommendations.
- Do not add features simply because they are common in similar components.

## 4. Data integrity

When relevant, define:

- Required and optional fields.
- Identity, uniqueness, and duplicate handling.
- Ordering and tie-breaking.
- Null, missing, malformed, and out-of-range values.
- Whether transformations preserve references to original data.
- Whether any calculation or interpolation is permitted.
- Behavior for empty, singleton, and maximum-size inputs.

Do not allow a presentation optimization to silently change the source data or the meaning of returned values.

## 5. BDD quality

- Scenarios describe externally observable behavior, not internal code structure.
- Each scenario should have a clear precondition, trigger, and expected result.
- Cover normal paths, boundaries, invalid input, recovery, and important state transitions.
- Avoid scenarios that merely restate a requirement without defining an observable outcome.
- Link scenarios to requirement IDs for traceability.

## 6. Technology boundaries

- Keep specifications technology-neutral by default.
- Put framework, language, package, class, and library choices in a separate technical design only when required.
- When a repository is provided, distinguish existing project constraints from proposed design decisions.
- Do not let implementation convenience override confirmed behavior.

## 7. Document discipline

- Prefer concise, meaningful sections over repetitive boilerplate.
- Include a scope or exclusion section only when it prevents a real misunderstanding or the user requests it.
- Do not include platform or architecture claims that do not affect the requested component.
- Include a decision register and identify blockers to implementation.
