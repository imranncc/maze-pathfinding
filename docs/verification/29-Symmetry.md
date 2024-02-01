# Rotate rectangular mazes and reverse their endpoints

**Passed on JDK 21.** The automated run reported `pass SymmetryTest`. The cumulative suite passed all 28 test programs available for this change.

## What the check covers

On 20 rectangular maps, check all four orientations and both travel directions. Compare shortest counts, costs and transformed route validity.

## Reproduce

Run the following from the repository root.

```sh
bash check SymmetryTest
```

[Decision](../decisions/29-Symmetry.md) · [Check source](../../test/SymmetryTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/SymmetryTest.java](../../test/SymmetryTest.java) | `5ae71a8e6552ad4a77fd4494672230937920e34d4fa7856ac3ef2286f641d198` |
