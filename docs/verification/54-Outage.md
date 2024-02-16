# Quantify the detour after closing one floor cell

**Passed on JDK 21.** The automated run reported `pass OutageTest`. The cumulative suite passed all 53 test programs available for this change.

## What the check covers

Close the cheap alternative under a toll, block a corridor, reject an endpoint and confirm the original grid still solves.

## Reproduce

Run the following from the repository root.

```sh
bash check OutageTest
```

[Decision](../decisions/54-Outage.md) · [Check source](../../test/OutageTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/OutageTest.java](../../test/OutageTest.java) | `0e1002a2439ae535d2ba10532cde211eb5a2b5c17aa443eda2801f3390d0e82e` |
| [src/Network.java](../../src/Network.java) | `6f17a6987b63524f2f52d5abfc9fc250f6b9ca62de40865b2e4cef68d57880ba` |
