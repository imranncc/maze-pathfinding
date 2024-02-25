# Check constrained searches at their allocation boundaries

**Passed on JDK 21.** The automated run reported `pass PolicyLimitsTest`. The cumulative suite passed all 64 test programs available for this change.

## What the check covers

Accept two million predecessor slots, refuse the next layer and use the simple-path bound on an enormous deadline.

## Reproduce

Run the following from the repository root.

```sh
bash check PolicyLimitsTest
```

[Decision](../decisions/65-PolicyLimits.md) · [Check source](../../test/PolicyLimitsTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/PolicyLimitsTest.java](../../test/PolicyLimitsTest.java) | `9d7273e24b121bb28016e2b14d9c52db3f288f7e469eab64a7d3253563d39291` |
