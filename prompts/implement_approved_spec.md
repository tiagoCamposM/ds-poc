# Prompt — Implement an Approved Specification

Use the **Feature Developer Agent** to implement the attached specification in the current project.

1. Verify that the specification is marked `Approved for implementation`, or that I explicitly authorize implementation of this exact version.
2. If it is still a draft or has material contradictions, do not start coding. Identify the blockers and recommend returning to the BDD Refinement Agent.
3. Inspect the repository, existing architecture, dependencies, reusable components, and applicable `agentic/rules/` and `agentic/skills/` files.
4. Treat the approved requirements and acceptance scenarios as the source of truth. Do not invent product behavior.
5. Create a requirement-to-implementation and requirement-to-test checklist before making substantial changes.
6. Implement only the requested scope. Do not automatically create a demo feature, navigation, or app integration unless requested.
7. Add and run appropriate tests. Report commands and actual results; do not claim tests passed if they were not run.
8. Report changed files, requirement coverage, test results, deviations, and unresolved items.

When a project convention conflicts with the specification, explain the conflict before changing the specified behavior.
