# Distinguish an isolated start from a repeated wall walk

**Passed on JDK 21.** The automated run reported `pass CycleTest`. The cumulative suite passed all 30 test programs available for this change.

## What the check covers

Report an eight-move perimeter cycle after the initial approach, zero movement for isolation and an actual route for a westward exit.

## Reproduce

Run the following from the repository root.

```sh
bash check CycleTest
```

[Decision](../decisions/31-Cycle.md) · [Check source](../../test/CycleTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Cycle.java](../../src/Cycle.java) | `80e4514e3d90e642019a02b29f97578218929bc495e9bfea1f151cf7d1988e6e` |
| [test/CycleTest.java](../../test/CycleTest.java) | `08a19e0d48fe80be3ef2afaaea0d46e2676dad3f0448295f3867a8726412643e` |
| [src/Wall.java](../../src/Wall.java) | `3ee294f0bdc483ab013d575462d690dcf49c6138c2ae65f87fdc9b2da59313ce` |
