# Locate the first impossible move in expanded command space

A blocked move after a counted run needs the preceding pose and paid cost.

Return the last legal cell, heading and accumulated price on failure. An independent row and column calculation provides a second check on grid transitions at the cost of maintaining two implementations.

## How to challenge the choice

Stop before crossing a row break, retain the price of a revisited cell and distinguish early arrival from an unfinished walk.

Run `bash check TraceTest`. See [the test](../../test/TraceTest.java) for the fixture and assertion.

[Verification record](../verification/19-Trace.md)
