# Locate the first move that exceeds an entry budget

**Passed on JDK 21.** The automated run reported `pass BudgetTest`. The cumulative suite passed all 48 test programs available for this change.

## What the check covers

Spend exactly ten, miss by one and detect a budget breach on the return to the entrance.

## Reproduce

Run the following from the repository root.

```sh
bash check BudgetTest
```

[Decision](../decisions/49-Budget.md) · [Check source](../../test/BudgetTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/BudgetTest.java](../../test/BudgetTest.java) | `209fb2999a456102b3b24531a5d7a40d3518df055581b3bd7b9a0a93af8acad1` |
| [src/Trail.java](../../src/Trail.java) | `c738c7d23028c89f93cca773db6cc7b75288b549d43eadcf18e5e7e451125662` |
