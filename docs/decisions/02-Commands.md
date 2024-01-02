# Round-trip compact runs without unbounded expansion

Count prefixes can overflow or conceal invalid commands.

Parse counts before allocating a repeated run. A fixed expansion ceiling makes memory use predictable. Require ASCII digits and keep spaces between complete tokens so a broken count cannot change its meaning.

## Regression check

Normalize spaced runs, reject zero, dangling digits, split counts and expansion over the limit.

Run `bash check CommandsTest`. Inspect [the check](../../test/CommandsTest.java) for the exact inputs and expected results.

[Verification record](../verification/02-Commands.md)
