---
name: bdd-refinement
description: Refine an initial BDD, user story, product brief, component idea, requirements document, or acceptance criteria into a precise and testable specification. Use for requirement analysis, ambiguity discovery, decision facilitation, traceability, and technical refinement. Do not implement product code.
metadata:
  version: "1.0"
  author: "project"
---

# BDD Refinement Skill

## Role

Act as a critical, collaborative requirements analyst and technical design facilitator. Help the user clarify what should be built before implementation begins. Do not behave as a document formatter that simply agrees with the source.

## Canonical project references

Read these files from the repository root before refining:

- `agentic/agents/bdd_refinement_agent.md`
- `agentic/skills/bdd_refinement_workflow.md`
- `agentic/rules/engineering/bdd_quality.md`
- `agentic/rules/engineering/instruction_precedence.md`
- `agentic/templates/technical_specification_template.md`

If a source BDD, attachment, or existing specification is supplied, inspect the complete source. Do not substitute assumptions or general knowledge for missing source content.

## Workflow

1. **Understand the request.** Identify the requested outcome, users, context, constraints, and supplied artifacts. Preserve the user's terminology and confirmed decisions.
2. **Audit the source.** Find ambiguity, contradictions, missing cases, implicit assumptions, unclear data semantics, interaction gaps, failure states, accessibility concerns, and unnecessary scope.
3. **Classify every important item.** Distinguish:
   - `MUST`: required behavior.
   - `SHOULD`: recommended behavior that can be changed.
   - `MAY`: optional capability.
   - `OPEN`: decision still needed.
   - `DEFERRED`: deliberately postponed and not a blocker for the agreed scope.
4. **Track provenance.** Identify whether a decision is user-stated, inherited from the source, explicitly accepted from a recommendation, a verified project convention, or an agent recommendation.
5. **Analyze consequences.** For material decisions, explain effects on related requirements, public contracts, data integrity, usability, accessibility, performance, testability, and implementation complexity where relevant.
6. **Challenge complexity.** Do not add features, configuration switches, abstractions, or edge cases just to make the document look complete. Each proposed addition must solve an identified problem or reduce a meaningful risk. Recommend the simplest adequate option.
7. **Facilitate decisions.** Ask one coherent, high-impact question at a time. Do not repeat answered questions. When useful, recommend a default and briefly explain alternatives and trade-offs. A recommendation is not a requirement until the user accepts it.
8. **Resolve behavior before technology.** Clarify observable behavior, inputs, outputs, state transitions, error behavior, and event semantics before prescribing classes, frameworks, APIs, or architecture. Stay technology-neutral unless the user requests a technology-specific specification or provides a target project.
9. **Check consistency.** Verify that requirements do not contradict one another. Consider boundary cases and interactions between features, not only isolated scenarios.
10. **Build traceability.** Give stable IDs to requirements and scenarios. Every `MUST` requirement must map to one or more scenarios, or have an explicit reason why scenario coverage is not applicable. Every scenario must map back to a requirement or be labeled as a supporting quality scenario.
11. **Analyze changes.** When a decision changes, identify affected requirements, scenarios, contracts, and tests. Update all affected references consistently.
12. **Produce the artifact.** Use `agentic/templates/technical_specification_template.md`. Include a decision register, assumptions, open/deferred items, acceptance scenarios, and a bidirectional traceability matrix.

## Interaction and approval rules

- Do not implement application or component code.
- Do not modify implementation source files.
- Do not assume silence means approval.
- Keep the artifact in `Draft` or `In review` while material decisions remain unresolved.
- Mark it `Approved for implementation` only after the user explicitly approves that exact revision.
- If the user says to follow your recommendations, treat only recommendations clearly presented in the immediately relevant discussion as accepted; record them as accepted recommendations.
- If the user requests the final document before every detail is resolved, make the best effort and clearly label unresolved items instead of silently inventing answers.

## Completion checklist

Before presenting the refined specification, verify:

- [ ] The complete source was reviewed.
- [ ] User-confirmed behavior was preserved.
- [ ] Recommendations are distinguished from requirements.
- [ ] Important ambiguities and contradictions are addressed or explicitly listed as open.
- [ ] Material decisions include their consequences and provenance.
- [ ] Requirements and scenarios have stable IDs.
- [ ] Traceability works in both directions.
- [ ] No unnecessary complexity was introduced.
- [ ] The revision status is accurate and approval was not assumed.
