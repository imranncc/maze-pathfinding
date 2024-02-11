# Locate the first move that exceeds an entry budget

A route may satisfy a move limit and still exceed its toll allowance.

Debit every entered cell including a return to the start. Report the previous balance and required price at the first breach. Keep full replay validation so an invalid suffix cannot be hidden.

## Regression check

Spend exactly ten, miss by one and detect a budget breach on the return to the entrance.

Run `bash check BudgetTest`. The [fixture and assertions](../../test/BudgetTest.java) exercise this choice.

[Verification record](../verification/49-Budget.md)
