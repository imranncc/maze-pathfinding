# Generate paired courtyards with optional bypass gates

Open rooms and narrow transitions exercise different failure modes from corridors.

Divide a rectangular floor with one solid cross wall. Model zero, one or two doors at fixed offsets so the same floor can test isolation, a single point of failure and redundancy.

## Regression check

Require one repair with no doors, a forced door with one and no mandatory intermediate cell with two.

Run `bash check CourtyardsTest`. The [fixture and assertions](../../test/CourtyardsTest.java) exercise this choice.

[Verification record](../verification/78-Courtyards.md)
