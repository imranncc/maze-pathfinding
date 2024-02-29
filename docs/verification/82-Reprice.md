# Find toll changes that divert traffic from the direct lane

**Passed on JDK 21.** The automated run reported `pass RepriceTest`. The cumulative suite passed all 81 test programs available for this change.

## What the check covers

The four-rack middle crossing ties the perimeter at price three and loses at four when height is nine. A tall two-aisle layout never diverts.

## Reproduce

Run the following from the repository root.

```sh
bash check RepriceTest
```

[Decision](../decisions/82-Reprice.md) · [Check source](../../test/RepriceTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/RepriceTest.java](../../test/RepriceTest.java) | `842ee0541c12f2d9e72efb82daa8f4d1d80a755fcdb09b17b65153734bbf75d6` |
| [src/Sites.java](../../src/Sites.java) | `20478be9fc35f4a4f6b03a51e305c2f92a3f9159a2c969a592242f0f958148fb` |
