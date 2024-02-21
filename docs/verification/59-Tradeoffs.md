# Enumerate nondominated move and price combinations

**Passed on JDK 21.** The automated run reported `pass TradeoffsTest`. The cumulative suite passed all 58 test programs available for this change.

## What the check covers

Produce three distinct options of two, four and six moves. Eliminate equal-price detours and reject an excessive sweep.

## Reproduce

Run the following from the repository root.

```sh
bash check TradeoffsTest
```

[Decision](../decisions/59-Tradeoffs.md) · [Check source](../../test/TradeoffsTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/TradeoffsTest.java](../../test/TradeoffsTest.java) | `b8a75ea9a25713a4cfa92babb436c5ee81989f9ec2afb442991e3db4f6ea1452` |
| [src/Planner.java](../../src/Planner.java) | `b28c62761abb4833b2f85ce525ca84ece636bdd91354376f2c7160dab011b9fa` |
