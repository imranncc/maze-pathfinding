# Recover full walks from a compressed junction search

**Passed on JDK 21.** The automated run reported `pass JunctionsTest`. The cumulative suite passed all 72 test programs available for this change.

## What the check covers

Take the cheaper branch of a ring, reconstruct a long bent route and handle an isolated goal.

## Reproduce

Run the following from the repository root.

```sh
bash check JunctionsTest
```

[Decision](../decisions/73-Junctions.md) · [Check source](../../test/JunctionsTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/JunctionsTest.java](../../test/JunctionsTest.java) | `16dfd69ab6a51ad1f38cd959b57cbcd3326ed885a4ce41262d5aede9f19b0bfd` |
| [src/Search.java](../../src/Search.java) | `97256966ff64fe254eca6ddd726ab327353c6c830f192a8a94d8eae3308bbfc9` |
