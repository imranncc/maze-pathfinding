# Check all endpoint pairs and walls on three-by-three maps

Fixed corners hide initial westward moves, immediate exits and interior starts.

Enumerate 72 ordered pairs with 128 masks each. Rotate tolls deterministically and compare optimized methods to a simple-path enumeration. Restrict exhaustive enumeration to tiny maps to avoid exponential growth.

## How to challenge the choice

Run 9,216 layouts. Require matching minimum tolls, shortest path counts, move and turn optima and replay of successful explorations.

Run `bash check PairsTest`. See [the test](../../test/PairsTest.java) for the fixture and assertion.

[Verification record](../verification/25-Pairs.md)
