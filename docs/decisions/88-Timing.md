# Record raw paired timings with rotated method order

A fixed first method pays different warm-up costs. A stopwatch around parsing and printing obscures the work of search.

Use one JVM, prebuilt grids, three warm-up passes and rotating order. Time route construction including corridor building, exclude verification and output. Validate every result outside the timed interval. Retain nanoseconds with no latency threshold.

## Regression check

Require each method in every rotation slot, nonnegative durations and equal route costs. Bound the repeat count.

Run `bash check TimingTest`. The [fixture and assertions](../../test/TimingTest.java) exercise this choice.

[Verification record](../verification/88-Timing.md)
