# Show route alternatives under movement and steering limits

**Passed on JDK 21.** The automated run reported `pass OffersTest`. The cumulative suite passed all 92 test programs available for this change.

## What the check covers

On a toll grid compare all three offers, the deadline choice and the steering penalty. Report infeasibility instead of a blank route.

## Reproduce

Run the following from the repository root.

```sh
bash check OffersTest
```

[Decision](../decisions/93-Offers.md) · [Check source](../../test/OffersTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/OffersTest.java](../../test/OffersTest.java) | `68766f9e118025490b76afc769706bcf164ae43de8de8f1d4ac9fb3e7a18496b` |
| [src/Bench.java](../../src/Bench.java) | `12f798fd5ac2013cbe526d95bcb4cc6979575670d1fa558f28290958ec3bd011` |
