# Check whether tree generation changes exploration effort

A small selection of unusually long corridors can make compression appear uniformly beneficial.

Compare equal-size spanning trees with fixed endpoints and seeds. Count junctions, mandatory cells and marked traversal effort. On a tree every interior solution cell must be a cut.

## Regression check

Check 16 pairs for equal room counts and unique paths. Require different exploration effort in at least one pair and identical costs across solvers.

Run `bash check TopologyControlTest`. The [fixture and assertions](../../test/TopologyControlTest.java) exercise this choice.

[Verification record](../verification/83-TopologyControl.md)
