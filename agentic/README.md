# Agentic Development Workflow

This workspace separates **requirements refinement** from **platform-specific implementation**. It uses two agents deliberately: one helps define what should be built; the other implements an approved specification in a concrete project.

## 1. Recommended workflow

1. Start with a BDD, user story, product brief, component idea, or an existing specification.
2. Use `agents/bdd_refinement_agent.md` with `skills/bdd_refinement_workflow.md` and `rules/engineering/bdd_quality.md`.
3. The refinement agent inspects the complete source, preserves confirmed behavior, identifies ambiguity and conflicts, explains consequences, and asks focused questions.
4. The agent produces a self-contained technical specification with stable requirement and scenario IDs, a decision register, and traceability.
5. Review the artifact. Only an explicit user approval changes its status to `Approved for implementation`.
6. For Android work, use `agents/android_feature_developer_agent.md`. The agent inspects the target repository, reads its `project_profile.md` if present, and applies only relevant Android rules and skills.
7. Implement only the approved scope. Map requirements to code and tests, run appropriate validation, and report actual results and deviations.

The BDD Refinement Agent does not implement product code. The Android Feature Developer does not silently redefine approved product behavior.

## 2. Directory map

```text
agentic/
├── README.md
├── agents/
│   ├── bdd_refinement_agent.md
│   └── android_feature_developer_agent.md
├── skills/
│   ├── bdd_refinement_workflow.md
│   ├── android_ds_component.md
│   └── android_mvi_feature_implementation.md
├── rules/
│   ├── engineering/
│   │   ├── general.md
│   │   ├── bdd_quality.md
│   │   └── instruction_precedence.md
│   └── android/
│       ├── general.md
│       ├── ui.md
│       ├── viewmodel.md
│       └── testing.md
├── project/
│   └── project_profile.template.md
├── templates/
│   ├── technical_specification_template.md
│   └── decision_record_template.md
└── prompts/
    ├── refine_bdd.md
    └── implement_approved_spec.md
```

## 3. What belongs where?

| Asset | Responsibility |
|---|---|
| Agent | Role, responsibility, boundaries, and completion gates. |
| Skill | Repeatable procedure for a type of work. |
| Rule | Persistent quality constraint or engineering convention. |
| Project profile | Verified facts and conventions about one target repository. |
| Template | Structure for a generated artifact. |
| Prompt | User-facing starting instruction for a task. |

Avoid copying whole rules into multiple files. Keep one canonical definition and reference it from agents and skills. Repetition is acceptable only for critical safety/approval gates that need to remain visible in context.

## 4. Project profile setup

`project/project_profile.template.md` is a template, not a universal project description.

For a concrete repository:

1. Copy it into the target repository using the name `project_profile.md` (or the location agreed by the team).
2. Fill it only with facts confirmed by inspecting the repository or by the project owner.
3. Mark unknown information as `Unknown`; do not let an agent infer it from the folder name or a few files.
4. Keep project-specific rules in the target repository where practical. Do not put local conventions into technology-neutral engineering rules.

The profile is context, not an override for explicit product requirements or safety constraints.

## 5. First pilot: Interactive Line Chart

Use the Interactive Line Chart BDD as the first test of the refinement workflow. The refinement agent should challenge, rather than merely rewrite, decisions about:

- Point identity, sorting, duplicate handling, and missing values.
- Maximum visible point count and deterministic sampling.
- Multiple-series alignment and matching when X values differ.
- Hit-testing, selection, drag behavior, and crosshair persistence.
- Event payloads and identity of returned source points.
- Animation when data changes and reduced-motion behavior.
- Configuration defaults and precedence.
- Accessibility and performance expectations.

For each issue, the agent should explain why it matters and what other requirements it affects. It should not add speculative capabilities just to make the specification appear comprehensive.

## 6. Definition of an approved handoff

A specification is ready for implementation only when:

- Its status is `Approved for implementation`.
- The user has explicitly approved that exact revision.
- No material contradiction or unresolved blocker remains.
- Each MUST requirement has at least one acceptance scenario or an explicit reason why scenario coverage is not applicable.
- Open and deferred decisions are visible and do not block the agreed implementation scope.
- The decision register and traceability matrix are current.

A generated document is not automatically an approved document.

## 7. Prompts

### Start refinement

> Use the BDD Refinement Agent to refine the attached BDD. Read the complete source first. Audit ambiguity, contradictions, missing edge cases, public-contract implications, unnecessary complexity, and affected requirements. Then discuss the highest-impact decisions with me one coherent topic at a time. Explain trade-offs and recommend defaults, but do not turn recommendations into requirements until I approve them. Do not implement code. Produce the specification from the template and wait for my explicit approval.

### Start Android implementation

> Use the Android Feature Developer Agent to implement the attached specification. Verify that this exact revision is approved for implementation. Inspect the repository and its project profile, identify applicable Android rules and skills, map requirements to implementation tasks and tests, then implement only the approved scope. Do not invent product behavior. Run appropriate validation and report actual commands and results, requirement coverage, deviations, and unresolved items.

## 8. Tooling and agent discovery

These Markdown files define the roles and procedures, but their presence alone does not guarantee that every coding environment will discover or activate them automatically. Register or place the agent, skill, and rule files according to the host tool's supported convention. Preserve the separation of responsibilities even if the host requires a different directory layout or metadata format.

## 9. Gemini in Android Studio

For Android Studio Agent Mode, see the repository-root `AGENTS.md` and `README_GEMINI_ANDROID_STUDIO.md`. Skills are packaged under `.agents/skills/`; the detailed canonical documents remain in `agentic/`.

## 10. Core engineering principle

**Do not introduce complexity without identifying the problem it solves.** This applies to agents, classes, layers, modules, dependencies, configuration options, requirements, and tests.
