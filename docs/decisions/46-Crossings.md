# Count repeated passages independently of travel direction

Counting directed steps hides a return over the same passage.

Identify a passage by its sorted cell endpoints. Count left-behind loops separately from visits to a junction using the number of distinct cells.

## Regression check

An explorer in a blind alley travels five moves over three passages. A tour around a square repeats a cell but no edge.

Run `bash check CrossingsTest`. The [fixture and assertions](../../test/CrossingsTest.java) exercise this choice.

[Verification record](../verification/46-Crossings.md)
