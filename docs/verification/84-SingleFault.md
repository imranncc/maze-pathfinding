# Stress structural predictions under every local wall edit

**Passed on JDK 21.** The automated run reported `pass SingleFaultTest`. The cumulative suite passed all 83 test programs available for this change.

## What the check covers

Cover walls and floors on a tree, a warehouse and a two-door court. Stop if a predicted critical cell leaves an exit route.

## Reproduce

Run the following from the repository root.

```sh
bash check SingleFaultTest
```

[Decision](../decisions/84-SingleFault.md) · [Check source](../../test/SingleFaultTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/SingleFaultTest.java](../../test/SingleFaultTest.java) | `c2198c83063252790171956817e948fc4ea5a9dd2c173601df4c94af7ce2c43a` |
