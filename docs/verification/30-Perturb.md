# Compare replay diagnostics after single-command edits

**Passed on JDK 21.** The automated run reported `pass PerturbTest`. The cumulative suite passed all 29 test programs available for this change.

## What the check covers

Mutate compact routes after expansion. Require equal validity and prices and detect every command appended after arrival.

## Reproduce

Run the following from the repository root.

```sh
bash check PerturbTest
```

[Decision](../decisions/30-Perturb.md) · [Check source](../../test/PerturbTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/PerturbTest.java](../../test/PerturbTest.java) | `eac8c7e09ec931c99555ff0cbb7caae29fa8405a19592a38a8f9d936bb94ceec` |
