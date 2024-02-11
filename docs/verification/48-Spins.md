# Separate wasted turns from excess movement

**Passed on JDK 21.** The automated run reported `pass SpinsTest`. The cumulative suite passed all 47 test programs available for this change.

## What the check covers

Remove full spins and a three-turn left equivalent while preserving a forced reversal.

## Reproduce

Run the following from the repository root.

```sh
bash check SpinsTest
```

[Decision](../decisions/48-Spins.md) · [Check source](../../test/SpinsTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/SpinsTest.java](../../test/SpinsTest.java) | `81e23778ec4be9da7205c91f8257f5c220251990ed5227d351335359a13f97c7` |
| [src/Trail.java](../../src/Trail.java) | `9e2ed76757a8dbc988fe63cd60a5894cb06cbd7713d9ce6cca536d130403c0ac` |
