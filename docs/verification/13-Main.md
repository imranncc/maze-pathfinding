# Expose bounded map input, route checks and comparisons

**Pending on JDK 21.** This revised check has not yet run.

## What the check covers

Read a regular map file. Reject a directory before opening it, report missing files and distinguish malformed commands from excessive input.

## Reproduce

Run the following from the repository root.

```sh
bash check MainTest
```

[Decision](../decisions/13-Main.md) · [Check source](../../test/MainTest.java)

## Files to check

| File | Candidate SHA-256 |
| --- | --- |
| [src/Main.java](../../src/Main.java) | `1b5928221c9fd1006deff8575075d3d74747c61d64e3dbab257f8ddbe594ab08` |
| [test/MainTest.java](../../test/MainTest.java) | `d364af0b3195ae98bf60a816e851846b8289fbbe0882af95805dade93014f129` |
