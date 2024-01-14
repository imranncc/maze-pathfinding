# Translate cardinal routes without losing reversals

Absolute step directions and relative turns have different meanings.

Keep a separate NESW alphabet. Walk performs relative conversion and a reverse pass recovers the movement directions. Stationary spins vanish in a cardinal representation. Use the original route for turn counts.

## How to challenge the choice

Round-trip every starting direction and reversal. Reject diagonal symbols and check a route that starts west.

Run `bash check CompassTest`. See [the test](../../test/CompassTest.java) for the fixture and assertion.

[Verification record](../verification/18-Compass.md)
