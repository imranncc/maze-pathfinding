# Expose repeatable cases, timing samples and tie analysis

A table without the exact map makes a discrepancy hard to reproduce.

Resolve only known case names. Emit the map, the row or the raw timing records independently. Keep fixture generation outside the measured region.

## Regression check

Rebuild a case by ID and compare the row, reject an unknown ID and validate round counts.

Run `bash check StudyRunnerTest`. The [fixture and assertions](../../test/StudyRunnerTest.java) exercise this choice.

[Verification record](../verification/96-StudyRunner.md)
