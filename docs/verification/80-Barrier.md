# Sweep a closing lane without modifying the source map

**Passed on JDK 21.** The automated run reported `pass BarrierTest`. The cumulative suite passed all 79 test programs available for this change.

## What the check covers

Block the direct crossing, then the upper bypass, then the last crossing. Verify monotonicity and unchanged source.

## Reproduce

Run the following from the repository root.

```sh
bash check BarrierTest
```

[Decision](../decisions/80-Barrier.md) · [Check source](../../test/BarrierTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/BarrierTest.java](../../test/BarrierTest.java) | `351ae4a1777814be0c91ef45d5006dbf0de53a555000ad988c3df3a4d4496c13` |
| [src/Sites.java](../../src/Sites.java) | `7e5d9efc7eb3e9d28f7b43817bbe584c3711ec5683251c8e56b4dd4a7d4f08d0` |
