# Agent Instructions

## Workspace
- This is a small, Java-only workspace with standalone example programs in the repository root.
- Keep source files package-free unless the task explicitly introduces packages.
- Public classes must use the matching `.java` filename, such as `Pattern1.java` for `Pattern1`.

## Java Conventions
- Follow standard Java formatting: 4-space indentation, braces on the same line, and clear local variable names.
- Prefer `main(String[] args)` over the abbreviated array syntax.
- Use `System.out.println` and `System.out.print` consistently with the existing console-output examples.
- Run compilation and execution with `javac <File>.java` and `java <ClassName>` from the workspace root.

## Change Discipline
- Make only the requested change; do not reorganize the two existing standalone examples unless instructed.
- Preserve runnable behavior and remove accidental stray statements before compiling.
- Validate Java changes by compiling and running the affected class.
