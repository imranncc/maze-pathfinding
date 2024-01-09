# Find shortest walks by marking cells on enqueue

**Passed on JDK 21.** The automated run reported `pass FewestTest`. The cumulative suite passed all 7 test programs available for this change.

## What the check covers

Prefer the direct two moves across expensive terrain and reject disconnected goals.

## Reproduce

Run the following from the repository root.

```sh
bash check FewestTest
```

[Decision](../decisions/07-Fewest.md) · [Check source](../../test/FewestTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Fewest.java](../../src/Fewest.java) | `599f3ab0f8e8b70863609c0b77ccef57fbf58594dadc9d019958086537eef5bc` |
| [test/FewestTest.java](../../test/FewestTest.java) | `fadb998f59fff8bce40f04549f04e887526626df0cd4233f1879859588301ff6` |
