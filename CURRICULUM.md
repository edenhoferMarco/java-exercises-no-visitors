# No Visitors — Modern Java Edition

## Project Scope

Replace the classic Visitor design pattern with sealed classes and pattern matching (Java 21+, JEP 441). Learn how modern Java eliminates the boilerplate of double dispatch while keeping compiler-verified exhaustiveness.

You are given a working Visitor-based file system tree (files + directories with operations: calculate total size, count entries, print tree, search by name). Your task is to rewrite it using sealed types and pattern matching — no visitor interface, no `accept()`, no double dispatch.

## Learning Objectives

- Recognize when the Visitor pattern is useful and what boilerplate it requires
- Model a closed type hierarchy with `sealed interface`/`sealed class`
- Use pattern matching `switch` for exhaustive, compiler-checked dispatch
- Compare the two approaches: open vs sealed hierarchies, boilerplate vs conciseness

## Tasks

### Task 1: Understand the Visitor

1. Read every class in the `visitor` package. Understand double dispatch: `accept()` calls `visit(this)`, and the JVM selects the right overload at runtime.
2. Run `mvn test` and confirm all Visitor tests pass.
3. Try adding a new type (e.g., `Symlink`) to the hierarchy — observe that the compiler can't help you, and every visitor silently ignores the new type.
4. Notice the boilerplate: every element implements `accept()`, every new operation needs a new visitor class with one method per type.

### Task 2: Write the Modern Solution

The `modern` package already contains:

- `FileSystemEntry` — a sealed interface
- `File` — a record with `name` (String) and `sizeInBytes` (long)
- `Directory` — a record with `name` (String) and `children` (List\<FileSystemEntry\>)

You need to create a utility class `FileSystemOperations` with **four static methods**:

```java
public static long calculateSize(FileSystemEntry entry)
public static int countEntries(FileSystemEntry entry)
public static String printTree(FileSystemEntry entry)
public static List<File> findByName(FileSystemEntry entry, String query)
```

**Rules:**

- Use `sealed` types as provided — do not change `File`, `Directory`, or `FileSystemEntry`
- Use `switch` with pattern matching — no `instanceof`, no casts, no visitor interface, no `accept()`
- Every `switch` must be **exhaustive** — no `default` branch (the compiler must prove you covered all cases)
- Use the same output format as `PrintVisitor`: 2-space indentation, `- ` prefix per entry, `/` suffix on directories
- `findByName` searches **file** names (not directory names) — files whose `name` contains the query string
- Remove `@Disabled` from `ModernTest` and make all tests pass

When ready, run `mvn test` and verify all tests are green (visitor + modern).

### Task 3: Compare

1. Count lines of code in `visitor/` vs `modern/` (excluding tests)
2. What happens in each solution when you add `Symlink` to the hierarchy?
3. Which solution would a new team member understand faster?

## Grading Rubric

| Criteria | Points | Description |
|----------|--------|-------------|
| Correctness | 30 | All `ModernTest` tests pass |
| Exhaustiveness | 25 | No `default` branch — every `switch` is compiler-verified |
| Boilerplate elimination | 25 | No visitor interface, no `accept()`, no double dispatch, no `instanceof`/casts |
| Readability | 20 | Idiomatic modern Java, clear naming, minimal ceremony |

**100 points = perfect. 80+ = Pass.**

## Getting a Review

After completing Task 2 and running `mvn test`, ask opencode:

> "Review my modern solution"

Opencode will inspect your code against the rubric, return a score, and suggest improvements.

## Hints

- `switch` in modern Java is an expression: `return switch (entry) { case File f -> ...; case Directory d -> ...; }`
- Exhaustiveness with two permitted types means two branches — no `default` needed
- For `Directory`, stream over `children()` and recurse: `entry.children().stream().mapToLong(FileSystemOperations::calculateSize).sum()`
- For `printTree`, accept an optional `depth` parameter via a private helper or by wrapping
- `List.of()` returns an immutable list — that's fine for tests
