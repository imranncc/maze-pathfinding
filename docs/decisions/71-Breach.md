# Find the fewest wall openings needed to connect two rooms

A disconnected map needs an explanation of the smallest structural repair.

Use zero-one BFS with free motion on existing floors and unit cost on wall entry. Reconstruct a proposed drawing in memory. Ignore terrain tolls and never alter the input.

## Regression check

Open exactly two barriers, leave a reachable map untouched and prefer a no-cut detour over drilling a direct shortcut.

Run `bash check BreachTest`. The [fixture and assertions](../../test/BreachTest.java) exercise this choice.

[Verification record](../verification/71-Breach.md)
