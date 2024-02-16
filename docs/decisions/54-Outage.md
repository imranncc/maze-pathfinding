# Quantify the detour after closing one floor cell

Connectivity alone misses expensive diversions.

Rebuild one immutable map with the specified closure and rerun weighted search. Return -1 when no detour exists. Restrict the operation to a single open interior cell.

## Regression check

Close the cheap alternative under a toll, block a corridor, reject an endpoint and confirm the original grid still solves.

Run `bash check OutageTest`. The [fixture and assertions](../../test/OutageTest.java) exercise this choice.

[Verification record](../verification/54-Outage.md)
