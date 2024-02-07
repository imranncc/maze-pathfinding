# Reject lossy conversions when exporting side gates

**Passed on JDK 21.** The automated run reported `pass ExportTest`. The cumulative suite passed all 36 test programs available for this change.

## What the check covers

Round-trip an offset gate and reject an exposed side, reversed gate or toll.

## Reproduce

Run the following from the repository root.

```sh
bash check ExportTest
```

[Decision](../decisions/37-Export.md) · [Check source](../../test/ExportTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/ExportTest.java](../../test/ExportTest.java) | `b4685fd585d50583166667a0d8b68fad511b0d5c146ad7b741e8a4a5a125c32f` |
| [src/Gates.java](../../src/Gates.java) | `7d182d196ad7d7bf6cc573167c72c8109bdb9143c3f952565ce3afc93a9cb2e4` |
