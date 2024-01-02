# Round-trip compact runs without unbounded expansion

**Passed on JDK 21.** The automated run reported `pass CommandsTest`. The cumulative suite passed all 2 test programs available for this change.

## What the check covers

Normalize spaced runs, reject zero, dangling digits, split counts and expansion over the limit.

## Reproduce

Run the following from the repository root.

```sh
bash check CommandsTest
```

[Decision](../decisions/02-Commands.md) · [Check source](../../test/CommandsTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Commands.java](../../src/Commands.java) | `e7f0f6cbe58af3e5099635f9a73ba702c60d70b88f39f0cb1c1efc8cc7c2f39e` |
| [test/CommandsTest.java](../../test/CommandsTest.java) | `b7e273594d9e03a2bbb5d5c4105cd43637a32e4d66c4c9f8e4dda871dc761178` |
