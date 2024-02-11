# Prune dead ends while protecting the entrance and exit

**Passed on JDK 21.** The automated run reported `pass PeelTest`. The cumulative suite passed all 51 test programs available for this change.

## What the check covers

Collapse an entire hanging branch, preserve a forced corridor and keep a square loop intact.

## Reproduce

Run the following from the repository root.

```sh
bash check PeelTest
```

[Decision](../decisions/52-Peel.md) · [Check source](../../test/PeelTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/PeelTest.java](../../test/PeelTest.java) | `8fcd3113e4955f4a8ff63f561e9ac54c7c6290cbca775f531144085c3924864d` |
| [src/Network.java](../../src/Network.java) | `ec731f48fd927eb0bb2596229d806828fbfdfe8a8359fbd0e50e8535049040cf` |
