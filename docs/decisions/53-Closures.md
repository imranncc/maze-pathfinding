# Find cells whose loss disconnects the endpoints

A forced cell on every shortest walk may still have a longer bypass.

Track discovery and low-link numbers with an explicit stack. Only ancestors of the exit whose child subtree cannot reach above them are mandatory. Exclude both endpoints.

## Regression check

A straight corridor has two cut cells. A toll shortcut with a longer bypass has none. Exercise a deep chain without recursion.

Run `bash check ClosuresTest`. The [fixture and assertions](../../test/ClosuresTest.java) exercise this choice.

[Verification record](../verification/53-Closures.md)
