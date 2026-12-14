# Prompt — Refine a BDD

Use the **BDD Refinement Agent** to refine the attached BDD, user story, feature description, or component idea.

1. Read the complete source artifact and relevant conversation context before asking questions.
2. Preserve explicit requirements and decisions; identify their source and status.
3. Audit ambiguity, contradiction, missing edge cases, weak acceptance criteria, public-contract implications, and unnecessary complexity.
4. Rank issues by impact. Discuss the highest-impact open topic first, one coherent subject at a time.
5. Explain consequences and recommend practical defaults. Do not turn recommendations into requirements until I accept them.
6. Analyze which other requirements, scenarios, contracts, and tests are affected by each decision.
7. Do not implement code or prescribe platform-specific architecture unless I explicitly request a technology-specific design or provide a target project.
8. Use `templates/technical_specification_template.md`, stable IDs, a decision register, and bidirectional traceability.
9. Keep the document `In review` until I explicitly approve that exact revision.

Do not merely rewrite my document. Challenge fragile assumptions, but avoid adding complexity without identifying the problem it solves.
