# Stress structural predictions under every local wall edit

A one-cell change can close a corridor, create a loop or join a detached component.

Toggle every non-endpoint position in three compact drawings. Check monotone distance under a single opening or closure, replay restored paths and compare with the original cut set.

## Regression check

Cover walls and floors on a tree, a warehouse and a two-door court. Stop if a predicted critical cell leaves an exit route.

Run `bash check SingleFaultTest`. The [fixture and assertions](../../test/SingleFaultTest.java) exercise this choice.

[Verification record](../verification/84-SingleFault.md)
