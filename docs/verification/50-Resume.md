# Complete a legal prefix with a minimum-cost suffix

**Passed on JDK 21.** The automated run reported `pass ResumeTest`. The cumulative suite passed all 49 test programs available for this change.

## What the check covers

Continue after turning south, retain an expensive first move and report a disconnected exit.

## Reproduce

Run the following from the repository root.

```sh
bash check ResumeTest
```

[Decision](../decisions/50-Resume.md) · [Check source](../../test/ResumeTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/ResumeTest.java](../../test/ResumeTest.java) | `17bf0ddb512a3f8159a16f311540f57157825798ff7fbfd9f99adbdf6d7ec331` |
| [src/Trail.java](../../src/Trail.java) | `a714e5a2eb9de0c96bdbf9cd9919110a2ed57b75b0103dea1342673110415aa0` |
