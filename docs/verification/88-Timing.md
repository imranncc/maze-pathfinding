# Record raw paired timings with rotated method order

**Passed on JDK 21.** The automated run reported `pass TimingTest`. The cumulative suite passed all 87 test programs available for this change.

## What the check covers

Require each method in every rotation slot, nonnegative durations and equal route costs. Bound the repeat count.

## Reproduce

Run the following from the repository root.

```sh
bash check TimingTest
```

[Decision](../decisions/88-Timing.md) · [Check source](../../test/TimingTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/TimingTest.java](../../test/TimingTest.java) | `f758a1fbc8cdd26ec2f9a5ac2c7f4de9f2cd42950b5862566dd91fb85f2bfed4` |
| [src/Study.java](../../src/Study.java) | `fb0aaacbcbda27653894c4dce3164677d95cbbc5df95d3f806b2cb09f7acca6f` |
