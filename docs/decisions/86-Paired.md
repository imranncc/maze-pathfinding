# Compare queue policies and corridor compression on one input

Comparing algorithms on different routes or maps can confuse changed requirements with improved work.

Check returned cost against a reverse field first. Record both tie policies and the compressed search. Count edges separately to expose preprocessing rather than treating a compressed settlement as a free speedup.

## Regression check

On a long corridor the compressed graph settles two nodes while plain search settles all cells. Confirm both tie policies reach the same weighted optimum.

Run `bash check PairedTest`. The [fixture and assertions](../../test/PairedTest.java) exercise this choice.

[Verification record](../verification/86-Paired.md)
