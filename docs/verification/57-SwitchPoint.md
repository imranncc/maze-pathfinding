# Find the first steering price that changes the optimum

**Passed on JDK 21.** The automated run reported `pass SwitchPointTest`. The cumulative suite passed all 56 test programs available for this change.

## What the check covers

Locate the first change on the toll shortcut, report no change on a corridor and handle a disconnected exit.

## Reproduce

Run the following from the repository root.

```sh
bash check SwitchPointTest
```

[Decision](../decisions/57-SwitchPoint.md) · [Check source](../../test/SwitchPointTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/SwitchPointTest.java](../../test/SwitchPointTest.java) | `62ff2d695e350ba8c59c7d306af4fe27495024d16376cb729bce40adc24bedc3` |
| [src/Planner.java](../../src/Planner.java) | `d6fbed8ba47c6168421b2b66b6edcd597372172e0c4191b956ffa22bb27ea929` |
