# Bound frontier work on maximum-area maps

A long single corridor cannot expose queue growth on a wide open map.

Use counts of settled cells and queue insertions instead of machine-dependent timing thresholds. A consistent heuristic settles each cell at most once. Each settled cell can insert at most four neighbors. Also check a single-column map to stress row handling.

## How to challenge the choice

On a 256 by 256 open map require 511 guided settlements and 65,536 without guidance. Verify the maximum vertical walk and an unreachable half-grid.

Run `bash check ScaleTest`. See [the test](../../test/ScaleTest.java) for the fixture and assertion.

[Verification record](../verification/32-Scale.md)
