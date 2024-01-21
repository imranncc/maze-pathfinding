# Check all endpoint pairs and walls on three-by-three maps

**Passed on JDK 21.** The automated run reported `pass PairsTest`. The cumulative suite passed all 24 test programs available for this change.

## What the check covers

Run 9,216 layouts. Require matching minimum tolls, shortest path counts, move and turn optima and replay of successful explorations.

## Reproduce

Run the following from the repository root.

```sh
bash check PairsTest
```

[Decision](../decisions/25-Pairs.md) · [Check source](../../test/PairsTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/PairsTest.java](../../test/PairsTest.java) | `f8010d6ab53a10eb8bbbaf7e7d94878b81a36991128eec38a40917f1ceba44d9` |
| [test/OracleTest.java](../../test/OracleTest.java) | `90eb47bfc99a095fe2d177903807c5f731c6b08e55cdb9e192f1c5112e95ab10` |
