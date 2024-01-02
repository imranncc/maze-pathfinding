# Translate compass steps into replayable relative turns

**Passed on JDK 21.** The automated run reported `pass WalkTest`. The cumulative suite passed all 4 test programs available for this change.

## What the check covers

Check all sixteen ordered heading pairs and a westward exit.

## Reproduce

Run the following from the repository root.

```sh
bash check WalkTest
```

[Decision](../decisions/04-Walk.md) · [Check source](../../test/WalkTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Walk.java](../../src/Walk.java) | `bde76048ccab5b33d11c88d1d3950949e3a52c683b0472e6019ecb092dddc778` |
| [test/WalkTest.java](../../test/WalkTest.java) | `dd4be669751b84230395af8e9513c32a6def134edb46473de2bb8149feb73a7f` |
