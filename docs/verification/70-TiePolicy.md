# Isolate the cost of A* tie breaking

**Passed on JDK 21.** The automated run reported `pass TiePolicyTest`. The cumulative suite passed all 69 test programs available for this change.

## What the check covers

On the open square settle five versus nine at equal price. Stop one settlement short and distinguish exhaustion from cancellation.

## Reproduce

Run the following from the repository root.

```sh
bash check TiePolicyTest
```

[Decision](../decisions/70-TiePolicy.md) · [Check source](../../test/TiePolicyTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/TiePolicyTest.java](../../test/TiePolicyTest.java) | `1b8fddc3263925f1686f2304388870d84dc7011250469d65b4de15281aa98da6` |
| [src/Search.java](../../src/Search.java) | `1d3ce5833f8943f5add80e3323715407f390f500d32e6113c638e0f0d326524f` |
