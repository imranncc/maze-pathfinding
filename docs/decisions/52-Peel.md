# Prune dead ends while protecting the entrance and exit

Repeatedly scanning an entire drawing for leaves is quadratic in a long corridor.

Queue cells when their remaining degree falls to one. Preserve both endpoints. A detached cycle can survive, so this removes leaves rather than proving relevance to a solution.

## Regression check

Collapse an entire hanging branch, preserve a forced corridor and keep a square loop intact.

Run `bash check PeelTest`. The [fixture and assertions](../../test/PeelTest.java) exercise this choice.

[Verification record](../verification/52-Peel.md)
