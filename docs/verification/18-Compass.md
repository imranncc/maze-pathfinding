# Translate cardinal routes without losing reversals

**Passed on JDK 21.** The automated run reported `pass CompassTest`. The cumulative suite passed all 17 test programs available for this change.

## What the check covers

Round-trip every starting direction and reversal. Reject diagonal symbols and check a route that starts west.

## Reproduce

Run the following from the repository root.

```sh
bash check CompassTest
```

[Decision](../decisions/18-Compass.md) · [Check source](../../test/CompassTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Compass.java](../../src/Compass.java) | `9bb9f63ab595a59bbd849240b7526537966ed5ab223d0c73ac687e6aebd11d41` |
| [test/CompassTest.java](../../test/CompassTest.java) | `ffbf5e3e2619c8d20b8d01b224481e128d25078b0475b8f6ead622e3175fefb0` |
