# Minimize toll subject to a hard move limit

**Passed on JDK 21.** The automated run reported `pass DeadlineTest`. The cumulative suite passed all 57 test programs available for this change.

## What the check covers

Reject an impossible deadline, force the toll at three moves and allow the detour at four. Fail before a large allocation.

## Reproduce

Run the following from the repository root.

```sh
bash check DeadlineTest
```

[Decision](../decisions/58-Deadline.md) · [Check source](../../test/DeadlineTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/DeadlineTest.java](../../test/DeadlineTest.java) | `d161b5de4887eaef7647ea75ca8abb726227381856c031ecfd619cedfb6f884d` |
| [src/Planner.java](../../src/Planner.java) | `571c28f05792b9e242ac2ad4d35edf5e4e37cc45cfd7f01b6a6c9333f7b92408` |
