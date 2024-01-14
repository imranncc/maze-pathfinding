# Compute remaining tolls by searching backward from the exit

**Passed on JDK 21.** The automated run reported `pass FieldTest`. The cumulative suite passed all 21 test programs available for this change.

## What the check covers

A traveller already on a nine pays one to enter the adjacent exit. A traveller at the entrance can detour for four. Return -1 for isolated cells.

## Reproduce

Run the following from the repository root.

```sh
bash check FieldTest
```

[Decision](../decisions/22-Field.md) · [Check source](../../test/FieldTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [src/Field.java](../../src/Field.java) | `0a596446a884808ec295e08d25141fd3e632a7db88cb5640de45da04465e349c` |
| [test/FieldTest.java](../../test/FieldTest.java) | `803c9f4f04206fe528f4bcb5e3ce42ee09045aba21895babd741fa1456893576` |
