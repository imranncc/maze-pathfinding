# Route with a minimum distance from walls and edges

**Passed on JDK 21.** The automated run reported `pass ClearanceTest`. The cumulative suite passed all 61 test programs available for this change.

## What the check covers

Permit radius one inside a three-row open area. Reject the same radius at an exposed endpoint or beside a wall.

## Reproduce

Run the following from the repository root.

```sh
bash check ClearanceTest
```

[Decision](../decisions/62-Clearance.md) · [Check source](../../test/ClearanceTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/ClearanceTest.java](../../test/ClearanceTest.java) | `71ca107bdfd7dab6156f5386018984367951754480b261c332e2c8ad2571442f` |
| [src/Planner.java](../../src/Planner.java) | `83ed2adc3a94c5619eb74d49c35f1fd5a9d280b611ba92fcb20be55a8693ff6e` |
