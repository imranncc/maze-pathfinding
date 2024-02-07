# Report when both starting directions fit the same commands

**Passed on JDK 21.** The automated run reported `pass EitherTest`. The cumulative suite passed all 38 test programs available for this change.

## What the check covers

Distinguish both, east only, west only and neither on short maps. Reject a dangling count.

## Reproduce

Run the following from the repository root.

```sh
bash check EitherTest
```

[Decision](../decisions/39-Either.md) · [Check source](../../test/EitherTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/EitherTest.java](../../test/EitherTest.java) | `45bf500efeeff149e256b07fcc0c878b4f468c22ae39ddf5e85fc2951ecdf9aa` |
| [src/Gates.java](../../src/Gates.java) | `821b6aa6df2fd456315f6a4c31c29fb0a8d9bfc95db0886663e9bbf02d4e6635` |
