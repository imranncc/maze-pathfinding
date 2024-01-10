# Label turns and revisits on a checked route map

**Passed on JDK 21.** The automated run reported `pass OverlayTest`. The cumulative suite passed all 11 test programs available for this change.

## What the check covers

Preserve endpoints, distinguish revisits and corners, and reject a route through a wall.

## Reproduce

Run the following from the repository root.

```sh
bash check OverlayTest
```

[Decision](../decisions/11-Overlay.md) · [Check source](../../test/OverlayTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Overlay.java](../../src/Overlay.java) | `a22be5e890ef4f13c86dfe74601f6c598626de21d8c036933886ab12f85e8ec9` |
| [test/OverlayTest.java](../../test/OverlayTest.java) | `520b0b328d05bc50a517999c0684c383ed67f5efe677db771bbec1a864614210` |
