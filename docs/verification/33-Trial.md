# Report reproducible search work beside verified route metrics

**Passed on JDK 21.** The automated run reported `pass TrialTest`. The cumulative suite passed all 32 test programs available for this change.

## What the check covers

Use a narrow corridor where guidance cannot help and a toll detour where the cheapest path adds two moves. Reject disconnected input.

## Reproduce

Run the following from the repository root.

```sh
bash check TrialTest
```

[Decision](../decisions/33-Trial.md) · [Check source](../../test/TrialTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Trial.java](../../src/Trial.java) | `e3defc45bb1ec953443e700e08e8bbe379582b4d4a0ed3d0bafc79a7c59657f9` |
| [test/TrialTest.java](../../test/TrialTest.java) | `1918b9de3587f7e11c71db66e5e74e42093e897d347dc2dc5852432c6d71caf2` |
