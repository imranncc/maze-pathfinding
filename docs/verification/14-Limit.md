# Exercise the full cell budget without recursive search

**Passed on JDK 21.** The automated run reported `pass LimitTest`. The cumulative suite passed all 14 test programs available for this change.

## What the check covers

Replay every method across a 65,536-cell corridor and reject one extra cell.

## Reproduce

Run the following from the repository root.

```sh
bash check LimitTest
```

[Decision](../decisions/14-Limit.md) · [Check source](../../test/LimitTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/LimitTest.java](../../test/LimitTest.java) | `9475de0398412002fe4cdc8b0018d9a0bbfd1c0076a025b8de22946f659d84b7` |
