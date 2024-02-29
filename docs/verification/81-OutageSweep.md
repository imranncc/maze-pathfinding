# Rank single-cell failures by disconnection and added toll

**Passed on JDK 21.** The automated run reported `pass OutageSweepTest`. The cumulative suite passed all 80 test programs available for this change.

## What the check covers

Compare the selected cells with an exhaustive sweep on a small warehouse. Check tie order on a corridor and reject a large unbounded request.

## Reproduce

Run the following from the repository root.

```sh
bash check OutageSweepTest
```

[Decision](../decisions/81-OutageSweep.md) · [Check source](../../test/OutageSweepTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/OutageSweepTest.java](../../test/OutageSweepTest.java) | `6dd33d1cc7cdf647d54b4aed4e24c4d797980d855f3e50e568d1531710c4e168` |
| [src/Sites.java](../../src/Sites.java) | `a1c4929c2f6745ad21d8b400e99e398313e45500b9cacb42204ed794d94c8aed` |
