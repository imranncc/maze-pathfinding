# Rotate rectangular mazes and reverse their endpoints

Square-only tests can hide a swapped width and height or a mistaken initial heading.

Rotate positions and cardinal moves together. Re-encode commands from east after rotation. Swapping endpoints preserves path price here because both endpoints cost one. Turn counts depend on the initial pose.

## How to challenge the choice

On 20 rectangular maps, check all four orientations and both travel directions. Compare shortest counts, costs and transformed route validity.

Run `bash check SymmetryTest`. See [the test](../../test/SymmetryTest.java) for the fixture and assertion.

[Verification record](../verification/29-Symmetry.md)
