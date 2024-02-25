# Find the fewest wall openings needed to connect two rooms

**Passed on JDK 21.** The automated run reported `pass BreachTest`. The cumulative suite passed all 70 test programs available for this change.

## What the check covers

Open exactly two barriers, leave a reachable map untouched and prefer a no-cut detour over drilling a direct shortcut.

## Reproduce

Run the following from the repository root.

```sh
bash check BreachTest
```

[Decision](../decisions/71-Breach.md) · [Check source](../../test/BreachTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/BreachTest.java](../../test/BreachTest.java) | `7b30c79082f9eb69716bfee9c1d927b59ec2f5906b84d83a118e684b84cbdf11` |
| [src/Search.java](../../src/Search.java) | `4d6dcae4b6d27e8c206dab1f00d6752329f012ff094adb106a10c890ba8ff93b` |
