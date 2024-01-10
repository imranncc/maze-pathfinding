# Minimize terrain cost with a distance-ordered frontier

**Passed on JDK 21.** The automated run reported `pass CheapestTest`. The cumulative suite passed all 8 test programs available for this change.

## What the check covers

Spend four instead of ten on the detour, then choose the shortcut when its toll drops.

## Reproduce

Run the following from the repository root.

```sh
bash check CheapestTest
```

[Decision](../decisions/08-Cheapest.md) · [Check source](../../test/CheapestTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Cheapest.java](../../src/Cheapest.java) | `45b592ac6e1d531ee07709cbd907a3b3488b0701af9354f5dbc146ef3476ae82` |
| [test/CheapestTest.java](../../test/CheapestTest.java) | `e6ae0109544583f1afcf1ede7f64a7faf8e25ab07cf858bd388d5b8d201c7f2e` |
