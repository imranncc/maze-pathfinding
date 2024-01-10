# Cross-check every small wall layout against simple paths

**Passed on JDK 21.** The automated run reported `pass OracleTest`. The cumulative suite passed all 10 test programs available for this change.

## What the check covers

Enumerate 128 masks with independent coordinate arithmetic and check costs, turns, reachability and replay.

## Reproduce

Run the following from the repository root.

```sh
bash check OracleTest
```

[Decision](../decisions/10-Oracle.md) · [Check source](../../test/OracleTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/OracleTest.java](../../test/OracleTest.java) | `7796c4ebd7dbc5bb639df16e0773d24aa5235ebb6b5659ce3464fb7997d4c0a8` |
