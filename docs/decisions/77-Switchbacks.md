# Generate long single-route switchbacks with known length

A straight maximum-size line rarely exercises turning or parent reconstruction.

Alternate the connector at the end of each open row. The route contains width times runs plus runs minus one cells. Every connector requires two turns.

## Regression check

Check both exit sides and a 255 by 255 drawing with 128 runs. Verify the compressed search settles only two junctions.

Run `bash check SwitchbacksTest`. The [fixture and assertions](../../test/SwitchbacksTest.java) exercise this choice.

[Verification record](../verification/77-Switchbacks.md)
