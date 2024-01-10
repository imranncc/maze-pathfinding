# Compare replayed distances, turns and tolls across solvers

A local loop must stay distinct from a disconnected map.

Compute comparable metrics by replaying each successful route. Distinguish a local strategy that stopped from a search that exhausted the reachable component. This adds a second traversal but exposes invalid output.

## Regression check

Show a stopped wall walk beside a successful search and report unreachable on an isolated exit.

Run `bash check CompareTest`. Inspect [the check](../../test/CompareTest.java) for the exact inputs and expected results.

[Verification record](../verification/12-Compare.md)
