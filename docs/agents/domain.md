# Domain docs

How the engineering skills should consume this repository's domain documentation when exploring the codebase.

## Layout

This is a single-context repository. Domain terminology belongs in `CONTEXT.md` at the repository root, while architectural decisions belong under `docs/adr/`.

The `api`, `common`, `bukkit`, `nms`, and `utils` directories are modules of the same Crates26 product rather than separate domain contexts.

## Before exploring, read these

- **`CONTEXT.md`** at the repository root.
- **`docs/adr/`** — read ADRs that touch the area you're about to work in.

If these files don't exist, **proceed silently**. Don't flag their absence or suggest creating them upfront. The `/domain-modeling` skill creates them lazily when terms or decisions are actually resolved.

## File structure

```text
/
├── CONTEXT.md
├── docs/
│   └── adr/
├── api/
├── common/
├── bukkit/
├── nms/
└── utils/
```

## Use the glossary's vocabulary

When output names a domain concept—in an issue title, refactor proposal, hypothesis, or test name—use the term defined in `CONTEXT.md`. Don't drift to synonyms the glossary explicitly avoids.

If the needed concept isn't in the glossary, reconsider whether the language fits the project or note the gap for `/domain-modeling`.

## Flag ADR conflicts

If output contradicts an existing ADR, surface it explicitly rather than silently overriding:

> _Contradicts ADR-0007 (event-sourced orders) — but worth reopening because…_
