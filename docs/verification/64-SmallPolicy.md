# Cross-check route policies by enumerating simple walks

**Passed on JDK 21.** The automated run reported `pass SmallPolicyTest`. The cumulative suite passed all 63 test programs available for this change.

## What the check covers

On all 128 corner masks with rotating tolls, compare returned scores and reconstructed walks to independent optima.

## Reproduce

Run the following from the repository root.

```sh
bash check SmallPolicyTest
```

[Decision](../decisions/64-SmallPolicy.md) · [Check source](../../test/SmallPolicyTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/SmallPolicyTest.java](../../test/SmallPolicyTest.java) | `4e183b3dad0a146e656cb35647ff48c0192524f215160cbfb946eee9269acc4d` |
