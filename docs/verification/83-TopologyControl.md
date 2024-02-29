# Check whether tree generation changes exploration effort

**Passed on JDK 21.** The automated run reported `pass TopologyControlTest`. The cumulative suite passed all 82 test programs available for this change.

## What the check covers

Check 16 pairs for equal room counts and unique paths. Require different exploration effort in at least one pair and identical costs across solvers.

## Reproduce

Run the following from the repository root.

```sh
bash check TopologyControlTest
```

[Decision](../decisions/83-TopologyControl.md) · [Check source](../../test/TopologyControlTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/TopologyControlTest.java](../../test/TopologyControlTest.java) | `c3780bf6105ad24ed31084e2518e8d05d9874c836989a2ddd8a68f6c307add3a` |
