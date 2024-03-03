# Compare route strategies on a required stop or clearance

Basic distance comparisons can return a path that passes through a blocked loading area or misses a required stop.

Accept one-based checkpoint coordinates and a clearance radius in separate modes. Resolve rank as a long. Replay successful routes and distinguish impossible requests from invalid coordinates.

## Regression check

Reject zero or wrapped coordinates, retain a required backtrack and handle an impossible clearance.

Run `bash check DispatchTest`. The [fixture and assertions](../../test/DispatchTest.java) exercise this choice.

[Verification record](../verification/95-Dispatch.md)
