# Exercise both directions of a perimeter at the size limit

**Passed on JDK 21.** The automated run reported `pass LongRingTest`. The cumulative suite passed all 84 test programs available for this change.

## What the check covers

At 256 by 256 require 510 moves and two shortest paths. After pricing one branch only one cheapest route remains.

## Reproduce

Run the following from the repository root.

```sh
bash check LongRingTest
```

[Decision](../decisions/85-LongRing.md) · [Check source](../../test/LongRingTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/LongRingTest.java](../../test/LongRingTest.java) | `85c5fb8d930d376a758aa7b8c1303c8ccf03aa93fcd15dc49785c9f4f2cf6e0b` |
