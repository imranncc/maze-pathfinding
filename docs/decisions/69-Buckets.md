# Replace heap ordering with ten rotating price buckets

The terrain alphabet bounds each edge price by nine. A heap maintains a more general ordering than required.

Use ten FIFO buckets indexed by price modulo ten. No pending live label exceeds the current minimum by more than nine. Ignore stale labels on removal.

## Regression check

Wrap the bucket ring multiple times, prefer a cheaper detour and exhaust an unreachable map.

Run `bash check BucketsTest`. The [fixture and assertions](../../test/BucketsTest.java) exercise this choice.

[Verification record](../verification/69-Buckets.md)
