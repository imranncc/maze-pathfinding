# Meet two breadth-first waves on an unweighted map

Searching from one side can expand a large region before finding a narrow target.

Alternate entire distance layers from start and exit. Among contacts in the same layer choose the least combined distance. Reverse the exit-side parent edges when stitching.

## Regression check

Check an odd corridor, a turn across the seam, a westward first move and disconnected halves.

Run `bash check TwoEndsTest`. The [fixture and assertions](../../test/TwoEndsTest.java) exercise this choice.

[Verification record](../verification/66-TwoEnds.md)
