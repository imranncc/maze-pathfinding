# Separate wasted turns from excess movement

A walk can waste rotations without revisiting a single cell.

Encode exactly the same edge sequence with minimum quarter-turns between consecutive headings. Verify cell equality so this measurement cannot remove an excursion.

## Regression check

Remove full spins and a three-turn left equivalent while preserving a forced reversal.

Run `bash check SpinsTest`. The [fixture and assertions](../../test/SpinsTest.java) exercise this choice.

[Verification record](../verification/48-Spins.md)
