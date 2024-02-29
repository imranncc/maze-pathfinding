# Exercise both directions of a perimeter at the size limit

Parallel corridors are easy to merge accidentally when they share endpoints.

Use a thin rectangular perimeter with exactly two equal paths. Keep geometric length fixed and place one toll to break the cost tie. Test both orientations and multiplicity.

## Regression check

At 256 by 256 require 510 moves and two shortest paths. After pricing one branch only one cheapest route remains.

Run `bash check LongRingTest`. The [fixture and assertions](../../test/LongRingTest.java) exercise this choice.

[Verification record](../verification/85-LongRing.md)
