# Locate maps where a queue preference stops helping

**Passed on JDK 21.** The automated run reported `pass CrossoverTest`. The cumulative suite passed all 88 test programs available for this change.

## What the check covers

Detect a strong improvement on an open square, a tie on a line and a case where a deeper tie policy settles more cells.

## Reproduce

Run the following from the repository root.

```sh
bash check CrossoverTest
```

[Decision](../decisions/89-Crossover.md) · [Check source](../../test/CrossoverTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/CrossoverTest.java](../../test/CrossoverTest.java) | `0596eebdcce857a4e8b56782b29f3e243f789d6e95a7095f0bf96924195d38fe` |
| [src/Study.java](../../src/Study.java) | `9bb857994349f5cff4d86123f9b359cce71f7a7234881bfb374ffecc0ab01dc2` |
