# Read long routes from bounded ASCII files

**Passed on JDK 21.** The automated run reported `pass InspectTest`. The cumulative suite passed all 19 test programs available for this change.

## What the check covers

Use a 160,001-command route from disk, handle CRLF and fail on extra lines, missing bytes or a file over budget.

## Reproduce

Run the following from the repository root.

```sh
bash check InspectTest
```

[Decision](../decisions/20-Inspect.md) · [Check source](../../test/InspectTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Inspect.java](../../src/Inspect.java) | `b16ce09a36e577e4c21049e4af1108d66a7ffc3560d82b4a61771e5dab8fac59` |
| [test/InspectTest.java](../../test/InspectTest.java) | `178a243913b013a572d84aad6cb29eabeb20d168f04136db414e7cac04294b5f` |
