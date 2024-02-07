# Import space-delimited mazes without trimming edge gates

**Passed on JDK 21.** The automated run reported `pass SideTest`. The cumulative suite passed all 35 test programs available for this change.

## What the check covers

Open a CRLF layout with a trailing space. Reject duplicate gates, open corners and truncated rows.

## Reproduce

Run the following from the repository root.

```sh
bash check SideTest
```

[Decision](../decisions/36-Side.md) · [Check source](../../test/SideTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Gates.java](../../src/Gates.java) | `326d93130a8caa1abf16b7231f65b14344593c6542cc7af7b46074a04aea054d` |
| [test/SideTest.java](../../test/SideTest.java) | `21cf42a031b321fdc096730b84dd96b696bb6ed0b57bad57eae1b81b37846f63` |
