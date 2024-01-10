# Minimize turns among all shortest walks

**Passed on JDK 21.** The automated run reported `pass SmoothTest`. The cumulative suite passed all 9 test programs available for this change.

## What the check covers

Compare two six-move walks and reduce three turns to two.

## Reproduce

Run the following from the repository root.

```sh
bash check SmoothTest
```

[Decision](../decisions/09-Smooth.md) · [Check source](../../test/SmoothTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Smooth.java](../../src/Smooth.java) | `0f6fd605317c0588edac5576d8777a3ed71bac6f667a982ef389f53455286357` |
| [test/SmoothTest.java](../../test/SmoothTest.java) | `1c2e31fa5475139783b83ab098f56e156142bfd17523f7d1452185cb4f2f643a` |
