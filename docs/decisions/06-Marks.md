# Trace both crossings of marked passages during exploration

A route assembled from visited cells can teleport across a backtrack.

Mark both ends of each passage and record the return trip. A stack containing only the final solution would undercount exploration. Immediately retrace a newly discovered edge to a known junction.

## Regression check

Walk a blind alley twice before escaping and exhaust a disconnected cycle.

Run `bash check MarksTest`. Inspect [the check](../../test/MarksTest.java) for the exact inputs and expected results.

[Verification record](../verification/06-Marks.md)
