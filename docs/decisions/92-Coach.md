# Explain route waste and suggest a verified continuation

A route may waste turns, crossings or tolls for different reasons.

Report those quantities separately. For a legal unfinished prefix return a least-cost continuation and verify the composed result. Never repair a collision by silently changing an earlier command.

## Regression check

Distinguish a spin from a loop, a costly shortcut from a missed exit and an unfinished route from a collision.

Run `bash check CoachTest`. The [fixture and assertions](../../test/CoachTest.java) exercise this choice.

[Verification record](../verification/92-Coach.md)
