# Avoid the highest single toll before minimizing moves

A total-cost budget does not protect a walker against one expensive crossing.

Search increasing price thresholds. The first feasible threshold minimizes peak exposure. FIFO search within it minimizes moves. Nine thresholds bound repeated scans.

## Regression check

Prefer four low-priced steps even when two steps cost less overall. Keep an unreachable result distinct.

Run `bash check MinimaxTest`. The [fixture and assertions](../../test/MinimaxTest.java) exercise this choice.

[Verification record](../verification/60-Minimax.md)
