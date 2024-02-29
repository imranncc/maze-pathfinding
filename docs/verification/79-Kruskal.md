# Generate a second tree family by joining room components

**Passed on JDK 21.** The automated run reported `pass KruskalTest`. The cumulative suite passed all 78 test programs available for this change.

## What the check covers

Across 32 seeds require one component, no cycles, the expected cell count and deterministic reconstruction. Check a one-column boundary.

## Reproduce

Run the following from the repository root.

```sh
bash check KruskalTest
```

[Decision](../decisions/79-Kruskal.md) · [Check source](../../test/KruskalTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/KruskalTest.java](../../test/KruskalTest.java) | `eee783fa5a900430ba058801ec9ea2fae71545b3ec0e419a7a6512406cf5c684` |
| [src/Sites.java](../../src/Sites.java) | `abedc2ba2a00f6a98bb4adc4f070dbf97e04db7e5b61d43b5dc1214c4dd29558` |
