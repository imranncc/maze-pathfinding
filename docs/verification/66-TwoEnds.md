# Meet two breadth-first waves on an unweighted map

**Passed on JDK 21.** The automated run reported `pass TwoEndsTest`. The cumulative suite passed all 65 test programs available for this change.

## What the check covers

Check an odd corridor, a turn across the seam, a westward first move and disconnected halves.

## Reproduce

Run the following from the repository root.

```sh
bash check TwoEndsTest
```

[Decision](../decisions/66-TwoEnds.md) · [Check source](../../test/TwoEndsTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Search.java](../../src/Search.java) | `903afb0ae9a9ebabd0f0158f9c27f395fc09e8a847666fb19bf6d0977a2b0d04` |
| [test/TwoEndsTest.java](../../test/TwoEndsTest.java) | `021501bac9f5561877d41fa0d7b03b96cc4941ccc92d22791240d968f4c68a49` |
