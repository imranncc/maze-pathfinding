# Complete a legal prefix with a minimum-cost suffix

Restarting a search after a missed turn loses the current orientation and the cost already paid.

Follow strict decreases in the reverse field. Reorient the suffix relative to the heading after the last turn. Keep the expanded prefix, including unnecessary turns. Reject illegal prefixes.

## Regression check

Continue after turning south, retain an expensive first move and report a disconnected exit.

Run `bash check ResumeTest`. The [fixture and assertions](../../test/ResumeTest.java) exercise this choice.

[Verification record](../verification/50-Resume.md)
