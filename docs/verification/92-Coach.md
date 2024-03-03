# Explain route waste and suggest a verified continuation

**Passed on JDK 21.** The automated run reported `pass CoachTest`. The cumulative suite passed all 91 test programs available for this change.

## What the check covers

Distinguish a spin from a loop, a costly shortcut from a missed exit and an unfinished route from a collision.

## Reproduce

Run the following from the repository root.

```sh
bash check CoachTest
```

[Decision](../decisions/92-Coach.md) · [Check source](../../test/CoachTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/CoachTest.java](../../test/CoachTest.java) | `c71a60976833d37f1f81c30f42f8a0c346091b510cdfef503a93d4f0464aac97` |
| [src/Bench.java](../../src/Bench.java) | `ef8b792ba7abb32cbf866a77ccbcf538095cc65aee627516e0578ce760d67e75` |
