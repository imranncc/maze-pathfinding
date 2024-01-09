# Stop right-hand walks when a pose repeats

A local rule can circle a reachable goal indefinitely.

Remember a cell together with its heading. A return to a cell from another direction can still lead to the exit. A repeated pose guarantees a loop on a static map, at the cost of four flags per cell.

## Regression check

Detect the perimeter loop around a reachable centre and escape a dead end facing west.

Run `bash check WallTest`. Inspect [the check](../../test/WallTest.java) for the exact inputs and expected results.

[Verification record](../verification/05-Wall.md)
