# Enumerate nondominated move and price combinations

Showing only the cheapest and shortest paths can hide intermediate offers.

A new point belongs on the frontier only when price strictly improves. Evaluate small maps under a cubic work cap and return immutable results ordered by movement.

## Regression check

Produce three distinct options of two, four and six moves. Eliminate equal-price detours and reject an excessive sweep.

Run `bash check TradeoffsTest`. The [fixture and assertions](../../test/TradeoffsTest.java) exercise this choice.

[Verification record](../verification/59-Tradeoffs.md)
