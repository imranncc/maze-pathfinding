# Differentially check compact syntax including malformed counts

Two parsers can disagree at the boundary between spaces, counts and instructions.

Use a small regular grammar as a third opinion. Restrict the enumeration to short inputs where all accepted counts fit the expansion cap. Compare semantics as well as acceptance.

## Regression check

Enumerate 19,608 strings of length zero through five from seven symbols. Reject a split count even when the adjacent tokens would otherwise be valid.

Run `bash check GrammarTest`. The [fixture and assertions](../../test/GrammarTest.java) exercise this choice.

[Verification record](../verification/45-Grammar.md)
