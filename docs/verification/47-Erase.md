# Remove closed excursions without inventing shortcuts

**Passed on JDK 21.** The automated run reported `pass EraseTest`. The cumulative suite passed all 46 test programs available for this change.

## What the check covers

Remove two retraced edges and a square loop. Keep a longer loop-free toll detour unchanged.

## Reproduce

Run the following from the repository root.

```sh
bash check EraseTest
```

[Decision](../decisions/47-Erase.md) · [Check source](../../test/EraseTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/EraseTest.java](../../test/EraseTest.java) | `596991cb8f2b9aa1c04b8bb76f9d68f5c0f19c3256fb81576acf035c000943a2` |
| [src/Trail.java](../../src/Trail.java) | `f3f356f6cdeac50563c278a3054165a8a2393cfcd714c30a61a300be4fcf589f` |
