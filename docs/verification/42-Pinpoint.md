# Map the first collision back to its counted token

**Passed on JDK 21.** The automated run reported `pass PinpointTest`. The cumulative suite passed all 41 test programs available for this change.

## What the check covers

Locate the third forward move in a run and distinguish a collision from movement after arrival.

## Reproduce

Run the following from the repository root.

```sh
bash check PinpointTest
```

[Decision](../decisions/42-Pinpoint.md) · [Check source](../../test/PinpointTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/PinpointTest.java](../../test/PinpointTest.java) | `3b3562ed490aa98918c9ad8a560e6c4a503da82a59c43dc78addcdec86f2af10` |
| [src/Runs.java](../../src/Runs.java) | `058acfbacf85073641e986c1783af2b0a8afd1b0b3f766d21266ba21826c1332` |
