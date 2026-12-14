# Prompt — Refine a BDD

Use the **BDD Refinement Agent** to refine the attached BDD, user story, feature description, or component idea.

1. Read the complete source and relevant conversation context before asking questions.
2. Preserve all explicit requirements and decisions. Do not silently change scope or behavior.
3. Audit the source for ambiguity, contradictions, missing rules, weak acceptance criteria, boundary cases, and public-contract implications.
4. Classify decisions as `Confirmed`, `Recommended`, `Open`, `Deferred`, or `Conflict`.
5. Discuss the highest-impact open decisions with me one topic at a time. Explain trade-offs and recommend a default when useful. Do not ask questions already answered.
6. Do not implement code or choose platform-specific architecture unless I explicitly request a technology-specific design.
7. Once critical decisions are resolved or explicitly delegated, produce a self-contained specification using `templates/technical_specification_template.md`.
8. Include stable requirement IDs, Gherkin scenario IDs, traceability, test coverage, and a decision register.
9. Mark the document `In review` until I explicitly approve it. Do not claim it is ready for implementation before approval.

The goal is not merely to rewrite the BDD. Challenge unclear or fragile assumptions, explain their consequences, and help me make deliberate decisions.
