# Replace heap ordering with ten rotating price buckets

**Passed on JDK 21.** The automated run reported `pass BucketsTest`. The cumulative suite passed all 68 test programs available for this change.

## What the check covers

Wrap the bucket ring multiple times, prefer a cheaper detour and exhaust an unreachable map.

## Reproduce

Run the following from the repository root.

```sh
bash check BucketsTest
```

[Decision](../decisions/69-Buckets.md) · [Check source](../../test/BucketsTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/BucketsTest.java](../../test/BucketsTest.java) | `a467e3c4c556d398beadf327ed447a76c1a81c313e1ddea7c3c7416329462351` |
| [src/Search.java](../../src/Search.java) | `5440a547ed381c8375bf8e6245181f77cc97b2e9a2fe4d7864a2357f597316f9` |
