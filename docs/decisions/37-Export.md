# Reject lossy conversions when exporting side gates

A plain drawing cannot represent terrain prices or internal endpoints.

Refuse maps with unrepresentable cells instead of flattening tolls or silently adding new entrances.

## Regression check

Round-trip an offset gate and reject an exposed side, reversed gate or toll.

Run `bash check ExportTest`. The [fixture and assertions](../../test/ExportTest.java) exercise this choice.

[Verification record](../verification/37-Export.md)
