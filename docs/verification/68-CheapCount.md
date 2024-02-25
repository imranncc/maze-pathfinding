# Count minimum-cost paths through the reverse field

**Passed on JDK 21.** The automated run reported `pass CheapCountTest`. The cumulative suite passed all 67 test programs available for this change.

## What the check covers

Distinguish an expensive tie by distance from a tie in price between unequal lengths. Check unreachable and unit cases.

## Reproduce

Run the following from the repository root.

```sh
bash check CheapCountTest
```

[Decision](../decisions/68-CheapCount.md) · [Check source](../../test/CheapCountTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/CheapCountTest.java](../../test/CheapCountTest.java) | `21e45975f74aeb7f2ea37fb54b6d40c523fe5660a1663e4c031289bf45ec8f3b` |
| [src/Search.java](../../src/Search.java) | `1af6383881901338d2a976e837622d9357ce5ba5ca51c4665571b46a97aefe3c` |
