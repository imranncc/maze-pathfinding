# Model warehouse aisles with a priced cross passage

**Passed on JDK 21.** The automated run reported `pass AislesTest`. The cumulative suite passed all 75 test programs available for this change.

## What the check covers

Raise the transfer toll on a five-aisle floor. Retain the shortest direct route but make the perimeter cheaper.

## Reproduce

Run the following from the repository root.

```sh
bash check AislesTest
```

[Decision](../decisions/76-Aisles.md) · [Check source](../../test/AislesTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Sites.java](../../src/Sites.java) | `1026ac625a4749302b2e462a7857bf89001a12e389fd1ec6e48e7e463cfbff63` |
| [test/AislesTest.java](../../test/AislesTest.java) | `64db94e885a19133660b7c4de1aa00fc8da31ebb6c7c08bc914908fcdf1b36e6` |
