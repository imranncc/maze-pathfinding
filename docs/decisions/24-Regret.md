# Explain the first move that loses minimum cost

A valid expensive route can look indistinguishable from an optimal one until the first bad decision is isolated.

Use the remaining toll field to compare each chosen edge with the best suffix. Nonnegative differences telescope to total excess. Report one-based forward moves separately from expanded instruction indices.

## How to challenge the choice

The toll shortcut wastes six on its first move. A repeated crossing also incurs excess. A cheapest route has no losing move.

Run `bash check RegretTest`. See [the test](../../test/RegretTest.java) for the fixture and assertion.

[Verification record](../verification/24-Regret.md)
