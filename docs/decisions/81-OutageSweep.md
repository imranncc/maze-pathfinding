# Rank single-cell failures by disconnection and added toll

Reviewers need to distinguish catastrophic closures from minor detours.

Only inspect cells on one cheapest path. Closing any other cell leaves that optimum feasible. Sort disconnections first, then higher additional toll and row-major position. Cap repeated searches by projected work.

## Regression check

Compare the selected cells with an exhaustive sweep on a small warehouse. Check tie order on a corridor and reject a large unbounded request.

Run `bash check OutageSweepTest`. The [fixture and assertions](../../test/OutageSweepTest.java) exercise this choice.

[Verification record](../verification/81-OutageSweep.md)
