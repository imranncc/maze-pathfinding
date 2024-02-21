# Avoid the highest single toll before minimizing moves

**Passed on JDK 21.** The automated run reported `pass MinimaxTest`. The cumulative suite passed all 59 test programs available for this change.

## What the check covers

Prefer four low-priced steps even when two steps cost less overall. Keep an unreachable result distinct.

## Reproduce

Run the following from the repository root.

```sh
bash check MinimaxTest
```

[Decision](../decisions/60-Minimax.md) · [Check source](../../test/MinimaxTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/MinimaxTest.java](../../test/MinimaxTest.java) | `b8393e04f3013b4fe582a43f088228d884974cbeb7e4887059f9912adbd6e1ac` |
| [src/Planner.java](../../src/Planner.java) | `795eb0b8e94fb8efa6b23087bc42ebab7c05bd471331fd1c7896cb29a21c9bf8` |
