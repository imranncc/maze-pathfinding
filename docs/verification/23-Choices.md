# Count shortest walks and mark unavoidable cells

**Passed on JDK 21.** The automated run reported `pass ChoicesTest`. The cumulative suite passed all 22 test programs available for this change.

## What the check covers

Check two branches that reunite, no route, and saturation on an open square with more than 63 bits of path multiplicity.

## Reproduce

Run the following from the repository root.

```sh
bash check ChoicesTest
```

[Decision](../decisions/23-Choices.md) · [Check source](../../test/ChoicesTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Choices.java](../../src/Choices.java) | `70993cb2cf573a24a26f79f74a793fe6d988f4d7c6f2d99bd7bde5f01b8849b9` |
| [test/ChoicesTest.java](../../test/ChoicesTest.java) | `1d214acb95248b673a4d534248488aa0e0f24b39e690399e551a9ad59b20a233` |
