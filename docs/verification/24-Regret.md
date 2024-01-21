# Explain the first move that loses minimum cost

**Passed on JDK 21.** The automated run reported `pass RegretTest`. The cumulative suite passed all 23 test programs available for this change.

## What the check covers

The toll shortcut wastes six on its first move. A repeated crossing also incurs excess. A cheapest route has no losing move.

## Reproduce

Run the following from the repository root.

```sh
bash check RegretTest
```

[Decision](../decisions/24-Regret.md) · [Check source](../../test/RegretTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Regret.java](../../src/Regret.java) | `0707f4da95be05569f75420471de925b5477f38e573116c5f9c31a16c25a8852` |
| [test/RegretTest.java](../../test/RegretTest.java) | `a2a6291358ccce3f8f8f45bebceb0e1b3eb56083fc5b4adb17549a96bf580793` |
