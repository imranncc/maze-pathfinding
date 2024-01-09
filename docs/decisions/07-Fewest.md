# Find shortest walks by marking cells on enqueue

Unit steps only need a FIFO frontier and one predecessor per cell.

Mark each cell on enqueue. The earliest FIFO arrival already minimizes moves, so one inbound direction per cell suffices. Switch to a price-aware frontier when terrain matters.

## Regression check

Prefer the direct two moves across expensive terrain and reject disconnected goals.

Run `bash check FewestTest`. Inspect [the check](../../test/FewestTest.java) for the exact inputs and expected results.

[Verification record](../verification/07-Fewest.md)
