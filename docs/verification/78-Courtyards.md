# Generate paired courtyards with optional bypass gates

**Passed on JDK 21.** The automated run reported `pass CourtyardsTest`. The cumulative suite passed all 77 test programs available for this change.

## What the check covers

Require one repair with no doors, a forced door with one and no mandatory intermediate cell with two.

## Reproduce

Run the following from the repository root.

```sh
bash check CourtyardsTest
```

[Decision](../decisions/78-Courtyards.md) · [Check source](../../test/CourtyardsTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/CourtyardsTest.java](../../test/CourtyardsTest.java) | `11839d5c7904143369af10d85a4e40457d20fe84fc3ee15c93fb89e81089f28f` |
| [src/Sites.java](../../src/Sites.java) | `a7706c17ebe9a2bc4de1b9c9550edddf3e49b3af06a8e2ae9bfb784bbe7c655a` |
