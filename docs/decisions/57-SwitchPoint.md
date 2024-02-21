# Find the first steering price that changes the optimum

Testing an arbitrary turn price can miss the first point at which avoiding turns pays off.

Binary search a monotone predicate on optimal turn count. For two prices, adding the two optimality inequalities shows that higher prices cannot select more turns. Ties follow the queue order.

## Regression check

Locate the first change on the toll shortcut, report no change on a corridor and handle a disconnected exit.

Run `bash check SwitchPointTest`. The [fixture and assertions](../../test/SwitchPointTest.java) exercise this choice.

[Verification record](../verification/57-SwitchPoint.md)
