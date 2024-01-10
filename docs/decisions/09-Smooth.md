# Minimize turns among all shortest walks

Merging arrivals with different headings discards cheaper continuations.

Retain distinct incoming headings within a shortest-distance layer. Only equal-length prefixes compete on turns. This uses more memory than a single predecessor but keeps the primary distance objective intact.

## Regression check

Compare two six-move walks and reduce three turns to two.

Run `bash check SmoothTest`. Inspect [the check](../../test/SmoothTest.java) for the exact inputs and expected results.

[Verification record](../verification/09-Smooth.md)
