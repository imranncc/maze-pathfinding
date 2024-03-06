# Summarize rotated timing samples without discarding outliers

A fast minimum can hide a slow tail or an incomplete timing round.

Require complete ordered rotations with equal prices. Use nearest-rank percentiles and print sample size, median, 90th percentile and maximum. Never use elapsed time as a test threshold.

Normalize CRLF before removing one optional final line ending. Preserve empty rows when splitting so malformed records cannot disappear silently.

## Regression check

Preserve the outlier across LF and CRLF input. Reject a missing slot, inconsistent prices, a bare carriage return and extra blank rows.

Run `bash check QuantilesTest`. The [fixture and assertions](../../test/QuantilesTest.java) exercise this choice.

[Verification record](../verification/97-Quantiles.md)
