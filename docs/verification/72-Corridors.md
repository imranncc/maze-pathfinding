# Collapse straight and winding corridors into weighted edges

**Passed on JDK 21.** The automated run reported `pass CorridorsTest`. The cumulative suite passed all 71 test programs available for this change.

## What the check covers

Compress a bent path to two nodes and two directed edges. Keep parallel alternatives on a ring and check direction-dependent tolls.

## Reproduce

Run the following from the repository root.

```sh
bash check CorridorsTest
```

[Decision](../decisions/72-Corridors.md) · [Check source](../../test/CorridorsTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/CorridorsTest.java](../../test/CorridorsTest.java) | `646a11ae7d34b479373e43cb2ddb728e0cfbf2b17c0f2acf993daab64b655042` |
| [src/Search.java](../../src/Search.java) | `7d58ec6987415acef13baed2b7b1a513a8fce123b77e1bc7be85717e9b8e4b9c` |
