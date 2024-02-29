# Compare queue policies and corridor compression on one input

**Passed on JDK 21.** The automated run reported `pass PairedTest`. The cumulative suite passed all 85 test programs available for this change.

## What the check covers

On a long corridor the compressed graph settles two nodes while plain search settles all cells. Confirm both tie policies reach the same weighted optimum.

## Reproduce

Run the following from the repository root.

```sh
bash check PairedTest
```

[Decision](../decisions/86-Paired.md) · [Check source](../../test/PairedTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Study.java](../../src/Study.java) | `4dfbd7cd4c14cf0ff031572b20932eae922c6bc34b2cf644b3aa7f2d1a30fdda` |
| [test/PairedTest.java](../../test/PairedTest.java) | `be79c677188e8f1792eb0483c4fa6495b70dbea0919294be1f4c508a1856477c` |
