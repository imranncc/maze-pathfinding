# Sweep a closing lane without modifying the source map

A single closure can make a familiar route unaffordable well before it becomes impossible.

Apply a prefix of ordered closures to a fresh grid. Reject duplicate, blocked or endpoint edits. Compare each prefix independently so simulations do not leak state.

## Regression check

Block the direct crossing, then the upper bypass, then the last crossing. Verify monotonicity and unchanged source.

Run `bash check BarrierTest`. The [fixture and assertions](../../test/BarrierTest.java) exercise this choice.

[Verification record](../verification/80-Barrier.md)
