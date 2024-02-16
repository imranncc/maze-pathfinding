# Price every quarter-turn during route search

**Passed on JDK 21.** The automated run reported `pass SteeringTest`. The cumulative suite passed all 55 test programs available for this change.

## What the check covers

Switch from the four-unit detour to the ten-unit shortcut when a turn costs three. Charge two turns for an initial reversal.

## Reproduce

Run the following from the repository root.

```sh
bash check SteeringTest
```

[Decision](../decisions/56-Steering.md) · [Check source](../../test/SteeringTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Planner.java](../../src/Planner.java) | `d291f798a4eb7710a4562c3f9c972c9dcc2d1844382065f76c0e2ea2d8819699` |
| [test/SteeringTest.java](../../test/SteeringTest.java) | `38454b71db7af3011c45b792a7fff4443a5cba64893e98cd2a76642c92848b4b` |
