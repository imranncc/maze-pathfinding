# Extract instruction intervals without expanding long runs

**Passed on JDK 21.** The automated run reported `pass SliceTest`. The cumulative suite passed all 42 test programs available for this change.

## What the check covers

Slice across two turns and part of a forward run. Extract a single instruction at the maximum offset.

## Reproduce

Run the following from the repository root.

```sh
bash check SliceTest
```

[Decision](../decisions/43-Slice.md) · [Check source](../../test/SliceTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/SliceTest.java](../../test/SliceTest.java) | `de14b89607db940d648fa3f931cadd1cde01df1664f6c3865c63c41152c07b79` |
| [src/Runs.java](../../src/Runs.java) | `9625b76c789da8d97abf7c741625dff0e831315ad57bfa81e144f7e5c470015e` |
