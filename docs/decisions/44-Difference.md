# Find the first changed instruction across different encodings

Two strings can describe the same instruction sequence despite different grouping.

Compare spans in lockstep. A missing suffix differs at the first absent position. Equality here is stronger than reaching the same exit.

## Regression check

Match differently grouped runs, identify a late mismatch and detect a strict prefix.

Run `bash check DifferenceTest`. The [fixture and assertions](../../test/DifferenceTest.java) exercise this choice.

[Verification record](../verification/44-Difference.md)
