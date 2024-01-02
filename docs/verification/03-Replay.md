# Verify submitted walks independently of solver choices

**Passed on JDK 21.** The automated run reported `pass ReplayTest`. The cumulative suite passed all 3 test programs available for this change.

## What the check covers

Accept both arms of a square, count terrain once per entry and reject collisions, short paths and trailing turns.

## Reproduce

Run the following from the repository root.

```sh
bash check ReplayTest
```

[Decision](../decisions/03-Replay.md) · [Check source](../../test/ReplayTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Replay.java](../../src/Replay.java) | `c78481b274427b119bd83b6a875530555c1ff55794dfa1f457ab4d5fdda493d8` |
| [test/ReplayTest.java](../../test/ReplayTest.java) | `33d726970971343e28a669b49322cb613f5b383ddb04a50ca03aa1ce1fadc397` |
