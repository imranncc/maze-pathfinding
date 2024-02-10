# Count repeated passages independently of travel direction

**Passed on JDK 21.** The automated run reported `pass CrossingsTest`. The cumulative suite passed all 45 test programs available for this change.

## What the check covers

An explorer in a blind alley travels five moves over three passages. A tour around a square repeats a cell but no edge.

## Reproduce

Run the following from the repository root.

```sh
bash check CrossingsTest
```

[Decision](../decisions/46-Crossings.md) · [Check source](../../test/CrossingsTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Trail.java](../../src/Trail.java) | `161f825809d7a603acdc0c9ccee867fa6b39cd67593cf9db32dc97dc4899049c` |
| [test/CrossingsTest.java](../../test/CrossingsTest.java) | `2c1eafd7de48f213364d92609d3ddfd0c0d72d9367cda27ab92beb23ea914d94` |
