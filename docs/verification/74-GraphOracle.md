# Compare search variants with an independent distance matrix

**Pending on JDK 21.** This revised check has not yet run.

## What the check covers

On 240 maps compare every remaining price with the distance matrix. Verify that repairs open exactly the predicted number of walls and preserve all other cells.

## Reproduce

Run the following from the repository root.

```sh
bash check GraphOracleTest
```

[Decision](../decisions/74-GraphOracle.md) · [Check source](../../test/GraphOracleTest.java)

## Files to check

| File | Candidate SHA-256 |
| --- | --- |
| [test/GraphOracleTest.java](../../test/GraphOracleTest.java) | `6d1f5d979d5f87dd7226a3d765299444ab45b853a268866b85dad25d248188f7` |
