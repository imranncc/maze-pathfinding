# Compare replayed distances, turns and tolls across solvers

**Passed on JDK 21.** The automated run reported `pass CompareTest`. The cumulative suite passed all 12 test programs available for this change.

## What the check covers

Show a stopped wall walk beside a successful search and report unreachable on an isolated exit.

## Reproduce

Run the following from the repository root.

```sh
bash check CompareTest
```

[Decision](../decisions/12-Compare.md) · [Check source](../../test/CompareTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Compare.java](../../src/Compare.java) | `87da23cadf4da3253a211adefbf41d44e6ce583c56db63044e2126ecff6ba8fe` |
| [test/CompareTest.java](../../test/CompareTest.java) | `98719e7740c0fafc9b233bc673c71a2a6098cdbac818c7363426f759c432f806` |
