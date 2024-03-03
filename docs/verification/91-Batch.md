# Audit multiple walks without stopping at a malformed record

**Passed on JDK 21.** The automated run reported `pass BatchTest`. The cumulative suite passed all 90 test programs available for this change.

## What the check covers

Keep valid walks after malformed and blocked lines. Reject a batch exceeding the shared command budget.

## Reproduce

Run the following from the repository root.

```sh
bash check BatchTest
```

[Decision](../decisions/91-Batch.md) · [Check source](../../test/BatchTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/BatchTest.java](../../test/BatchTest.java) | `08d8fca5561f56ca73b0fced616f2ec20bfe6f03e36ceddef40f020d15478b30` |
| [src/Bench.java](../../src/Bench.java) | `11e83236fd2af608e1382c4f865db7d57fe505f4a9c3eaa6bd82b530a246eeca` |
