# Recover full walks from a compressed junction search

A sequence of junction IDs omits the actual turns and can confuse parallel passages.

Retain the first direction and length on each predecessor edge. Follow the unique continuation through degree-two cells. Keep full route replay as the acceptance criterion.

## Regression check

Take the cheaper branch of a ring, reconstruct a long bent route and handle an isolated goal.

Run `bash check JunctionsTest`. The [fixture and assertions](../../test/JunctionsTest.java) exercise this choice.

[Verification record](../verification/73-Junctions.md)
