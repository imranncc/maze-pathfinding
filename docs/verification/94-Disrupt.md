# Explain disconnections and price-sensitive closures

**Passed on JDK 21.** The automated run reported `pass DisruptTest`. The cumulative suite passed all 93 test programs available for this change.

## What the check covers

Check two repair openings, one corridor outage, a bypass price and a map without sensitive cells.

## Reproduce

Run the following from the repository root.

```sh
bash check DisruptTest
```

[Decision](../decisions/94-Disrupt.md) · [Check source](../../test/DisruptTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/DisruptTest.java](../../test/DisruptTest.java) | `9dbbced2c573e20942db52e6bfddb0a7c5b4a7ff68b2a9392e33791539590a29` |
| [src/Bench.java](../../src/Bench.java) | `1848e641a99d37472555de57511c0a97e8946827ea0eb2ab7489139b775c85af` |
