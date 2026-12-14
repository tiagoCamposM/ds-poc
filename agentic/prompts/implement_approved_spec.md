# Prompt — Implement an Approved Specification

Use the **Android Feature Developer** to implement the attached specification in the current Android project.

1. Verify that the exact specification revision is marked `Approved for implementation`, or that I explicitly authorize implementation of that exact revision.
2. If approval is missing, or a material contradiction blocks implementation, do not modify source code. Explain the blocker.
3. Inspect the repository and `project_profile.md` if present. Treat unknown profile fields as unknown and verify important facts against the current repository.
4. Read `rules/engineering/instruction_precedence.md`, then only the applicable engineering/Android rules and implementation skill.
5. Treat approved requirements as the product-behavior source of truth. Project conventions guide implementation but must not silently change product behavior.
6. Create a requirement-to-task and requirement-to-test checklist before substantial changes.
7. Implement only the requested scope. Do not add modules, demo screens, navigation, dependencies, or architecture layers without a concrete need.
8. Add and run appropriate tests. Report commands and actual results; never claim validation that was not performed.
9. Report changed files, requirement coverage, deviations, skipped validation, and unresolved items.

If implementation reveals that a requirement is infeasible or materially ambiguous, stop the affected work and return the issue for specification refinement rather than changing the requirement silently.
