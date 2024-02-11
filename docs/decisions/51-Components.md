# Measure isolated regions and independent cycles

A reachable exit says little about disconnected rooms elsewhere.

Label all components with an iterative flood. Count undirected edges once and use edges minus vertices plus components for independent cycles. Isolated cells count as regions.

## Regression check

Distinguish a single square, two isolated cells and a reachable exit beside an isolated room.

Run `bash check ComponentsTest`. The [fixture and assertions](../../test/ComponentsTest.java) exercise this choice.

[Verification record](../verification/51-Components.md)
