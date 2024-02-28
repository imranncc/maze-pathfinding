# Generate long single-route switchbacks with known length

**Passed on JDK 21.** The automated run reported `pass SwitchbacksTest`. The cumulative suite passed all 76 test programs available for this change.

## What the check covers

Check both exit sides and a 255 by 255 drawing with 128 runs. Verify the compressed search settles only two junctions.

## Reproduce

Run the following from the repository root.

```sh
bash check SwitchbacksTest
```

[Decision](../decisions/77-Switchbacks.md) · [Check source](../../test/SwitchbacksTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/SwitchbacksTest.java](../../test/SwitchbacksTest.java) | `d6ef77cbec8d200d6dd6cbf3f2b3d38db34bd2ae143eefd2187efc273ea5e00d` |
| [src/Sites.java](../../src/Sites.java) | `907798dc16963fa73104f67def5c6f2acaab517011ed186f3d66276132855172` |
