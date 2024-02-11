# Measure isolated regions and independent cycles

**Passed on JDK 21.** The automated run reported `pass ComponentsTest`. The cumulative suite passed all 50 test programs available for this change.

## What the check covers

Distinguish a single square, two isolated cells and a reachable exit beside an isolated room.

## Reproduce

Run the following from the repository root.

```sh
bash check ComponentsTest
```

[Decision](../decisions/51-Components.md) · [Check source](../../test/ComponentsTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Network.java](../../src/Network.java) | `d9e52e30158f36a2293f726e8086475faa691a080994907aac873e25c5182c51` |
| [test/ComponentsTest.java](../../test/ComponentsTest.java) | `1abb15aa99d83aeb05233f89968156fa7594ac776b63299d20e39e7b5aedf4af` |
