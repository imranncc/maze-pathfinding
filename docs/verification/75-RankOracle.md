# Check ranked routes for gaps and duplicate walks

**Passed on JDK 21.** The automated run reported `pass RankOracleTest`. The cumulative suite passed all 74 test programs available for this change.

## What the check covers

Match all 35 routes across a five-by-four rectangle. A disconnected map must reject even rank zero.

## Reproduce

Run the following from the repository root.

```sh
bash check RankOracleTest
```

[Decision](../decisions/75-RankOracle.md) · [Check source](../../test/RankOracleTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/RankOracleTest.java](../../test/RankOracleTest.java) | `bc6baf1b52ea12bd7819988a35798686544046096a6ff2fd6bdfa20f1a8508c9` |
