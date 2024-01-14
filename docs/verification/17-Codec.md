# Check every short command stream and exact run limits

**Passed on JDK 21.** The automated run reported `pass CodecTest`. The cumulative suite passed all 16 test programs available for this change.

## What the check covers

Round-trip all 9,840 nonempty streams up to eight instructions, compact twice, then cross the exact expansion limit.

## Reproduce

Run the following from the repository root.

```sh
bash check CodecTest
```

[Decision](../decisions/17-Codec.md) · [Check source](../../test/CodecTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/CodecTest.java](../../test/CodecTest.java) | `eef53d0628b3af9683296aff341471b42f96f2eea41675981ad6aeb990ff0899` |
