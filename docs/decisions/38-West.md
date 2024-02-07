# Replay a walk from the exit facing west

Swapping endpoints alone leaves the initial heading pointing away from the map.

Rotate the grid through half a turn and swap the labels. Rotation preserves left and right. Translate visited indices back to the input coordinate system.

## Regression check

Walk backward through an asymmetric corner, verify tolls and reject a mirrored turn.

Run `bash check WestTest`. The [fixture and assertions](../../test/WestTest.java) exercise this choice.

[Verification record](../verification/38-West.md)
