# Find cells whose loss disconnects the endpoints

**Passed on JDK 21.** The automated run reported `pass ClosuresTest`. The cumulative suite passed all 52 test programs available for this change.

## What the check covers

A straight corridor has two cut cells. A toll shortcut with a longer bypass has none. Exercise a deep chain without recursion.

## Reproduce

Run the following from the repository root.

```sh
bash check ClosuresTest
```

[Decision](../decisions/53-Closures.md) · [Check source](../../test/ClosuresTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/ClosuresTest.java](../../test/ClosuresTest.java) | `c32ea900780141699a916e76383f2611f56a75a376fb5ec3b23529505a387f62` |
| [src/Network.java](../../src/Network.java) | `8c5c2cea2c9721670c0a49c1a90d6ce4ddff8c0765575f5671dabdd0f3359954` |
