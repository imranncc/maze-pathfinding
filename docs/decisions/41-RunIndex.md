# Index counted instructions by source and expanded position

Expanded failures are difficult to find in long compressed strings.

Store one span per token with one-based source and execution indices. Bound counts before multiplication can overflow. Spaces may separate tokens but cannot split a count.

## Regression check

Locate a two-digit run after a gap. Reject leading zeroes, dangling counts, split numbers and excess expansion.

Run `bash check RunIndexTest`. The [fixture and assertions](../../test/RunIndexTest.java) exercise this choice.

[Verification record](../verification/41-RunIndex.md)
