# Stop right-hand walks when a pose repeats

**Passed on JDK 21.** The automated run reported `pass WallTest`. The cumulative suite passed all 5 test programs available for this change.

## What the check covers

Detect the perimeter loop around a reachable centre and escape a dead end facing west.

## Reproduce

Run the following from the repository root.

```sh
bash check WallTest
```

[Decision](../decisions/05-Wall.md) · [Check source](../../test/WallTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Wall.java](../../src/Wall.java) | `c56052ca84650a590ac3ac5b97a9984bb4412428973c1458f8ca5c9b6e1f25dc` |
| [test/WallTest.java](../../test/WallTest.java) | `9a27ea70ca18c4f20fe03eb3c35fb51088b1190c66bb327cb983bdb49083246e` |
