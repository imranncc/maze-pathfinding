# Expose repeatable cases, timing samples and tie analysis

**Passed on JDK 21.** The automated run reported `pass StudyRunnerTest`. The cumulative suite passed all 95 test programs available for this change.

## What the check covers

Rebuild a case by ID and compare the row, reject an unknown ID and validate round counts.

## Reproduce

Run the following from the repository root.

```sh
bash check StudyRunnerTest
```

[Decision](../decisions/96-StudyRunner.md) · [Check source](../../test/StudyRunnerTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/StudyRunnerTest.java](../../test/StudyRunnerTest.java) | `53d599407516745cd5d5ad9642b42c08f77c6c5bc4a9831a5d3aabec2836633f` |
| [src/Bench.java](../../src/Bench.java) | `e36b7cd6772859a5256f3df1a77a37c96fe5fbbbd09767e074e683b8f4064b7d` |
