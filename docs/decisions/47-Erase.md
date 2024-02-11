# Remove closed excursions without inventing shortcuts

A depth-first exploration log contains real effort that a traveller may want to avoid.

Keep a stack of surviving cells and their indices. Truncate at each revisit and emit only neighboring cells. The result is simple but can still be longer than a shortest path.

## Regression check

Remove two retraced edges and a square loop. Keep a longer loop-free toll detour unchanged.

Run `bash check EraseTest`. The [fixture and assertions](../../test/EraseTest.java) exercise this choice.

[Verification record](../verification/47-Erase.md)
