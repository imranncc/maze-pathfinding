# Require a checkpoint before allowing the first exit

Concatenating ordinary shortest paths can pass through the exit before the checkpoint.

Search the product of cell and checkpoint status. Revisit the same cell in the second layer when a branch must be retraced. Prioritize fewest moves.

## Regression check

Visit a dead-end checkpoint and return through the entrance. Reject a point beyond the exit and a wall.

Run `bash check CheckpointTest`. The [fixture and assertions](../../test/CheckpointTest.java) exercise this choice.

[Verification record](../verification/61-Checkpoint.md)
