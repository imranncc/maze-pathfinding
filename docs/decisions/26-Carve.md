# Generate connected tree mazes from an explicit seed

Hand-drawn examples rarely expose long backtracks across many junctions.

Use iterative depth-first carving on odd grid coordinates. Each new room opens exactly one connector. The same java.util.Random seed and direction order reproduce the layout. The distribution favors corridors and is not uniform over spanning trees.

## How to challenge the choice

For 32 seeds count 59 cells in a six-by-five room tree and one shortest route. Reject dimensions beyond the cell cap before allocation.

Run `bash check CarveTest`. See [the test](../../test/CarveTest.java) for the fixture and assertion.

[Verification record](../verification/26-Carve.md)
