# Cross-check every small wall layout against simple paths

Search implementations can agree on the same bad transition.

Enumerate simple walks on a tiny square using separate coordinate arithmetic and a turn table. This gives an independent answer for each mask. Exponential growth limits this reference to small cases.

## Regression check

Enumerate 128 masks with independent coordinate arithmetic and check costs, turns, reachability and replay.

Run `bash check OracleTest`. Inspect [the check](../../test/OracleTest.java) for the exact inputs and expected results.

[Verification record](../verification/10-Oracle.md)
