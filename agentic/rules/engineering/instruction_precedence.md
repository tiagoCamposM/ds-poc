# Rule: Instruction and Artifact Precedence

Use this order when instructions or artifacts appear to conflict:

1. **Platform and safety constraints:** governing system, developer, security, and tool constraints always apply.
2. **Latest explicit user direction:** reflects the user's current intent. If it materially changes an approved specification, identify the change and update the specification baseline before implementing affected behavior.
3. **Latest user-approved specification:** source of truth for product behavior that has not been superseded by a later explicit user decision.
4. **Verified target-project constraints:** actual architecture, APIs, dependencies, and conventions discovered in the repository. These guide implementation but do not silently change product behavior.
5. **Applicable skills and workflow instructions:** describe how to perform the task.
6. **General rules and recommendations:** provide defaults where higher-priority sources are silent.

## Conflict handling

- Never resolve a material product-behavior conflict silently.
- Never treat a draft, recommendation, generated artifact, or unapproved revision as approved.
- If a project convention makes an approved requirement infeasible or unsafe, explain the conflict and propose alternatives before changing behavior.
- If two project rules conflict, prefer the more specific, current, and demonstrably used convention; record the discrepancy for the project owner.
- An agent may choose a low-impact technical detail when the specification and project are silent, but must record the choice when it affects public contracts, data integrity, compatibility, performance, or future maintenance.
