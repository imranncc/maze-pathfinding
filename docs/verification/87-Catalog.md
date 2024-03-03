# Run matched warehouse, courtyard and spanning-tree trials

**Passed on JDK 21.** The automated run reported `pass CatalogTest`. The cumulative suite passed all 86 test programs available for this change.

## What the check covers

Require 30 unique rows with equal floor counts for both tree families and one looped grid per seed. Check repeatability.

## Reproduce

Run the following from the repository root.

```sh
bash check CatalogTest
```

[Decision](../decisions/87-Catalog.md) · [Check source](../../test/CatalogTest.java)

## Checked files

| File | SHA-256 at verification |
| --- | --- |
| [test/CatalogTest.java](../../test/CatalogTest.java) | `8b0e98dd193e274f0211d6c0bd60f6943cfcb357911eb588550e9598459a53e2` |
| [src/Study.java](../../src/Study.java) | `4d7c7577c01e18f805b88ec22d21e8e552adf50e36eb8a0668e2cbc5547f4fc8` |
