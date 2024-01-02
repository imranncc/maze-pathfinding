# Verify submitted walks independently of solver choices

Matching one generated string rejects valid detours.

Interpret the submitted walk from the entrance. Charge every entry and stop on the first arrival at the exit. A longer valid route still passes, while a trailing turn fails even if the final position is correct.

## Regression check

Accept both arms of a square, count terrain once per entry and reject collisions, short paths and trailing turns.

Run `bash check ReplayTest`. Inspect [the check](../../test/ReplayTest.java) for the exact inputs and expected results.

[Verification record](../verification/03-Replay.md)
