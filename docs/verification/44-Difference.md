# Find the first changed instruction across different encodings

**Passed on JDK 21.** The automated run reported `pass DifferenceTest`. The cumulative suite passed all 43 test programs available for this change.

## What the check covers

Match differently grouped runs, identify a late mismatch and detect a strict prefix.

## Reproduce

Run the following from the repository root.

```sh
bash check DifferenceTest
```

[Decision](../decisions/44-Difference.md) · [Check source](../../test/DifferenceTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/DifferenceTest.java](../../test/DifferenceTest.java) | `6d53010fb8e442ec1dd47d4ccb8915b85638a3d07812e3adfaba5d2bf9de4269` |
| [src/Runs.java](../../src/Runs.java) | `f5d9f81051eb7f99e418b1010793e4c20089956ebba67c9dc647f56c411f0c4a` |
