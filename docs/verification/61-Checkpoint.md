# Require a checkpoint before allowing the first exit

**Passed on JDK 21.** The automated run reported `pass CheckpointTest`. The cumulative suite passed all 60 test programs available for this change.

## What the check covers

Visit a dead-end checkpoint and return through the entrance. Reject a point beyond the exit and a wall.

## Reproduce

Run the following from the repository root.

```sh
bash check CheckpointTest
```

[Decision](../decisions/61-Checkpoint.md) · [Check source](../../test/CheckpointTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/CheckpointTest.java](../../test/CheckpointTest.java) | `794388069d52299ee1f2dc2ce444dea64f3fbf6d0e556a3690368163e738b8ea` |
| [src/Planner.java](../../src/Planner.java) | `f41b188945e276d712359ce418ed4fdbdc04b084c3a03104cfdc696b7408c2c6` |
