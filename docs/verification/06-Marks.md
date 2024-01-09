# Trace both crossings of marked passages during exploration

**Passed on JDK 21.** The automated run reported `pass MarksTest`. The cumulative suite passed all 6 test programs available for this change.

## What the check covers

Walk a blind alley twice before escaping and exhaust a disconnected cycle.

## Reproduce

Run the following from the repository root.

```sh
bash check MarksTest
```

[Decision](../decisions/06-Marks.md) · [Check source](../../test/MarksTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Marks.java](../../src/Marks.java) | `81e29094286cdea0407321f694558a10d0a2449bbb84f276252889d30ad9a23e` |
| [test/MarksTest.java](../../test/MarksTest.java) | `2215b18d2b77ee36944d1463a4b114544cf55663e575f0dcaf986ae2d56c4f80` |
