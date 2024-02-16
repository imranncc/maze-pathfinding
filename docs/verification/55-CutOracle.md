# Verify bottlenecks by removing each candidate independently

**Passed on JDK 21.** The automated run reported `pass CutOracleTest`. The cumulative suite passed all 54 test programs available for this change.

## What the check covers

Check every wall mask between opposite corners and 48 seeded maps containing loops and hanging branches.

## Reproduce

Run the following from the repository root.

```sh
bash check CutOracleTest
```

[Decision](../decisions/55-CutOracle.md) · [Check source](../../test/CutOracleTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/CutOracleTest.java](../../test/CutOracleTest.java) | `c7678fc25c757566c7b8bf751b74cb2d01b5fa7caaa9fb76dab3bb37a8a2d6a3` |
