# Index counted instructions by source and expanded position

**Passed on JDK 21.** The automated run reported `pass RunIndexTest`. The cumulative suite passed all 40 test programs available for this change.

## What the check covers

Locate a two-digit run after a gap. Reject leading zeroes, dangling counts, split numbers and excess expansion.

## Reproduce

Run the following from the repository root.

```sh
bash check RunIndexTest
```

[Decision](../decisions/41-RunIndex.md) · [Check source](../../test/RunIndexTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Runs.java](../../src/Runs.java) | `de96155ec2373b3f05fff3eecefffe3291e3c9de1f0525cb7bdec8de31cbc168` |
| [test/RunIndexTest.java](../../test/RunIndexTest.java) | `f3b4f63088f52caaba98bfeca7b00f91ce8ec00236b419ff466e987a3c3d1df6` |
