# Locate the first impossible move in expanded command space

**Passed on JDK 21.** The automated run reported `pass TraceTest`. The cumulative suite passed all 18 test programs available for this change.

## What the check covers

Stop before crossing a row break, retain the price of a revisited cell and distinguish early arrival from an unfinished walk.

## Reproduce

Run the following from the repository root.

```sh
bash check TraceTest
```

[Decision](../decisions/19-Trace.md) · [Check source](../../test/TraceTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Trace.java](../../src/Trace.java) | `40b456b84e3185e06ea0b73f19c473e3b00e95d564eea9564f17bb5227a26f48` |
| [test/TraceTest.java](../../test/TraceTest.java) | `0072a788b5ccc4eba6ab589b3f6906f5c27243488107253acf385690da7211a7` |
