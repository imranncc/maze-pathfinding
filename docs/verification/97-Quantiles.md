# Summarize rotated timing samples without discarding outliers

**Pending on JDK 21.** This revised check has not yet run.

## What the check covers

Preserve the outlier across LF and CRLF input. Reject a missing slot, inconsistent prices, a bare carriage return and extra blank rows.

## Reproduce

Run the following from the repository root.

```sh
bash check QuantilesTest
```

[Decision](../decisions/97-Quantiles.md) · [Check source](../../test/QuantilesTest.java)

## Files to check

| File | Candidate SHA-256 |
| --- | --- |
| [test/QuantilesTest.java](../../test/QuantilesTest.java) | `85db96c1f437eb11470dd003b18f2b806000283ceca2e700b6e5f2f2017a1e46` |
| [src/Bench.java](../../src/Bench.java) | `0d3a371be6f2636a3f35ceb1dce7b5424760cd0893b2a224c8886294a110e120` |
