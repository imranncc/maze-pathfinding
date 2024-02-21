# Route with a minimum distance from walls and edges

A one-cell passage may be unsuitable even when its toll is low.

A multi-source flood measures Manhattan distance to a wall or the exterior. Remove cells without the required radius and run shortest search. This models a diamond footprint.

## Regression check

Permit radius one inside a three-row open area. Reject the same radius at an exposed endpoint or beside a wall.

Run `bash check ClearanceTest`. The [fixture and assertions](../../test/ClearanceTest.java) exercise this choice.

[Verification record](../verification/62-Clearance.md)
