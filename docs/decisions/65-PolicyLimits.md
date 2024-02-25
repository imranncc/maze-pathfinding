# Check constrained searches at their allocation boundaries

State budgets that appear safe on small maps may overflow when the deadline comes from an external caller.

Exercise the exact product bound and the first state layer beyond it. Keep one oversized request and one capped integer extreme as controls.

## Regression check

Accept two million predecessor slots, refuse the next layer and use the simple-path bound on an enormous deadline.

Run `bash check PolicyLimitsTest`. The [fixture and assertions](../../test/PolicyLimitsTest.java) exercise this choice.

[Verification record](../verification/65-PolicyLimits.md)
