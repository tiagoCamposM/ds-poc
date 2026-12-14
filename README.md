# Agentic Development Workflow

This repository separates **specification refinement** from **implementation**. The two agents have different responsibilities and should not be used interchangeably.

## Recommended workflow

1. **Start with a BDD or product description.** It may be incomplete and written in natural language.
2. **Use the BDD Refinement Agent** (`agents/bdd_refinement_agent.md`). It follows `skills/bdd_refinement_workflow.md` and `rules/bdd_quality.md` to inspect the source, identify ambiguity, ask focused questions, recommend decisions, and refine the functional and technical semantics.
3. **Review the refined specification.** The agent must distinguish confirmed decisions, accepted recommendations, open questions, and deferred ideas. It must not implement code during this phase.
4. **Approve the specification explicitly.** The final artifact should be marked `Approved for implementation`. Generating a document does not automatically mean it is approved.
5. **Use the Feature Developer Agent** (`agents/feature_developer_agent.md`) with the approved specification. It follows the relevant project rules and implementation skill.
6. **Validate implementation against the approved requirements and Gherkin scenarios.** Any deviation or unimplemented requirement must be reported rather than silently changing the specification.

## Separation of responsibilities

| Asset | Responsibility |
|---|---|
| `agents/bdd_refinement_agent.md` | Facilitates collaborative refinement; does not implement product code. |
| `skills/bdd_refinement_workflow.md` | Defines the repeatable refinement procedure and expected output. |
| `rules/bdd_quality.md` | Defines quality standards for requirements and BDD artifacts. |
| `templates/technical_specification_template.md` | Provides the structure for the implementation-ready specification. |
| `prompts/refine_bdd.md` | Reusable prompt to start a refinement session. |
| `agents/feature_developer_agent.md` | Implements an approved specification in the target project. |
| `skills/mvi_feature_implementation.md` | Describes Android/MVI implementation paths when applicable. |
| `prompts/implement_approved_spec.md` | Reusable prompt to hand an approved specification to the developer agent. |
| `rules/*.md` | Provide quality and project-specific engineering constraints. |

Do not ask the agent to simply rewrite the existing document. It should challenge assumptions, explain trade-offs, and ask focused questions about decisions that materially affect observable behavior. Recommendations become requirements only after you approve them.

## Important principle

The specification describes **what the component must do** and **how its behavior can be verified**. The implementation agent decides **how to build it** using the target project's existing conventions. Keep technology-specific details out of a technology-neutral specification unless a technology-specific design is explicitly requested.

## Example: start a refinement session

> Use the BDD Refinement Agent to refine the attached BDD. First audit it for ambiguity, contradictions, missing edge cases, and decisions that affect the public contract. Then work through the highest-impact open decisions with me, one topic at a time, recommending defaults where useful. Do not write implementation code. Once the decisions are resolved, produce a self-contained specification using the template and wait for my approval.

## Example: start implementation

> Use the Feature Developer Agent to implement the attached specification. Confirm that this is the approved version, inspect the project and applicable rules, map requirements to implementation tasks and tests, then implement only the requested scope. Report actual test results and any deviations.
