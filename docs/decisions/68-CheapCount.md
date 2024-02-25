# Count minimum-cost paths through the reverse field

Minimum-step multiplicity does not describe how many ways a traveller can pay the minimum toll.

Sort reachable cells by ascending remaining cost. Every optimal transition decreases the field strictly, so all suffix counts are ready before their predecessors. Saturate on overflow.

## Regression check

Distinguish an expensive tie by distance from a tie in price between unequal lengths. Check unreachable and unit cases.

Run `bash check CheapCountTest`. The [fixture and assertions](../../test/CheapCountTest.java) exercise this choice.

[Verification record](../verification/68-CheapCount.md)
