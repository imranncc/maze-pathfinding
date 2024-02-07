# Report when both starting directions fit the same commands

A symmetric drawing cannot reveal which gate a walker chose.

Expose both successes instead of stopping at the first. Validate grammar first so a malformed command cannot be mistaken for an impossible walk.

## Regression check

Distinguish both, east only, west only and neither on short maps. Reject a dangling count.

Run `bash check EitherTest`. The [fixture and assertions](../../test/EitherTest.java) exercise this choice.

[Verification record](../verification/39-Either.md)
