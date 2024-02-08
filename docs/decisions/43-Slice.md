# Extract instruction intervals without expanding long runs

Copying a failing prefix by character index can split a multi-digit count.

Intersect inclusive command intervals with token spans. Preserve token boundaries so the source remains recognizable. Reject a truncated request instead of clipping.

## Regression check

Slice across two turns and part of a forward run. Extract a single instruction at the maximum offset.

Run `bash check SliceTest`. The [fixture and assertions](../../test/SliceTest.java) exercise this choice.

[Verification record](../verification/43-Slice.md)
