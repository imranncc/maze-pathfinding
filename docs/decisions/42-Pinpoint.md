# Map the first collision back to its counted token

A position inside a repeated command needs both the start of the token and the occurrence.

Advance monotonically through spans, folding complete turn runs modulo four. Inspect each forward edge to keep the earliest illegal move.

## Regression check

Locate the third forward move in a run and distinguish a collision from movement after arrival.

Run `bash check PinpointTest`. The [fixture and assertions](../../test/PinpointTest.java) exercise this choice.

[Verification record](../verification/42-Pinpoint.md)
