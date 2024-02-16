# Price every quarter-turn during route search

A shortest path with the fewest turns can still lose when tolls and steering share a budget.

Run Dijkstra on four headings per cell. Each edge buys one forward step and the minimum turns required to face it. Use long arithmetic so large turn penalties remain ordered.

## Regression check

Switch from the four-unit detour to the ten-unit shortcut when a turn costs three. Charge two turns for an initial reversal.

Run `bash check SteeringTest`. The [fixture and assertions](../../test/SteeringTest.java) exercise this choice.

[Verification record](../verification/56-Steering.md)
