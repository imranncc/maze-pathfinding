# Generate a second tree family by joining room components

A depth-first generator favors long unbranched corridors. A second construction helps test whether that shape drives a result.

Shuffle candidate walls with a seeded generator. Open a wall only between different components and join by size. Both tree families use the same physical room positions.

## Regression check

Across 32 seeds require one component, no cycles, the expected cell count and deterministic reconstruction. Check a one-column boundary.

Run `bash check KruskalTest`. The [fixture and assertions](../../test/KruskalTest.java) exercise this choice.

[Verification record](../verification/79-Kruskal.md)
