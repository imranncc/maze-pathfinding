# Generate connected tree mazes from an explicit seed

**Passed on JDK 21.** The automated run reported `pass CarveTest`. The cumulative suite passed all 25 test programs available for this change.

## What the check covers

For 32 seeds count 59 cells in a six-by-five room tree and one shortest route. Reject dimensions beyond the cell cap before allocation.

## Reproduce

Run the following from the repository root.

```sh
bash check CarveTest
```

[Decision](../decisions/26-Carve.md) · [Check source](../../test/CarveTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Carve.java](../../src/Carve.java) | `53b31ba9fa21d64b4270dc8f78eea8aef6f5da0a0cd98105f4985547ce4c9291` |
| [test/CarveTest.java](../../test/CarveTest.java) | `106a0d90030651ba9c4ddeba46d0efc492663f2ad4d5b924a13884f983f8a647` |
