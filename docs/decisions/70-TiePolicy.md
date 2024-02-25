# Isolate the cost of A* tie breaking

A fair queue comparison must hold the heuristic and geometry fixed.

Use Manhattan priority followed by either higher paid cost or lower cell index. Count only settled entries. An explicit expansion limit separates incomplete work from proven disconnection.

## Regression check

On the open square settle five versus nine at equal price. Stop one settlement short and distinguish exhaustion from cancellation.

Run `bash check TiePolicyTest`. The [fixture and assertions](../../test/TiePolicyTest.java) exercise this choice.

[Verification record](../verification/70-TiePolicy.md)
