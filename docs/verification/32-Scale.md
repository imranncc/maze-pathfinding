# Bound frontier work on maximum-area maps

**Passed on JDK 21.** The automated run reported `pass ScaleTest`. The cumulative suite passed all 31 test programs available for this change.

## What the check covers

On a 256 by 256 open map require 511 guided settlements and 65,536 without guidance. Verify the maximum vertical walk and an unreachable half-grid.

## Reproduce

Run the following from the repository root.

```sh
bash check ScaleTest
```

[Decision](../decisions/32-Scale.md) · [Check source](../../test/ScaleTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/ScaleTest.java](../../test/ScaleTest.java) | `e4c84856ac48d54e2754b104deab2d89e607119f4e130768a35d2abad245c83c` |
