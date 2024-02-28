# Compare search variants with an independent distance matrix

Agreement between methods sharing Grid.next cannot rule out an adjacency bug.

Construct a directed matrix from Manhattan adjacency and raw character prices. Use Floyd–Warshall on four-by-three maps. Check two cost models and an independent wall-opening objective.

Check the returned drawing and the reported opening count independently. A repair that clears extra walls can restore connectivity and still be wrong. The reverse field must also agree away from the entrance.

## Regression check

On 240 maps compare every remaining price with the distance matrix. Verify that repairs open exactly the predicted number of walls and preserve all other cells.

Run `bash check GraphOracleTest`. The [fixture and assertions](../../test/GraphOracleTest.java) exercise this choice.

[Verification record](../verification/74-GraphOracle.md)
