# Minimize toll subject to a hard move limit

A route with minimum expense may miss a deadline. Scalar penalties cannot express every hard limit.

Layer by exact move count and keep the cheapest arrival per cell per layer. Stop extending at the exit. Cap the number of predecessor slots at two million and bound moves by simple path length.

## Regression check

Reject an impossible deadline, force the toll at three moves and allow the detour at four. Fail before a large allocation.

Run `bash check DeadlineTest`. The [fixture and assertions](../../test/DeadlineTest.java) exercise this choice.

[Verification record](../verification/58-Deadline.md)
