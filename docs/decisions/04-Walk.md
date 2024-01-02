# Translate compass steps into replayable relative turns

Absolute headings lose the current orientation at corners.

Keep the current compass heading in the encoder. Emit two right turns for a reversal so the same movement sequence has one stable representation. A left turn remains a single instruction.

## Regression check

Check all sixteen ordered heading pairs and a westward exit.

Run `bash check WalkTest`. Inspect [the check](../../test/WalkTest.java) for the exact inputs and expected results.

[Verification record](../verification/04-Walk.md)
