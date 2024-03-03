# Compare route strategies on a required stop or clearance

**Passed on JDK 21.** The automated run reported `pass DispatchTest`. The cumulative suite passed all 94 test programs available for this change.

## What the check covers

Reject zero or wrapped coordinates, retain a required backtrack and handle an impossible clearance.

## Reproduce

Run the following from the repository root.

```sh
bash check DispatchTest
```

[Decision](../decisions/95-Dispatch.md) · [Check source](../../test/DispatchTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/DispatchTest.java](../../test/DispatchTest.java) | `574e0996872469440ffaf8263eda89ef881c33f60bbabeffc07ccf2bbc5899a1` |
| [src/Bench.java](../../src/Bench.java) | `c25be9ca8a2cd3e5a4790b1a08922b386e4526b47cc994aa795b5a0c2425add8` |
