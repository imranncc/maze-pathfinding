# Find toll changes that divert traffic from the direct lane

A route may change shape at equal cost, making a string comparison a poor indicator of economic impact.

Sweep all nine entry prices for a fixed warehouse. Report the first point where the direct crossing is strictly more expensive than an alternative. Return zero if it stays competitive.

## Regression check

The four-rack middle crossing ties the perimeter at price three and loses at four when height is nine. A tall two-aisle layout never diverts.

Run `bash check RepriceTest`. The [fixture and assertions](../../test/RepriceTest.java) exercise this choice.

[Verification record](../verification/82-Reprice.md)
