# Count shortest walks and mark unavoidable cells

Showing one route hides interchangeable branches and bottlenecks.

Two breadth-first distance fields identify every cell on a shortest walk. A layer with a single qualifying cell forces all shortest walks through it. Counts saturate at the long limit to bound memory. A saturated count is a lower bound.

## How to challenge the choice

Check two branches that reunite, no route, and saturation on an open square with more than 63 bits of path multiplicity.

Run `bash check ChoicesTest`. See [the test](../../test/ChoicesTest.java) for the fixture and assertion.

[Verification record](../verification/23-Choices.md)
