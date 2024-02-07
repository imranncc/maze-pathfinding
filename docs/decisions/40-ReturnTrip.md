# Construct a return walk from actual visited edges

Reversing command characters changes the side of a turn and can shift it to the wrong cell.

Reverse the cardinal steps after replay. In rotated coordinates the reversal of each heading cancels the half turn. Reject a return that reaches the original entrance too early.

## Regression check

Recover a westward return at a corner and detect premature arrival after an entrance revisit.

Run `bash check ReturnTripTest`. The [fixture and assertions](../../test/ReturnTripTest.java) exercise this choice.

[Verification record](../verification/40-ReturnTrip.md)
