# tdl-125-perf-loops-test

Test fixture for TDL-125: `semgrep-perf-static` must match loops that declare their counter, e.g. `for (int i = 0; ...)`.
Not production code. Java is at the repo root (`pom.xml`, `src/main/java/demo`); C# is in `csharp/`.

| # | Condition (from the ticket comment) | File | Expected |
|---|---|---|---|
| 1 | Java, three nested `for (int i...)` | `src/main/java/demo/TripleFor.java` | `triple-for` |
| 2 | Java, `st.executeQuery(...)` inside `for (String id : ids)` | `src/main/java/demo/DbInFor.java` (`loadEach`) | `db-in-for` |
| 2b | same inside `for (int i...)` | `DbInFor.java` (`loadByIndex`) | `db-in-for` |
| 3 | C#, three nested `for (int i...)` | `csharp/src/CsTripleFor.cs` | `cs-triple-for` |
| 4 | Rule ids, messages, categories unchanged | any finding above | same ids as before the fix |
| 5 | Java, two loops deep / single for-each / for-each inside a `for` | `NegativeCases.java` | **no** `triple-for` |
| 5 | C#, two loops deep / single `foreach` | `csharp/src/CsNegativeCases.cs` | **no** `cs-triple-for` |
| extra | Java objects created in nested loops | `NewInDoubleLoop.java` | `new-in-double-loop` |
| extra | Java thread started in a loop | `ThreadLoop.java` | `thread-loop` |
| extra | C# list grown in nested loops | `csharp/src/CsListAddNested.cs` | `cs-list-add-nested-loop` |
| extra | C# `Task.Run` in a loop | `csharp/src/CsTaskRunInLoop.cs` | `cs-task-run-in-loop` |
