# Check every short command stream and exact run limits

Examples with a single repeated token miss changes of direction at a run boundary.

Exhaustive short streams give a fixed finite domain. Pair them with a large count boundary because no short stream can expose expansion overflow.

## How to challenge the choice

Round-trip all 9,840 nonempty streams up to eight instructions, compact twice, then cross the exact expansion limit.

Run `bash check CodecTest`. See [the test](../../test/CodecTest.java) for the fixture and assertion.

[Verification record](../verification/17-Codec.md)
