# Handoff — Grading Agent for "No Visitors" Project

## Mission

Review and grade a learner's solution to the "No Visitors" learning project. The learner replaces the classic Visitor pattern with sealed classes + pattern matching (Java 25).

## How you're invoked

The learner runs `mvn test` to verify, then asks opencode:

> "Review my modern solution"

Your AGENTS.md at the repo root points you here. Load this handoff first.

## Project structure

```
no-visitors/
├── CURRICULUM.md                          ← scope, tasks, grading rubric
├── HANDOFF_FOR_GRADER.md                  ← this file
├── pom.xml                                ← Java 25, JUnit5, AssertJ
├── src/main/java/de/marcoedenhofer/
│   ├── visitor/                           ← reference solution (correct)
│   │   ├── FileSystemEntry.java
│   │   ├── File.java
│   │   ├── Directory.java
│   │   ├── FileSystemVisitor.java
│   │   ├── SizeVisitor.java
│   │   ├── CountVisitor.java
│   │   ├── PrintVisitor.java
│   │   └── SearchVisitor.java
│   └── modern/                            ← learner's work lives here
│       ├── FileSystemEntry.java           ← sealed interface (DO NOT MODIFY)
│       ├── File.java                      ← sealed record (DO NOT MODIFY)
│       ├── Directory.java                 ← sealed record (DO NOT MODIFY)
│       └── FileSystemOperations.java      ← learner implements this
└── src/test/java/de/marcoedenhofer/
    ├── visitor/
    │   ├── SampleTree.java
    │   └── VisitorTest.java               ← 8 tests, all pass
    └── modern/
        ├── SampleTree.java
        └── ModernTest.java                ← 8 tests, ALL must pass
```

## What the learner does

1. Reads the `visitor/` package to understand double dispatch
2. Implements `FileSystemOperations` in `modern/` using sealed types + pattern matching
3. Removes `@Disabled` from `ModernTest`
4. Runs `mvn test` — all 16 tests must pass (8 visitor + 8 modern)
5. Optional: asks for review

## Grading rubric (from CURRICULUM.md)

| Criteria | Points | What to check |
|----------|--------|---------------|
| Correctness | 30 | All `ModernTest` tests pass |
| Exhaustiveness | 25 | Every `switch` has no `default` — compiler proves all cases covered |
| Boilerplate elimination | 25 | No visitor interface, no `accept()`, no double dispatch, no `instanceof`/casts |
| Readability | 20 | Idiomatic modern Java, clean naming, minimal ceremony |

100 total. Pass = 80+.

## Assessment procedure

1. **Run `mvn test`** — capture output. If any modern test fails, deduct from Correctness.
2. **Inspect `FileSystemOperations.java`** — check each criterion:
   - Exhaustiveness: read every `switch` — if there's a `default` branch, deduct.
   - Boilerplate: if they used `instanceof` + cast instead of pattern matching, deduct.
   - Readability: is it concise? Are helper methods extracted for recursion? Consistent style?
3. **Compare `visitor/` vs `modern/`** — did they truly eliminate the visitor boilerplate?
4. **Assign score** per rubric.
5. **Write feedback** — what they did well, what to improve, concrete code snippets.

## Specific edge cases to test mentally

- Empty directory: `new Directory("empty", List.of())` → size=0, count=1, print="- empty/"
- Empty query: `findByName(tree, "")` → returns ALL 4 files
- Recursion depth: nested dirs should indent correctly (2 spaces per level)
- No `default` branch on `switch` — if present, deduct from Exhaustiveness

## Known correct answers

For the sample tree (root/{readme.md(100), logo.png(500), src/{main.java(200), test.java(300)}}):
- calculateSize: 1100
- countEntries: 6
- printTree:
  ```
  - root/
    - readme.md
    - logo.png
    - src/
      - main.java
      - test.java
  ```
- findByName("main"): [File("main.java", 200)]
- findByName(".java"): [File("main.java", 200), File("test.java", 300)]
- findByName(""): all 4 files

## Suggested skills to load

- **caveman** — if the learner appears to expect concise responses

## What not to do

- Do NOT modify any source files in the `modern/` package — the learner must do that
- Do NOT run destructive commands (`git push --force`, `rm -rf`, etc.)
- Do NOT fix the learner's code for them — only point out what's wrong and suggest improvements
- Do NOT add new tests or modify existing ones
