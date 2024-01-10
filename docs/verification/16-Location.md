# Report row widths and invalid map coordinates

**Passed on JDK 21.** The automated run reported `pass LocationTest`. The cumulative suite passed all 15 test programs available for this change.

## What the check covers

Reject a space in column two, a short line and a bare carriage return at their first offending coordinates. Preserve CRLF support.

## Reproduce

Run the following from the repository root.

```sh
bash check LocationTest
```

[Decision](../decisions/16-Location.md) · [Check source](../../test/LocationTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/LocationTest.java](../../test/LocationTest.java) | `1a76e6ec62e9d5fb8cea7d0642714d9083045666af7e6d80fe05631b2489991d` |
| [src/Grid.java](../../src/Grid.java) | `2caa674a1a0cf1f367f014013965b3d39209a683f7bccc33cc5e54ac468ff154` |
