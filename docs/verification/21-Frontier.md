# Measure A* and Dijkstra with the same queue policy

**Passed on JDK 21.** The automated run reported `pass FrontierTest`. The cumulative suite passed all 20 test programs available for this change.

## What the check covers

On an open 3×3 square expect five settled cells with guidance and nine without. Verify equal expense on the toll detour and exhaustion on a blocked row.

## Reproduce

Run the following from the repository root.

```sh
bash check FrontierTest
```

[Decision](../decisions/21-Frontier.md) · [Check source](../../test/FrontierTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Frontier.java](../../src/Frontier.java) | `ca9aaf98840c16fb27a245e021c1c9d58fe202c497edeb987be82967c4e90f64` |
| [test/FrontierTest.java](../../test/FrontierTest.java) | `7669fb29f236043f133b75e46cf8b1ae4e62988635374df2863f871636c212a4` |
