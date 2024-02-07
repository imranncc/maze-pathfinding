# Replay a walk from the exit facing west

**Passed on JDK 21.** The automated run reported `pass WestTest`. The cumulative suite passed all 37 test programs available for this change.

## What the check covers

Walk backward through an asymmetric corner, verify tolls and reject a mirrored turn.

## Reproduce

Run the following from the repository root.

```sh
bash check WestTest
```

[Decision](../decisions/38-West.md) · [Check source](../../test/WestTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/WestTest.java](../../test/WestTest.java) | `f77b234c037602de79e50f5b6dfd4c9c65d5f2c83191e776118757a69976fdca` |
| [src/Gates.java](../../src/Gates.java) | `ccb8ec8d9c9ea267402a1fa5558870bfb6eb2e30aedc2315d799376b95a3697a` |
