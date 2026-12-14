# Rule: General Engineering Principles

## Applicability

These principles apply across software projects unless a more specific, verified project convention or explicit task requirement applies. They are guidance for sound engineering, not a mandate to use a particular architecture or technology.

## Core principles

- **Solve the stated problem.** Prefer the smallest design that satisfies the requirements with appropriate quality.
- **Avoid speculative abstraction.** Do not create a generic framework, interface, layer, or extension point without a concrete use case.
- **Prefer cohesion.** Group code by responsibility and keep related behavior together. Split files or modules when it improves comprehension, ownership, reuse, or testability—not to satisfy an arbitrary line count.
- **Make data flow explicit.** Avoid hidden mutation and unclear ownership of state.
- **Preserve source data.** Presentation transformations, sorting, sampling, formatting, and caching must not silently change the meaning of source data or the values returned to consumers.
- **Handle failure intentionally.** Distinguish expected operational failures from programming defects. Do not silently swallow unexpected failures.
- **Respect cancellation.** In asynchronous workflows, cancellation must remain distinguishable from ordinary failure.
- **Prefer deterministic behavior.** Algorithms should define tie-breaking, ordering, boundary, and fallback behavior when those details affect observable results.
- **Use dependencies deliberately.** Prefer existing project capabilities. Add a dependency only when its benefits justify its cost and maintenance impact.
- **Name for clarity.** Prefer descriptive identifiers. Short names are acceptable for conventional mathematical symbols, indexes, and tightly scoped lambdas when they improve readability.
- **Avoid magic values where they carry meaning.** Extract domain thresholds, policy values, and reusable configuration. A one-off obvious literal does not need a constant solely to eliminate a number from the code.
- **Document decisions, not the obvious.** Comments should explain intent, constraints, or non-obvious trade-offs rather than restating code.

## Architecture

- Do not impose Clean Architecture, MVI, MVVM, repositories, use cases, or other patterns unless required by the project or the problem.
- Introduce a layer when it has a clear responsibility, boundary, or testing/reuse benefit.
- A class named `BusinessLogic`, `UseCase`, `Interactor`, `Manager`, or `Helper` is not required merely to wrap one trivial operation.
- Keep domain rules separate from generic presentation and formatting logic.
- Reuse established project conventions when they are coherent and relevant.

## Quality trade-offs

When recommending a design, explain material trade-offs in complexity, maintainability, performance, testability, and extensibility. Do not optimize for hypothetical future requirements at the expense of the current need.
