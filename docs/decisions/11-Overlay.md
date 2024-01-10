# Label turns and revisits on a checked route map

A plain trail hides repeated crossings and overwritten endpoints.

Render only a replayed walk. Preserve the entrance and exit, mark repeated cells before drawing straight segments and corners, and leave off-route terrain visible. A static view cannot recover visit order.

## Regression check

Preserve endpoints, distinguish revisits and corners, and reject a route through a wall.

Run `bash check OverlayTest`. Inspect [the check](../../test/OverlayTest.java) for the exact inputs and expected results.

[Verification record](../verification/11-Overlay.md)
