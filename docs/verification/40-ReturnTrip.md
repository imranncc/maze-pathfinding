# Construct a return walk from actual visited edges

**Passed on JDK 21.** The automated run reported `pass ReturnTripTest`. The cumulative suite passed all 39 test programs available for this change.

## What the check covers

Recover a westward return at a corner and detect premature arrival after an entrance revisit.

## Reproduce

Run the following from the repository root.

```sh
bash check ReturnTripTest
```

[Decision](../decisions/40-ReturnTrip.md) · [Check source](../../test/ReturnTripTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/ReturnTripTest.java](../../test/ReturnTripTest.java) | `4da8e1ebb1fde008bee124b518af0c53b3165eea175325e490cdb700433bd253` |
| [src/Gates.java](../../src/Gates.java) | `bcbb49c4af7926cc1f7409c8a9549d89e4a7356c6d57638f55961c200883ed08` |
