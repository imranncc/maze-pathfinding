# Run seeded terrain and route experiments from the terminal

**Passed on JDK 21.** The automated run reported `pass LabTest`. The cumulative suite passed all 33 test programs available for this change.

## What the check covers

Generate a two-room map, check correct shortcut analysis, compare duplicate corpus results and reject incomplete options.

## Reproduce

Run the following from the repository root.

```sh
bash check LabTest
```

[Decision](../decisions/34-Lab.md) · [Check source](../../test/LabTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Lab.java](../../src/Lab.java) | `f5e37a7227b7e98ab7533aa6fbb9d862951579aff88c4358c65bb2acbe791269` |
| [test/LabTest.java](../../test/LabTest.java) | `952f55d6902418cd0d238436679d4c5b08dcaaea0876977d6b4d1e012e8bbda5` |
